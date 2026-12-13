import { Link } from 'react-router'
import Header from '../component/Header'
import Footer from '../component/Footer'
import '../App.css'

function Errorpage({
  statusCode = 500,
  message = 'An unexpected error occurred. Please try again.',
}) {
  return (
    <div className="home-page">
      <Header />
      <main className="home-main">
        <section className="error-card" role="alert">
          <p className="shorten-eyebrow">REQUEST FAILED</p>
          <p className="error-code">{statusCode}</p>
          <h2>We couldn&apos;t complete your request</h2>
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