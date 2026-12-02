import heroBg from './assets/img_hero_bg.jpg';
import chronoImg from './assets/img_project_chronoshield.jpg';
import mineImg from './assets/img_project_minesafe.jpg';
import vanaImg from './assets/img_project_vanarakshak.jpg';

const projects = [
  {
    title: 'ChronoShield',
    badge: 'AI & Spatial Analytics',
    stack: ['Python', 'GeoPandas', 'LightGBM', 'PyTorch', 'FastAPI', 'PostGIS', 'Leaflet.js'],
    image: chronoImg,
    summary:
      'Urban climate intelligence and spatial prediction engine that forecasts street-level heat islands and PM2.5 pollution spikes using road-network graphs and geospatial modeling.',
  },
  {
    title: 'Vanarakshak',
    badge: 'IdeateBLR ’26 Prototype',
    stack: ['AI Risk Scoring', 'Acoustic Monitoring', 'Camera Trap CV', 'Interactive Zone Map'],
    image: vanaImg,
    summary:
      'AI-powered forest monitoring and wildlife sanctuary management system combining acoustic anomaly alerts, camera-trap detection, and real-time zone risk visualization.',
  },
  {
    title: 'MineSafe Vision',
    badge: 'Smart India Hackathon',
    stack: ['Computer Vision', 'YOLO', 'Time-to-Collision', 'ESP32 Sensors', 'Vercel'],
    image: mineImg,
    summary:
      'AI driver-assistance prototype for open-cast mining vehicles featuring fog visibility detection, obstacle and vehicle collision warnings, and ESP32 sensor integration.',
  },
];

const skillGroups = [
  {
    category: 'Programming Languages',
    items: ['Python', 'C', 'JavaScript (ES6+)', 'TypeScript', 'SQL'],
  },
  {
    category: 'Frontend Development',
    items: ['React', 'HTML5', 'CSS3', 'Responsive Design', 'Leaflet.js'],
  },
  {
    category: 'Backend & Databases',
    items: ['Node.js', 'Express.js', 'FastAPI', 'MySQL', 'PostgreSQL', 'Supabase', 'MongoDB'],
  },
  {
    category: 'Tools & Cloud',
    items: ['Git', 'GitHub', 'Vercel', 'VS Code', 'Linux / Bash'],
  },
];

const highlights = [
  { label: 'Core Focus', value: 'Full-Stack & AI/ML' },
  { label: 'Hackathons', value: 'SIH & IdeateBLR ’26' },
  { label: 'Problem Solving', value: 'DSA & SQL Practice' },
  { label: 'Deployments', value: 'Vercel & Supabase' },
];

