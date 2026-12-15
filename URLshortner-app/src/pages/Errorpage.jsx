import { Link, useLocation, useSearchParams } from 'react-router'
import Header from '../component/Header'
import Footer from '../component/Footer'
import '../App.css'

const statusTexts = {
  400: 'Bad Request',
  401: 'Unauthorized',
  403: 'Forbidden',
  404: 'Not Found',
  408: 'Request Timeout',
  410: 'Link Expired',
  429: 'Too Many Requests',
  500: 'Internal Server Error',
  502: 'Bad Gateway',
  503: 'Service Unavailable',
  504: 'Gateway Timeout',
}

function Errorpage() {
  const { state } = useLocation()
  const [params] = useSearchParams()
  const statusCode = state?.statusCode || Number(params.get('status')) || 500
  const statusText = statusTexts[statusCode] || 'Request Error'
  const message =
  typeof state?.message === 'string' && state.message.trim()
    ? state.message
    : statusCode === 429
      ? 'Too many requests. Please wait a moment and try again.'
      : statusCode === 410
        ? 'This short URL has expired.'
        : statusCode === 404
          ? 'URL not found or expired.'
          : 'An unexpected error occurred. Please try again.'

  return (
    <div className="home-page">
      <Header />
      <main className="home-main">
        <section className="error-card" role="alert">
          <p className="error-code">{statusCode}</p>
          <p className="error-status">{statusText}</p>
          <p className="error-message">{message}</p>
          <Link className="error-home-link" to="/">
            Back to home
          </Link>
        </section>
      </main>
      <Footer />
    </div>
  )
}

export default Errorpage