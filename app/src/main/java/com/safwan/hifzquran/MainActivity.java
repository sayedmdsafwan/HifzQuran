package com.safwan.hifzquran;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/**
 * Single-activity Android host for Hafezi Quran (Java 17, minSdk 26, targetSdk 37).
 *
 * <p>Architecture & Invariants:
 * <ul>
 *   <li><b>100% Offline Mushaf:</b> Loads {@code file:///android_asset/index.html} along with
 *       all 610 bundled 15-line Quran pages ({@code pages/002.webp}–{@code 611.webp}, packaged
 *       with {@code noCompress 'webp'} for instant zero-copy decoding).</li>
 *   <li><b>API 35–37 Edge-to-Edge ({@link Api35Impl}):</b> Renders an emerald brand scrim
 *       ({@code #0F6B4F}) behind the status bar and margins the WebView cleanly for system bars,
 *       display cutouts, and the IME keyboard (keeps Para/Page jump centered above the keyboard).</li>
 *   <li><b>Predictive Back ({@link Api33Impl}):</b> Dynamically registers {@code OnBackInvokedCallback}
 *       on Android 13+ only when {@code webView.canGoBack()} is {@code true}, preserving native
 *       predictive back-to-home animations on the Home screen, with {@code onBackPressed} fallback
 *       on API 26–32.</li>
 *   <li><b>Zero-Permission Keep-Screen-On:</b> Exposes {@code AndroidBridge.setKeepScreenOn(boolean)}
 *       to keep the display awake while reading without requesting any extra permissions.</li>
 * </ul>
 *
 * <p>Note: Unlike the other Safwan Apps repos, HifzQuran's live PWA is served from the
 * {@code gh-pages} branch root ({@code /}), while Android source lives on {@code main}.
 * See {@code AGENTS.md} for branch mirroring, signing, and release rules.
 */
public class MainActivity extends Activity {
    private static final int COLOR_BRAND = 0xFF0F6B4F;
    private static final int COLOR_BG = 0xFFF7F6F2;
    private static final String JS_BRIDGE_NAME = "AndroidBridge";

    private WebView webView;
    private Object backInvokedCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        webView.setBackgroundColor(COLOR_BG);
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                super.doUpdateVisitedHistory(view, url, isReload);
                updateBackCallback(view != null && view.canGoBack());
            }

            @Override
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                if (view == webView) {
                    destroyWebView();
                    recreate();
                }
                return true;
            }
        });

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setTextZoom(100);

        webView.addJavascriptInterface(new AndroidBridge(), JS_BRIDGE_NAME);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            Api35Impl.setupEdgeToEdgeContent(this, webView);
        } else {
            setContentView(webView);
            applyLegacyStatusBarColor();
        }

        webView.loadUrl("file:///android_asset/index.html");
    }

    private void updateBackCallback(boolean canGoBack) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            return;
        }
        if (canGoBack) {
            if (backInvokedCallback == null) {
                backInvokedCallback = Api33Impl.registerBackCallback(this, () -> {
                    if (webView != null && webView.canGoBack()) {
                        webView.goBack();
                    } else {
                        updateBackCallback(false);
                        finish();
                    }
                });
            }
        } else if (backInvokedCallback != null) {
            Api33Impl.unregisterBackCallback(this, backInvokedCallback);
            backInvokedCallback = null;
        }
    }

    private void destroyWebView() {
        if (webView != null) {
            WebView wv = webView;
            webView = null;
            wv.stopLoading();
            wv.removeJavascriptInterface(JS_BRIDGE_NAME);
            ViewParent parent = wv.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(wv);
            }
            wv.destroy();
        }
    }

    @SuppressWarnings("deprecation")
    private void applyLegacyStatusBarColor() {
        try {
            getWindow().setStatusBarColor(COLOR_BRAND);
        } catch (Throwable ignored) {
        }
    }

    @Override
    protected void onPause() {
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override
    protected void onDestroy() {
        updateBackCallback(false);
        destroyWebView();
        super.onDestroy();
    }

    private final class AndroidBridge {
        @JavascriptInterface
        public void setKeepScreenOn(boolean on) {
            runOnUiThread(() -> {
                if (webView != null) {
                    webView.setKeepScreenOn(on);
                }
            });
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    /** Android 13+ (API 33) predictive back registration isolated for older API compatibility. */
    private static final class Api33Impl {
        static Object registerBackCallback(Activity activity, Runnable onBack) {
            OnBackInvokedCallback callback = onBack::run;
            try {
                activity.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                        OnBackInvokedDispatcher.PRIORITY_DEFAULT, callback);
                return callback;
            } catch (Throwable ignored) {
                return null;
            }
        }

        static void unregisterBackCallback(Activity activity, Object callback) {
            try {
                activity.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(
                        (OnBackInvokedCallback) callback);
            } catch (Throwable ignored) {
            }
        }
    }

    /**
     * Android 15+ (API 35–37) enforced Edge-to-Edge container: emerald top status scrim
     * + WebView margins synced to {@code systemBars | displayCutout | ime} insets.
     */
    private static final class Api35Impl {
        static void setupEdgeToEdgeContent(Activity activity, WebView webView) {
            FrameLayout root = new FrameLayout(activity);
            root.setBackgroundColor(COLOR_BG);

            View statusBarBg = new View(activity);
            statusBarBg.setBackgroundColor(COLOR_BRAND);
            FrameLayout.LayoutParams statusParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 0, Gravity.TOP);

            FrameLayout.LayoutParams webParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

            root.addView(webView, webParams);
            root.addView(statusBarBg, statusParams);

            root.setOnApplyWindowInsetsListener((v, insets) -> {
                Insets sys = insets.getInsets(WindowInsets.Type.systemBars());
                Insets cutout = insets.getInsets(WindowInsets.Type.displayCutout());
                Insets ime = insets.getInsets(WindowInsets.Type.ime());

                int left = Math.max(sys.left, cutout.left);
                int top = Math.max(sys.top, cutout.top);
                int right = Math.max(sys.right, cutout.right);
                int bottom = Math.max(Math.max(sys.bottom, cutout.bottom), ime.bottom);

                FrameLayout.LayoutParams sp = (FrameLayout.LayoutParams) statusBarBg.getLayoutParams();
                if (sp.height != top) {
                    sp.height = top;
                    statusBarBg.setLayoutParams(sp);
                }

                FrameLayout.LayoutParams wp = (FrameLayout.LayoutParams) webView.getLayoutParams();
                if (wp.leftMargin != left || wp.topMargin != top
                        || wp.rightMargin != right || wp.bottomMargin != bottom) {
                    wp.setMargins(left, top, right, bottom);
                    webView.setLayoutParams(wp);
                }

                return WindowInsets.CONSUMED;
            });

            activity.setContentView(root);

            try {
                WindowInsetsController controller = activity.getWindow().getInsetsController();
                if (controller != null) {
                    int mask = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                            | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                    controller.setSystemBarsAppearance(
                            WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS, mask);
                }
            } catch (Throwable ignored) {
            }

            root.requestApplyInsets();
        }
    }
}