export default function App() {
  return (
    <div style={{ fontFamily: "'Inter', system-ui, -apple-system, sans-serif", backgroundColor: '#070b14', color: '#f1f5f9', minHeight: '100vh', lineHeight: 1.6 }}>
      {/* Sticky Navigation */}
      <header
        style={{
          position: 'sticky',
          top: 0,
          zIndex: 50,
          backgroundColor: 'rgba(7, 11, 20, 0.88)',
          backdropFilter: 'blur(12px)',
          borderBottom: '1px solid #1e293b',
        }}
      >
        <div
          style={{
            maxWidth: '1080px',
            margin: '0 auto',
            padding: '0.95rem 1.5rem',
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '1rem',
          }}
        >
          <a href="#about" style={{ fontSize: '1.15rem', fontWeight: 700, color: '#f8fafc', textDecoration: 'none', letterSpacing: '0.02em' }}>
            Archana <span style={{ color: '#38bdf8' }}>T A</span>
          </a>
          <nav style={{ display: 'flex', gap: '1.35rem', flexWrap: 'wrap', fontSize: '0.92rem' }}>
            {['About', 'Education', 'Skills', 'Projects', 'Resume', 'Contact'].map((item) => (
              <a
                key={item}
                href={`#${item.toLowerCase()}`}
                style={{ color: '#cbd5e1', textDecoration: 'none', fontWeight: 500 }}
              >
                {item}
              </a>
            ))}
          </nav>
        </div>
      </header>

      {/* Hero Section */}
      <section
        id="about"
        style={{
          position: 'relative',
          padding: '5.5rem 1.5rem 4.5rem',
          overflow: 'hidden',
          borderBottom: '1px solid #1e293b',
        }}
      >
        <img
          src={heroBg}
          alt=""
          style={{
            position: 'absolute',
            inset: 0,
            width: '100%',
            height: '100%',
            objectFit: 'cover',
            opacity: 0.2,
          }}
        />
        <div
          style={{
            position: 'absolute',
            inset: 0,
            background: 'linear-gradient(180deg, rgba(7,11,20,0.55) 0%, rgba(7,11,20,0.96) 100%)',
          }}
        />
        <div style={{ position: 'relative', maxWidth: '1080px', margin: '0 auto' }}>
          <span
            style={{
              display: 'inline-block',
              padding: '0.35rem 0.85rem',
              borderRadius: '999px',
              backgroundColor: 'rgba(56, 189, 248, 0.12)',
              border: '1px solid rgba(56, 189, 248, 0.35)',
              color: '#38bdf8',
              fontSize: '0.82rem',
              fontWeight: 600,
              marginBottom: '1rem',
            }}
          >
            Computer Science &amp; Engineering • Full-Stack &amp; AI/ML Builder
          </span>

          <h1 style={{ fontSize: 'clamp(2.2rem, 5vw, 3.4rem)', fontWeight: 800, margin: '0 0 1rem', lineHeight: 1.15, color: '#ffffff' }}>
            Hi, I&apos;m <span style={{ color: '#38bdf8' }}>Archana T A</span>
          </h1>

          <p style={{ color: '#cbd5e1', fontSize: '1.1rem', maxWidth: '680px', margin: '0 0 2rem' }}>
            3rd-semester B.Tech Computer Science &amp; Engineering student at REVA University passionate about building clean full-stack web applications, geospatial &amp; computer-vision prototypes, and strong algorithmic foundations in Python, C, and SQL.
          </p>

          <div style={{ display: 'flex', gap: '0.9rem', flexWrap: 'wrap', marginBottom: '3rem' }}>
            <a
              href="#projects"
              style={{
                padding: '0.75rem 1.4rem',
                borderRadius: '8px',
                backgroundColor: '#0284c7',
                color: '#ffffff',
                fontWeight: 600,
                textDecoration: 'none',
                fontSize: '0.95rem',
              }}
            >
              View Featured Projects
            </a>
            <a
              href="https://github.com/Archana2007TA"
              target="_blank"
              rel="noreferrer"
              style={{
                padding: '0.75rem 1.4rem',
                borderRadius: '8px',
                backgroundColor: '#0f172a',
                border: '1px solid #334155',
                color: '#f8fafc',
                fontWeight: 600,
                textDecoration: 'none',
                fontSize: '0.95rem',
              }}
            >
              GitHub Profile
            </a>
          </div>

          {/* Highlight Cards */}
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))', gap: '1rem' }}>
            {highlights.map((item) => (
              <div
                key={item.label}
                style={{
                  backgroundColor: 'rgba(15, 23, 42, 0.85)',
                  border: '1px solid #1e293b',
                  borderRadius: '10px',
                  padding: '1rem 1.2rem',
                }}
              >
                <div style={{ fontSize: '0.8rem', color: '#94a3b8', textTransform: 'uppercase', letterSpacing: '0.05em' }}>
                  {item.label}
                </div>
                <div style={{ fontSize: '1.05rem', fontWeight: 700, color: '#f8fafc', marginTop: '0.25rem' }}>
                  {item.value}
                </div>
              </div>
            ))}
          </div>
        </div>
      </section>

      <main style={{ maxWidth: '1080px', margin: '0 auto', padding: '3.5rem 1.5rem', display: 'grid', gap: '4rem' }}>
        {/* Education & Experience */}
        <section id="education">
          <h2 style={{ fontSize: '1.65rem', margin: '0 0 1.25rem', color: '#f8fafc' }}>Education &amp; Training</h2>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))', gap: '1.25rem' }}>
            <div style={{ backgroundColor: '#0f172a', border: '1px solid #1e293b', borderRadius: '12px', padding: '1.4rem' }}>
              <span style={{ fontSize: '0.8rem', color: '#38bdf8', fontWeight: 600 }}>Undergraduate Degree</span>
              <h3 style={{ margin: '0.35rem 0', fontSize: '1.15rem' }}>B.Tech in Computer Science &amp; Engineering</h3>
              <p style={{ color: '#94a3b8', fontSize: '0.9rem', margin: '0 0 0.75rem' }}>REVA University, Bengaluru</p>
              <p style={{ color: '#cbd5e1', fontSize: '0.93rem', margin: 0 }}>
                Coursework in Data Structures &amp; Algorithms, C &amp; Python Programming, Database Management Systems (MySQL), Web Technologies, and Discrete Mathematics.
              </p>
            </div>

            <div style={{ backgroundColor: '#0f172a', border: '1px solid #1e293b', borderRadius: '12px', padding: '1.4rem' }}>
              <span style={{ fontSize: '0.8rem', color: '#38bdf8', fontWeight: 600 }}>Hands-On Development</span>
              <h3 style={{ margin: '0.35rem 0', fontSize: '1.15rem' }}>Full-Stack Web Development Internship</h3>
              <p style={{ color: '#94a3b8', fontSize: '0.9rem', margin: '0 0 0.75rem' }}>Codomax Digital Solutions • 2026</p>
              <p style={{ color: '#cbd5e1', fontSize: '0.93rem', margin: 0 }}>
                Built and deployed responsive full-stack applications including <strong>DevBlog</strong> with REST APIs, Supabase authentication, PostgreSQL CRUD operations, and Vercel hosting.
              </p>
            </div>
          </div>
        </section>

        {/* Technical Skills */}
        <section id="skills">
          <h2 style={{ fontSize: '1.65rem', margin: '0 0 1.25rem', color: '#f8fafc' }}>Technical Skills</h2>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(230px, 1fr))', gap: '1.25rem' }}>
            {skillGroups.map((group) => (
              <div
                key={group.category}
                style={{
                  backgroundColor: '#0f172a',
                  border: '1px solid #1e293b',
                  borderRadius: '12px',
                  padding: '1.25rem',
                }}
              >
                <h3 style={{ fontSize: '1rem', color: '#38bdf8', margin: '0 0 0.85rem' }}>{group.category}</h3>
                <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.5rem' }}>
                  {group.items.map((skill) => (
                    <span
                      key={skill}
                      style={{
                        padding: '0.35rem 0.7rem',
                        borderRadius: '6px',
                        backgroundColor: '#1e293b',
                        color: '#e2e8f0',
                        fontSize: '0.84rem',
                        fontWeight: 500,
                      }}
                    >
                      {skill}
                    </span>
                  ))}
                </div>
              </div>
            ))}
          </div>
        </section>

        {/* Featured Projects */}
        <section id="projects">
          <div style={{ marginBottom: '1.25rem' }}>
            <h2 style={{ fontSize: '1.65rem', margin: '0 0 0.35rem', color: '#f8fafc' }}>Featured Projects</h2>
            <p style={{ color: '#94a3b8', margin: 0, fontSize: '0.95rem' }}>
              Selected hackathon prototypes and engineering builds combining AI, spatial intelligence, and web development.
            </p>
          </div>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(290px, 1fr))', gap: '1.5rem' }}>
            {projects.map((p) => (
              <article
                key={p.title}
                style={{
                  backgroundColor: '#0f172a',
                  border: '1px solid #1e293b',
                  borderRadius: '12px',
                  overflow: 'hidden',
                  display: 'flex',
                  flexDirection: 'column',
                }}
              >
                <img src={p.image} alt={p.title} style={{ width: '100%', height: '185px', objectFit: 'cover', display: 'block' }} />
                <div style={{ padding: '1.35rem', display: 'flex', flexDirection: 'column', flex: 1 }}>
                  <span style={{ fontSize: '0.78rem', color: '#38bdf8', fontWeight: 600, marginBottom: '0.3rem' }}>{p.badge}</span>
                  <h3 style={{ margin: '0 0 0.6rem', fontSize: '1.2rem', color: '#f8fafc' }}>{p.title}</h3>
                  <p style={{ color: '#cbd5e1', fontSize: '0.92rem', margin: '0 0 1rem', flex: 1 }}>{p.summary}</p>
                  <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.4rem' }}>
                    {p.stack.map((tech) => (
                      <span
                        key={tech}
                        style={{
                          padding: '0.25rem 0.55rem',
                          borderRadius: '5px',
                          backgroundColor: '#1e293b',
                          color: '#93c5fd',
                          fontSize: '0.78rem',
                        }}
                      >
                        {tech}
                      </span>
                    ))}
                  </div>
                </div>
              </article>
            ))}
          </div>
        </section>

        {/* Resume Section */}
        <section
          id="resume"
          style={{
            backgroundColor: '#0f172a',
            border: '1px solid #1e293b',
            borderRadius: '14px',
            padding: '1.75rem',
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '1.25rem',
          }}
        >
          <div style={{ maxWidth: '640px' }}>
            <h2 style={{ fontSize: '1.5rem', margin: '0 0 0.45rem', color: '#f8fafc' }}>Resume &amp; Achievements</h2>
            <p style={{ color: '#cbd5e1', fontSize: '0.95rem', margin: 0 }}>
              Includes B.Tech CSE coursework at REVA University, Codomax Full-Stack Web Development Internship, IdeateBLR ’26 &amp; Smart India Hackathon prototypes, and consistent DSA practice on LeetCode and HackerRank.
            </p>
          </div>
          <button
            type="button"
            onClick={() => window.print()}
            style={{
              padding: '0.75rem 1.3rem',
              borderRadius: '8px',
              border: 'none',
              backgroundColor: '#0284c7',
              color: '#ffffff',
              fontWeight: 600,
              fontSize: '0.93rem',
              cursor: 'pointer',
            }}
          >
            Print / Save Resume PDF
          </button>
        </section>

        {/* Contact Section */}
        <section id="contact">
          <h2 style={{ fontSize: '1.65rem', margin: '0 0 0.6rem', color: '#f8fafc' }}>Contact</h2>
          <p style={{ color: '#cbd5e1', margin: '0 0 1rem', maxWidth: '620px' }}>
            Open to software engineering internships, hackathon collaborations, and full-stack or AI/ML projects.
          </p>
          <div style={{ display: 'flex', gap: '1rem', flexWrap: 'wrap' }}>
            <a
              href="https://github.com/Archana2007TA"
              target="_blank"
              rel="noreferrer"
              style={{
                padding: '0.65rem 1.15rem',
                borderRadius: '8px',
                backgroundColor: '#0f172a',
                border: '1px solid #334155',
                color: '#38bdf8',
                textDecoration: 'none',
                fontWeight: 500,
              }}
            >
              GitHub: github.com/Archana2007TA
            </a>
            <a
              href="https://github.com/Archana2007TA/developer_portfolio"
              target="_blank"
              rel="noreferrer"
              style={{
                padding: '0.65rem 1.15rem',
                borderRadius: '8px',
                backgroundColor: '#0f172a',
                border: '1px solid #334155',
                color: '#cbd5e1',
                textDecoration: 'none',
                fontWeight: 500,
              }}
            >
              Portfolio Source Repository
            </a>
          </div>
        </section>
      </main>

      <footer style={{ borderTop: '1px solid #1e293b', padding: '1.5rem', textAlign: 'center', color: '#64748b', fontSize: '0.88rem' }}>
        © 2026 Archana T A • Built with React, TypeScript &amp; Vite
      </footer>
    </div>
  );
}
