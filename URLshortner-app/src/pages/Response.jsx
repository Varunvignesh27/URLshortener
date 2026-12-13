import Header from '../component/Header'
import Shorturl from '../component/Shorturl'
import Footer from '../component/Footer'
import '../App.css'

function Response({ shortUrl = '', longUrl = '', expireDate = '' }) {
  return (
    <div className="home-page">
      <Header />
      <main className="home-main">
        <Shorturl
          shortUrl={shortUrl}
          longUrl={longUrl}
          expireDate={expireDate}
        />
      </main>
      <Footer />
    </div>
  )
}

export default Response