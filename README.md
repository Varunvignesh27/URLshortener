# ShortlyURL

A fast and simple URL shortener. Paste a long link and get a short, easy-to-share link that expires automatically after 30 days.

**Live site:** https://shortlyurll.up.railway.app/
**API:**       https://api-shortlyurl.up.railway.app

[![CI](https://github.com/Varunvignesh27/URLshortener/actions/workflows/ci.yml/badge.svg)](https://github.com/Varunvignesh27/URLshortener/actions)

> Status: Version 1 released. Version 2 is in planning.

---

## Features (Version 1)

**Backend**
- Shorten a URL into a random 5-character code (letters and digits, case-sensitive)
- Redirect from the short code to the original URL
- Link expiry (30 days) with a scheduled cleanup job that deletes expired links
- Availability check for a short code
- Input validation and global error handling
- Caching of code lookups (Spring Cache + Caffeine)
- Rate limiting per IP and globally (Bucket4j + Caffeine), with `429` responses and a `Retry-After` header

**Frontend**
- Home page with the shorten form
- Result page with the short link and expiry date
- Error page for expired, missing, or rate-limited links
- Redirect page that checks the code, then forwards to the original site

**DevOps**
- CI with GitHub Actions (build on every push and pull request to `main`)
- Deployed on Railway (frontend and backend as separate services)
- Database on TiDB Cloud (MySQL compatible)

---

## Roadmap (Version 2)

- [ ] Own domain for the site and the API
- [ ] Cloudflare Turnstile CAPTCHA to verify create requests
- [ ] Unshorten page: see where a short link leads before opening it
- [ ] Click count page: view how many times a link was opened
- [ ] Later: reverse proxy for a single domain, automated tests, Google AdSense

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java, Spring Boot, Spring Data JPA, Spring Cache |
| Caching and limits | Caffeine, Bucket4j |
| Database | MySQL (TiDB Cloud in production) |
| Frontend | React, Vite, React Router, Axios |
| CI/CD | GitHub Actions, Railway |

---

## Project Structure

```
URLshortener/
├── .github/workflows/ci.yml    # CI pipeline
├── URLshortner-server/         # Spring Boot backend
└── URLshortner-app/            # React frontend
```

---

## API Endpoints

Base URL: `https://api-shortlyurl.up.railway.app` (local: `http://localhost:8801`)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/shorten` | Create a short URL |
| `GET` | `/api/{shortUrl}` | Redirect to the original URL (`302`) |
| `GET` | `/api/check/{shortUrl}` | Check whether a short URL exists and is active |

**Create a short URL**

```http
POST /api/shorten
Content-Type: application/json

{ "url": "https://example.com/some/very/long/path" }
```

Response `200 OK`:

```json
{
  "shortUrl": "https://shortlyurll.up.railway.app/Ar3FX",
  "originalUrl": "https://example.com/some/very/long/path",
  "expireAt": "2027-01-15T10:30:00"
}
```

**Error responses**

| Status | Meaning |
|---|---|
| `400` | Invalid or missing URL |
| `404` | Short URL not found |
| `410` | Short URL expired |
| `429` | Too many requests (see the `Retry-After` header) |

Errors return JSON: `{ "message": "..." }`. When a browser loads the redirect URL directly, errors redirect to the frontend error page instead.

**Rate limits (defaults, per IP)**

| Endpoint | Per IP | Global |
|---|---|---|
| Create | 10 / minute | 120 / minute |
| Redirect | 60 / minute | 3000 / minute |

---

## Environment Variables

### Backend (`URLshortner-server`)

Spring Boot reads these as environment variables (for example in an IntelliJ Run Configuration locally, or in the Railway Variables tab).

| Variable | Description | Example |
|---|---|---|
| `DB_URL` | JDBC connection URL | `jdbc:mysql://localhost:3306/urlshortener` |
| `DB_USERNAME` | Database user | `user` |
| `DB_PASSWORD` | Database password | `********` |
| `BASE_URL` | Frontend URL, used to build short links (trailing `/`) | `http://localhost:5173/` |
| `ALLOWED_ORIGINS` | Frontend origin(s) allowed by CORS, comma separated, **no trailing `/`** | `http://localhost:5173` |

Optional overrides (defaults shown):

| Variable | Default |
|---|---|
| `RATE_CREATE_IP_CAPACITY` | `10` |
| `RATE_CREATE_GLOBAL_CAPACITY` | `120` |
| `RATE_REDIRECT_IP_CAPACITY` | `60` |
| `RATE_REDIRECT_GLOBAL_CAPACITY` | `3000` |
| `RATE_MAX_TRACKED_IPS` | `50000` |

Production (Railway) also uses `JAVA_TOOL_OPTIONS=-XX:MaxRAMPercentage=60 -XX:+UseSerialGC` to keep the JVM within the memory limit. For TiDB Cloud, copy the host, port, and TLS options from its connection dialog into `DB_URL`.

### Frontend (`URLshortner-app`)

| Variable | Description | Example |
|---|---|---|
| `VITE_API_URL` | Backend base URL, with `https://` and no trailing `/` | `http://localhost:8801` |

> Vite embeds this value at build time, so redeploy the frontend after changing it.

---

## Run Locally

**Prerequisites:** Java 21, Node.js 20+, MySQL

**Backend**

```bash
cd URLshortner-server
# set the backend environment variables first
./mvnw spring-boot:run
```

Runs on `http://localhost:8801`.

**Frontend**

```bash
cd URLshortner-app
echo "VITE_API_URL=http://localhost:8801" > .env.development
npm install
npm run dev
```

Runs on `http://localhost:5173`.

---

## Deployment

| Service | Platform | Root directory |
|---|---|---|
| Frontend | Railway | `/URLshortner-app` |
| Backend | Railway | `/URLshortner-server` |
| Database | TiDB Cloud (free tier, up to 5 GiB) | n/a |

Frontend and backend run as separate services. The React app redirects short links to the backend, which sends the final redirect. A domain is being set up.

---

## How It Works

1. The user submits a long URL. The backend validates it and creates a random 5-character code.
2. The code and URL are stored with an expiry date (30 days).
3. Opening `https://shortlyurll.up.railway.app/{code}` loads the React redirect page, which checks the code and sends the browser to `/api/{code}`.
4. The backend looks up the code (cache first, then database) and replies with a `302` redirect to the original URL.
5. A scheduled job deletes expired links.

---

## Author

Designed and developed by [Varunvignesh](https://varunvignesh.me)