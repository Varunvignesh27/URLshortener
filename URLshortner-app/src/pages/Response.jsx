import { Link, useLocation } from 'react-router'
import Header from '../component/Header'
import Shorturl from '../component/Shorturl'
import Footer from '../component/Footer'
import '../App.css'

function Response() {
  const { state } = useLocation()
  const shortUrl = state?.shortUrl
  const longUrl = state?.longUrl
  const expireDate = state?.expireDate
  const hasResult =
    typeof shortUrl === 'string' &&
    shortUrl.length > 0 &&
    typeof longUrl === 'string' &&
    longUrl.length > 0 &&
    typeof expireDate === 'string' &&
    expireDate.length > 0

  return (
    <div className="home-page">
      <Header />
      <main className="home-main">
        {hasResult ? (
          <Shorturl
            shortUrl={shortUrl}
            longUrl={longUrl}
            expireDate={expireDate}
          />
        ) : (
          <section className="error-card" role="status">
            <p className="shorten-eyebrow">RESULT UNAVAILABLE</p>
            <h2>No shortened URL to display</h2>
            <p className="error-message">
              This result is missing or no longer available. Create a new short link.
            </p>
            <Link className="error-home-link" to="/">
              Back to home
            </Link>
          </section>
        )}
      </main>
      <Footer />
    </div>
  )
}

export default Response