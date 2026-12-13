export default function About() {
  return (
    <section className="about">
      <h2>Simple and fast URL shortener!</h2>
      <p>
        Paste a long link, click Shorten, and get a clean 5-character link.
        Copy it and share it in chats, emails, documents, blogs, or social
        posts. Every link follows the same short format, however long the
        original is.
      </p>

      <h2>Shorten and share</h2>
      <p>
        Short links work well in messages, presentations, printed material,
        and anywhere long URLs look messy. Popular links are cached, so
        visitors reach the destination quickly. Links expire automatically
        after 30 days, so nothing stays online forever.
      </p>

      <h2>How to use</h2>
      <ol>
        <li>Paste your long link into the box above.</li>
        <li>Click <strong>Shorten URL</strong>.</li>
        <li>Copy the short link with the <strong>Copy URL</strong> button.</li>
        <li>Share it anywhere. Anyone who opens it is sent to the original page.</li>
      </ol>
    </section>
  );
}