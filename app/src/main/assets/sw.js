const APP_CACHE = 'hafezi-quran-app-v2.0.8';
const PAGES_CACHE = 'hafezi-quran-pages-v1';
const CORE_ASSETS = [
  './',
  './index.html',
  './manifest.json',
  './icon-192.png',
  './icon-512.png',
  './icon-512-maskable.png',
  './apple-touch-icon.png'
];
const PAGE_RE = /\/pages\/\d{3}\.webp$/;

self.addEventListener('install', event => {
  event.waitUntil(
    caches.open(APP_CACHE)
      .then(cache => cache.addAll(CORE_ASSETS))
      .then(() => self.skipWaiting())
  );
});

self.addEventListener('activate', event => {
  event.waitUntil(
    caches.keys().then(keys =>
      Promise.all(
        keys
          .filter(k => k !== APP_CACHE && k !== PAGES_CACHE)
          .map(k => caches.delete(k))
      )
    ).then(() => self.clients.claim())
  );
});

self.addEventListener('fetch', event => {
  const req = event.request;
  if (req.method !== 'GET') return;
  const url = new URL(req.url);
  if (url.origin !== self.location.origin) return;

  if (req.mode === 'navigate') {
    event.respondWith(
      fetch(req)
        .then(res => {
          if (res && res.status === 200 && res.type === 'basic') {
            const clone = res.clone();
            caches.open(APP_CACHE).then(cache => cache.put('./index.html', clone)).catch(() => {});
          }
          return res;
        })
        .catch(() =>
          caches.open(APP_CACHE).then(cache =>
            cache.match('./index.html').then(cached => cached || Response.error())
          )
        )
    );
    return;
  }

  if (PAGE_RE.test(url.pathname)) {
    event.respondWith(
      caches.open(PAGES_CACHE).then(cache =>
        cache.match(req).then(cached => {
          if (cached) return cached;
          return fetch(req)
            .then(res => {
              if (res && res.status === 200 && res.type === 'basic') {
                cache.put(req, res.clone()).catch(() => {});
              }
              return res;
            })
            .catch(() => Response.error());
        })
      )
    );
    return;
  }

  event.respondWith(
    caches.open(APP_CACHE).then(cache =>
      cache.match(req).then(cached => {
        if (cached) return cached;
        return fetch(req)
          .then(res => {
            if (res && res.status === 200 && res.type === 'basic') {
              cache.put(req, res.clone()).catch(() => {});
            }
            return res;
          })
          .catch(() => Response.error());
      })
    )
  );
});
