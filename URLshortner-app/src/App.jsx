import React from 'react'
import {BrowserRouter as Router,Routes,Route} from 'react-router'
import Home from './pages/Home.jsx'
import Response from './pages/Response.jsx'
import Errorpage from './pages/Errorpage.jsx'

function App() {
  return (
    <>
      <Router>
        <Routes>
          <Route path='/' element={<Home/>}></Route>
          <Route path='/response' element={<Response />}></Route>
          <Route path='/error' element={<Errorpage />}></Route>
        </Routes>
      </Router>
    </>
  )
}

export default App