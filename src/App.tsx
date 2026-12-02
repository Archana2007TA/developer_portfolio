import heroBg from './assets/img_hero_bg.jpg';
import chronoImg from './assets/img_project_chronoshield.jpg';
import mineImg from './assets/img_project_minesafe.jpg';
import vanaImg from './assets/img_project_vanarakshak.jpg';

const projects = [
  {
    title: 'ChronoShield',
    stack: 'Python, GeoPandas, FastAPI, PostGIS, Leaflet',
    image: chronoImg,
    summary: 'Urban climate intelligence system forecasting street-level heat and PM2.5 spikes.',
  },
  {
    title: 'Vanarakshak',
    stack: 'AI Risk Scoring, Acoustic & Camera Trap Monitoring, Map UI',
    image: vanaImg,
    summary: 'Forest monitoring and wildlife sanctuary risk mapping platform.',
  },
  {
    title: 'MineSafe Vision',
    stack: 'Computer Vision, YOLO, Time-to-Collision, ESP32',
    image: mineImg,
    summary: 'Fog detection and obstacle alert prototype for open-cast mining vehicles.',
  },
];

export default function App() {
  return (
    <div style={{ fontFamily: 'system-ui, sans-serif', backgroundColor: '#0b1120', color: '#f8fafc', minHeight: '100vh' }}>
      <header style={{ borderBottom: '1px solid #1e293b', padding: '1rem 1.5rem', display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: '1rem' }}>
        <strong>Archana</strong>
        <nav style={{ display: 'flex', gap: '1.25rem', fontSize: '0.95rem' }}>
          <a href="#about" style={{ color: '#cbd5e1', textDecoration: 'none' }}>About</a>
          <a href="#education" style={{ color: '#cbd5e1', textDecoration: 'none' }}>Education</a>
          <a href="#skills" style={{ color: '#cbd5e1', textDecoration: 'none' }}>Skills</a>
          <a href="#projects" style={{ color: '#cbd5e1', textDecoration: 'none' }}>Projects</a>
          <a href="#resume" style={{ color: '#cbd5e1', textDecoration: 'none' }}>Resume</a>
          <a href="#contact" style={{ color: '#cbd5e1', textDecoration: 'none' }}>Contact</a>
        </nav>
      </header>

      <section id="about" style={{ position: 'relative', padding: '4rem 1.5rem', overflow: 'hidden', borderBottom: '1px solid #1e293b' }}>
        <img src={heroBg} alt="" style={{ position: 'absolute', inset: 0, width: '100%', height: '100%', objectFit: 'cover', opacity: 0.18 }} />
        <div style={{ position: 'relative', maxWidth: '860px', margin: '0 auto' }}>
          <h1 style={{ fontSize: '2.25rem', margin: '0 0 0.75rem' }}>Archana</h1>
          <p style={{ color: '#cbd5e1', fontSize: '1.1rem', maxWidth: '620px', lineHeight: 1.6 }}>
            Computer Science &amp; Engineering student building full-stack web apps, AI/ML workflows, and practical safety &amp; environmental prototypes.
          </p>
        </div>
      </section>

      <main style={{ maxWidth: '960px', margin: '0 auto', padding: '2.5rem 1.5rem', display: 'grid', gap: '2.5rem' }}>
        <section id="education">
          <h2>Education</h2>
          <p style={{ color: '#cbd5e1' }}>B.Tech in Computer Science &amp; Engineering — REVA University (Data Structures &amp; Algorithms, DBMS, Web Technologies, Discrete Mathematics).</p>
        </section>

        <section id="skills">
          <h2>Technical Skills</h2>
          <p style={{ color: '#cbd5e1' }}>Python, C, JavaScript, TypeScript, HTML, CSS, React, Node.js, Express, FastAPI, MySQL, PostgreSQL/Supabase, Git &amp; GitHub, Vercel.</p>
        </section>

        <section id="projects">
          <h2>Projects</h2>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(260px, 1fr))', gap: '1.25rem', marginTop: '1rem' }}>
            {projects.map((p) => (
              <article key={p.title} style={{ backgroundColor: '#111827', border: '1px solid #1e293b', borderRadius: '10px', overflow: 'hidden' }}>
                <img src={p.image} alt={p.title} style={{ width: '100%', height: '160px', objectFit: 'cover', display: 'block' }} />
                <div style={{ padding: '1rem' }}>
                  <h3 style={{ margin: '0 0 0.4rem' }}>{p.title}</h3>
                  <p style={{ color: '#94a3b8', fontSize: '0.85rem', margin: '0 0 0.5rem' }}>{p.stack}</p>
                  <p style={{ color: '#cbd5e1', fontSize: '0.95rem', margin: 0 }}>{p.summary}</p>
                </div>
              </article>
            ))}
          </div>
        </section>

        <section id="resume">
          <h2>Resume</h2>
          <p style={{ color: '#cbd5e1' }}>Full-stack web development training, hackathon prototypes, and algorithmic problem-solving across Python, C, and SQL.</p>
          <button type="button" onClick={() => window.print()} style={{ padding: '0.6rem 1rem', borderRadius: '6px', border: 'none', backgroundColor: '#2563eb', color: '#fff', cursor: 'pointer' }}>
            Print / Save Resume PDF
          </button>
        </section>

        <section id="contact">
          <h2>Contact</h2>
          <p style={{ color: '#cbd5e1' }}>
            GitHub: <a href="https://github.com/Archana2007TA" style={{ color: '#60a5fa' }}>github.com/Archana2007TA</a>
          </p>
        </section>
      </main>
    </div>
  );
}
