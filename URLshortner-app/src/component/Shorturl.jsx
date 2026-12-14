import { useState } from 'react'
import { useNavigate } from 'react-router'

function Shorturl({ shortUrl = '', longUrl = '', expireDate = '' }) {
  const navigate = useNavigate()
  const [copyStatus, setCopyStatus] = useState('')

  async function handleCopy() {
    if (!shortUrl) return

    try {
      await navigator.clipboard.writeText(shortUrl)
      setCopyStatus('Copied!')
    } catch (error) {
      console.error('Unable to copy shortened URL:', error)
      setCopyStatus('Copy failed. Select and copy the URL.')
    }
  }

  return (
    <section className="short-url-result" aria-label="Shortened URL">
      <p className="shorten-eyebrow">YOUR SHORTENED URL</p>
      <div className="short-url-control">
        <input
          type="url"
          value={shortUrl}
          placeholder="Your shortened URL will appear here"
          aria-label="Shortened URL"
          readOnly
        />
        <button type="button" onClick={handleCopy} disabled={!shortUrl}>
          Copy URL
        </button>
      </div>
      <p className="short-url-status" role="status" aria-live="polite">
        {copyStatus || (!shortUrl && 'Create a short link to see it here.')}
      </p>
      <div className="short-url-details">
        <label className="short-url-detail">
          <span>Long URL</span>
          <input type="url" value={longUrl} readOnly placeholder="Original URL" />
        </label>
        <p className="short-url-expiry">
          <strong>Available until:</strong>{' '}
          {expireDate || 'Expiry date unavailable'}
        </p>
      </div>
      <button
        className="short-url-home-button"
        type="button"
        onClick={() => navigate('/')}
      >
        Shorten Another URL
      </button>
    </section>
  )
}

export default Shorturl