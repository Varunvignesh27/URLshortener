import { useRef } from "react";
import { useState } from "react"

function Shorten() {

  const [url,seturl] = useState("");

  return (
    <section className="shorten-card">
      <p className="shorten-eyebrow">SHORTEN YOUR LINK</p>
      <h2>Paste the URL to be shortened</h2>
      <div className="shorten-form">
        <input type="url" placeholder="Enter the link here" aria-label="URL to shorten" />
        <button type="button">Shorten URL</button>
      </div>
      <p className="shorten-description">
        Create a short link that is easy to share, wherever you need it.
      </p>
    </section>
  )
}

export default Shorten