import Shorten from '../component/Shorten'
import Features from '../component/Features'
import About from '../component/About'
import Header from '../component/Header'
import Footer from '../component/Footer'
import '../App.css'

function Home() {
  return (
    <div className="home-page">
      <Header />
      <main className="home-main home-main--features">
        <Shorten />
        <About />
        <Features />
      </main>
      <Footer />
    </div>
  )
}

export default Home