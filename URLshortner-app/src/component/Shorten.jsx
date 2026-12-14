import { useState } from 'react'
import { isAxiosError } from 'axios'
import { useNavigate } from 'react-router'
import axios from '../api/axios'

function Shorten() {
  const [url, setUrl] = useState('')
  const [isSubmitting, setIsSubmitting] = useState(false)
  const [validationError, setValidationError] = useState('')
  const navigate = useNavigate()

  async function handleSubmit(event) {
    event.preventDefault()
    if (isSubmitting) return

    const trimmedUrl = typeof url === 'string' ? url.trim() : ''

    if (!trimmedUrl) {
      setValidationError('Please enter a URL.')
      return
    }

    setValidationError('')
    setIsSubmitting(true)

    try {
      const response = await axios.post(
        '/shorten',
        { url: trimmedUrl },
        { timeout: 15000 },
      )
      const data = response.data
      const expiration = new Date(data?.expireAt)

      if (
        typeof data?.shortUrl !== 'string' ||
        !data.shortUrl.trim() ||
        typeof data.originalUrl !== 'string' ||
        !data.originalUrl.trim() ||
        !data.expireAt ||
        Number.isNaN(expiration.getTime())
      ) {
        navigate('/error', {
          state: {
            statusCode: 502,
            message: 'The server returned an incomplete shortening result. Please try again.',
          },
        })
        return
      }

      navigate('/response', {
        state: {
          shortUrl: data.shortUrl,
          longUrl: data.originalUrl,
          expireDate: expiration.toLocaleDateString('en-IN', {
            day: '2-digit',
            month: 'short',
            year: 'numeric',
          }),
        },
      })
    } catch (error) {
      console.error('Unable to shorten URL:', error)

      if (isAxiosError(error) && error.response) {
        const statusCode = error.response.status
        const message = error.response.data?.message ? error.response.data.message
         : 'A server error occurred while shortening the URL. Please try again later.'

        navigate('/error', { state: { statusCode, message } })

      } else if (isAxiosError(error) && error.request) {
        const timedOut = error.code === 'ECONNABORTED' || error.code === 'ETIMEDOUT'
        navigate('/error', {
          state: {
            statusCode: 503,
            message: timedOut
              ? 'The request timed out. Please try again.'
              : 'Cannot connect to the server. Please try again later.',
          },
        })
      } else {
        navigate('/error', {
          state: {
            statusCode: 500,
            message: 'Something went wrong while preparing your request. Please try again.',
          },
        })
      }
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <section className="shorten-card">
      <p className="shorten-eyebrow">SHORTEN YOUR LINK</p>
      <h2>Paste the URL to be shortened</h2>
      <form className="shorten-form" onSubmit={handleSubmit} aria-busy={isSubmitting}>
        <input
          type="text"
          inputMode="url"
          name="url"
          value={url}
          onChange={(event) => {
            setUrl(event.target.value)
            setValidationError('')
          }}
          placeholder="Enter the link here"
          aria-label="URL to shorten"
          autoComplete="url"
          aria-invalid={Boolean(validationError)}
          aria-describedby={validationError ? 'shorten-url-error' : undefined}
          disabled={isSubmitting}
        />
        <button type="submit" disabled={isSubmitting}>
          {isSubmitting && <span className="loading-spinner" aria-hidden="true" />}
          {isSubmitting ? 'Shortening...' : 'Shorten URL'}
        </button>
      </form>
      {validationError && (
        <p className="shorten-error" id="shorten-url-error" role="alert">
          {validationError}
        </p>
      )}
      <p className="shorten-description" role="status" aria-live="polite">
        {isSubmitting
          ? 'Please wait while we create your short link.'
          : 'Create a short link that is easy to share, wherever you need it.'}
      </p>
    </section>
  )
}

export default Shorten
