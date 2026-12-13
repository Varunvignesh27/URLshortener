const features = [
  {
    icon: 'thumbs-up',
    title: 'Easy',
    text: 'Paste your link and get a short one in a second. No sign-up needed.',
  },
  {
    icon: 'link',
    title: 'Always 5 characters',
    text: 'Every link has the same short, tidy format, however long the original is.',
  },
  {
    icon: 'zap',
    title: 'Fast',
    text: 'Popular links are cached, so visitors reach the destination quickly.',
  },
  {
    icon: 'hourglass',
    title: 'Auto-expiring',
    text: 'Links are removed after 30 days, so nothing lingers forever.',
  },
  {
    icon: 'smartphone',
    title: 'Works everywhere',
    text: 'Phones, tablets and desktops all follow your link the same way.',
  },
  {
    icon: 'shield-check',
    title: 'Secure',
    text: 'Links are served over HTTPS, so your connection is encrypted.',
  },
]

const featureIcons = {
  'thumbs-up': (
    <>
      <path d="M7 10v12" />
      <path d="M15 5.9 14 10h5.8a2 2 0 0 1 1.9 2.6l-2.3 7.9a2 2 0 0 1-1.9 1.5H5a2 2 0 0 1-2-2v-8a2 2 0 0 1 2-2h2.8a2 2 0 0 0 1.8-1.1L12 3a3 3 0 0 1 3 2.9Z" />
    </>
  ),
  link: (
    <>
      <path d="M10 13a5 5 0 0 0 7.5.5l3-3a5 5 0 0 0-7.1-7.1l-1.7 1.7" />
      <path d="M14 11a5 5 0 0 0-7.5-.5l-3 3a5 5 0 0 0 7.1 7.1l1.7-1.7" />
    </>
  ),
  zap: <path d="m13 2-3 8h7l-6 12 1-9H5l8-11Z" />,
  hourglass: (
    <>
      <path d="M5 2h14M5 22h14" />
      <path d="M6 2v4a6 6 0 0 0 2.5 4.9L12 13l3.5-2.1A6 6 0 0 0 18 6V2" />
      <path d="M6 22v-4a6 6 0 0 1 2.5-4.9L12 11l3.5 2.1A6 6 0 0 1 18 18v4" />
    </>
  ),
  smartphone: (
    <>
      <rect x="6" y="2" width="12" height="20" rx="2" />
      <path d="M11 18h2" />
    </>
  ),
  'shield-check': (
    <>
      <path d="M12 22s8-4 8-11V5l-8-3-8 3v6c0 7 8 11 8 11Z" />
      <path d="m9 12 2 2 4-4" />
    </>
  ),
}

function Features() {
  return (
    <section className="features-section" aria-label="ShortlyURL features">
      <h2 className="features-heading">Why Choose ShortlyURL?</h2>
      {features.map(({ icon, title, text }) => (
        <article className="feature-item" key={title}>
          <svg
            className="feature-icon"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            strokeWidth="1.7"
            strokeLinecap="round"
            strokeLinejoin="round"
            aria-hidden="true"
          >
            {featureIcons[icon]}
          </svg>
          <h2>{title}</h2>
          <p>{text}</p>
        </article>
      ))}
    </section>
  )
}

export default Features