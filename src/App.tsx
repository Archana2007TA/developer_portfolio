import fsafeImg from "./assets/img_project_fsafe.png";
import chronoImg from "./assets/img_project_chronoshield.jpg";
import vanaImg from "./assets/img_project_vanarakshak.jpg";
import mineImg from "./assets/img_project_minesafe.jpg";

interface ProjectItem {
    id: string;
    title: string;
    category: string;
    description: string;
    stack: string[];
    image?: string;
    repoUrl: string;
    liveUrl?: string;
}

const PROJECTS: ProjectItem[] = [
    {
        id: "fsafe",
        title: "Fsafe — Safety Campus",
        category: "Hackathon Prototype",
        description:
            "Campus safety and incident-reporting web platform built for student safety alerts, SOS support, and real-time campus safety coordination.",
        stack: ["React", "Vite", "Supabase", "Campus Safety"],
        image: fsafeImg,
        repoUrl: "https://github.com/ANTOJERRIN/Fsafe.git",
        liveUrl: "https://fsafe.onrender.com/",
    },
    {
        id: "chronoshield",
        title: "ChronoShield",
        category: "AI & Spatial Analytics",
        description:
            "Urban climate intelligence and spatial prediction engine that forecasts street-level heat islands and PM2.5 pollution spikes using road-network graphs and geospatial modeling.",
        stack: ["Python", "GeoPandas", "LightGBM", "PyTorch", "FastAPI", "PostGIS", "Leaflet.js"],
        image: chronoImg,
        repoUrl: "https://github.com/Archana2007TA",
    },
    {
        id: "vanarakshak",
        title: "Vanarakshak",
        category: "IdeateBLR '26 Prototype",
        description:
            "AI-powered forest monitoring and wildlife sanctuary management system combining acoustic anomaly alerts, camera-trap detection, and real-time zone risk visualization.",
        stack: ["AI Risk Scoring", "Acoustic Monitoring", "Camera Trap CV", "Interactive Zone Map"],
        image: vanaImg,
        repoUrl: "https://github.com/Archana2007TA",
    },
    {
        id: "minesafe",
        title: "MineSafe Vision",
        category: "Smart India Hackathon",
        description:
            "AI driver-assistance prototype for open-cast mining vehicles featuring fog visibility detection, obstacle and vehicle collision warnings, and ESP32 sensor integration.",
        stack: ["Computer Vision", "YOLO", "Time-to-Collision", "ESP32 Sensors", "Vercel"],
        image: mineImg,
        repoUrl: "https://github.com/Archana2007TA",
    },
];

const SKILL_GROUPS = [
    {
        title: "Programming Languages",
        accent: "#38bdf8",
        skills: ["Python", "C", "JavaScript (ES6+)", "TypeScript", "SQL"],
    },
    {
        title: "Frontend Development",
        accent: "#38bdf8",
        skills: ["React", "HTML5", "CSS3", "Responsive Design", "Leaflet.js"],
    },
    {
        title: "Backend & Databases",
        accent: "#38bdf8",
        skills: ["Node.js", "Express.js", "FastAPI", "MySQL", "PostgreSQL", "Supabase", "MongoDB"],
    },
    {
        title: "Tools & Cloud",
        accent: "#38bdf8",
        skills: ["Git", "GitHub", "Vercel", "VS Code", "Linux / Bash"],
    },
];

export default function App() {
    return (
        <div
            style={{
                minHeight: "100vh",
                backgroundColor: "#060911",
                color: "#f8fafc",
                fontFamily: "system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif",
            }}
        >
            {/* Top Navigation Bar */}
            <header
                style={{
                    position: "sticky",
                    top: 0,
                    zIndex: 20,
                    backgroundColor: "rgba(6, 9, 17, 0.92)",
                    borderBottom: "1px solid #162033",
                    backdropFilter: "blur(8px)",
                }}
            >
                <div
                    style={{
                        maxWidth: 1120,
                        margin: "0 auto",
                        padding: "1rem 1.5rem",
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "center",
                        flexWrap: "wrap",
                        gap: "1rem",
                    }}
                >
                    <a href="#top" style={{ textDecoration: "none", fontWeight: 700, fontSize: "1.1rem", color: "#ffffff" }}>
                        Archana <span style={{ color: "#38bdf8" }}>T A</span>
                    </a>
                    <nav style={{ display: "flex", gap: "1.5rem", flexWrap: "wrap", fontSize: "0.92rem" }}>
                        <a href="#about" style={{ color: "#cbd5e1", textDecoration: "none" }}>About</a>
                        <a href="#education" style={{ color: "#cbd5e1", textDecoration: "none" }}>Education</a>
                        <a href="#skills" style={{ color: "#cbd5e1", textDecoration: "none" }}>Skills</a>
                        <a href="#projects" style={{ color: "#cbd5e1", textDecoration: "none" }}>Projects</a>
                        <a href="#resume" style={{ color: "#cbd5e1", textDecoration: "none" }}>Resume</a>
                        <a href="#contact" style={{ color: "#cbd5e1", textDecoration: "none" }}>Contact</a>
                    </nav>
                </div>
            </header>

            <main id="top" style={{ maxWidth: 1120, margin: "0 auto", padding: "3rem 1.5rem 4rem" }}>
                {/* Hero / About Section */}
                <section id="about" style={{ marginBottom: "4.5rem" }}>
                    <div
                        style={{
                            display: "inline-block",
                            backgroundColor: "#0c192e",
                            border: "1px solid #17325c",
                            color: "#38bdf8",
                            padding: "0.35rem 0.85rem",
                            borderRadius: 999,
                            fontSize: "0.85rem",
                            fontWeight: 500,
                            marginBottom: "1.25rem",
                        }}
                    >
                        Computer Science &amp; Engineering · Full-Stack &amp; AI/ML Builder
                    </div>

                    <h1 style={{ margin: "0 0 1rem", fontSize: "clamp(2.25rem, 5vw, 3.5rem)", fontWeight: 800, color: "#ffffff", lineHeight: 1.1 }}>
                        Hi, I&apos;m <span style={{ color: "#38bdf8" }}>Archana T A</span>
                    </h1>

                    <p style={{ margin: "0 0 1.75rem", maxWidth: 740, color: "#cbd5e1", fontSize: "1.1rem", lineHeight: 1.65 }}>
                        3rd-semester B.Tech Computer Science &amp; Engineering student at REVA University passionate about building clean
                        full-stack web applications, geospatial &amp; computer-vision prototypes, and strong algorithmic foundations in
                        Python, C, and SQL.
                    </p>

                    <div style={{ display: "flex", gap: "0.9rem", flexWrap: "wrap", marginBottom: "2.25rem" }}>
                        <a
                            href="#projects"
                            style={{
                                backgroundColor: "#2563eb",
                                color: "#ffffff",
                                padding: "0.7rem 1.25rem",
                                borderRadius: 8,
                                textDecoration: "none",
                                fontWeight: 600,
                                fontSize: "0.95rem",
                            }}
                        >
                            View Featured Projects
                        </a>
                        <a
                            href="https://github.com/Archana2007TA"
                            target="_blank"
                            rel="noreferrer"
                            style={{
                                backgroundColor: "#0d1526",
                                border: "1px solid #1e2d4a",
                                color: "#e2e8f0",
                                padding: "0.7rem 1.25rem",
                                borderRadius: 8,
                                textDecoration: "none",
                                fontWeight: 600,
                                fontSize: "0.95rem",
                            }}
                        >
                            GitHub Profile
                        </a>
                    </div>

                    <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(220px, 1fr))", gap: "1rem" }}>
                        {[
                            { label: "CORE FOCUS", value: "Full-Stack & AI/ML" },
                            { label: "HACKATHONS", value: "SIH, IdeateBLR '26 & Fsafe" },
                            { label: "PROBLEM SOLVING", value: "DSA & SQL Practice" },
                            { label: "DEPLOYMENTS", value: "Vercel & Supabase" },
                        ].map((stat) => (
                            <div
                                key={stat.label}
                                style={{
                                    backgroundColor: "#0c1322",
                                    border: "1px solid #182338",
                                    borderRadius: 10,
                                    padding: "1.1rem 1.2rem",
                                }}
                            >
                                <div style={{ fontSize: "0.72rem", letterSpacing: "0.08em", color: "#64748b", fontWeight: 700, marginBottom: "0.35rem" }}>
                                    {stat.label}
                                </div>
                                <div style={{ fontSize: "1rem", fontWeight: 700, color: "#f8fafc" }}>{stat.value}</div>
                            </div>
                        ))}
                    </div>
                </section>

                {/* Education & Training Section */}
                <section id="education" style={{ marginBottom: "4.5rem" }}>
                    <h2 style={{ margin: "0 0 1.4rem", fontSize: "1.75rem", fontWeight: 700, color: "#ffffff" }}>
                        Education &amp; Training
                    </h2>
                    <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(300px, 1fr))", gap: "1.25rem" }}>
                        <div
                            style={{
                                backgroundColor: "#0c1322",
                                border: "1px solid #182338",
                                borderRadius: 12,
                                padding: "1.5rem",
                            }}
                        >
                            <div style={{ color: "#38bdf8", fontSize: "0.85rem", fontWeight: 600, marginBottom: "0.45rem" }}>
                                Undergraduate Degree
                            </div>
                            <h3 style={{ margin: "0 0 0.35rem", fontSize: "1.2rem", color: "#ffffff" }}>
                                B.Tech in Computer Science &amp; Engineering
                            </h3>
                            <div style={{ color: "#94a3b8", fontSize: "0.92rem", marginBottom: "0.85rem" }}>
                                REVA University, Bengaluru
                            </div>
                            <p style={{ margin: 0, color: "#cbd5e1", fontSize: "0.94rem", lineHeight: 1.6 }}>
                                Coursework in Data Structures &amp; Algorithms, C &amp; Python Programming, Database Management Systems
                                (MySQL), Web Technologies, and Discrete Mathematics.
                            </p>
                        </div>

                        <div
                            style={{
                                backgroundColor: "#0c1322",
                                border: "1px solid #182338",
                                borderRadius: 12,
                                padding: "1.5rem",
                            }}
                        >
                            <div style={{ color: "#38bdf8", fontSize: "0.85rem", fontWeight: 600, marginBottom: "0.45rem" }}>
                                Hands-On Development
                            </div>
                            <h3 style={{ margin: "0 0 0.35rem", fontSize: "1.2rem", color: "#ffffff" }}>
                                Full-Stack Web Development Internship
                            </h3>
                            <div style={{ color: "#94a3b8", fontSize: "0.92rem", marginBottom: "0.85rem" }}>
                                Codomax Digital Solutions · 2026
                            </div>
                            <p style={{ margin: 0, color: "#cbd5e1", fontSize: "0.94rem", lineHeight: 1.6 }}>
                                Built and deployed responsive full-stack applications including DevBlog with REST APIs, Supabase
                                authentication, PostgreSQL CRUD operations, and Vercel hosting.
                            </p>
                        </div>
                    </div>
                </section>

                {/* Technical Skills Section */}
                <section id="skills" style={{ marginBottom: "4.5rem" }}>
                    <h2 style={{ margin: "0 0 1.4rem", fontSize: "1.75rem", fontWeight: 700, color: "#ffffff" }}>
                        Technical Skills
                    </h2>
                    <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(230px, 1fr))", gap: "1.15rem" }}>
                        {SKILL_GROUPS.map((group) => (
                            <div
                                key={group.title}
                                style={{
                                    backgroundColor: "#0c1322",
                                    border: "1px solid #182338",
                                    borderRadius: 12,
                                    padding: "1.35rem",
                                }}
                            >
                                <h3 style={{ margin: "0 0 0.9rem", fontSize: "1rem", fontWeight: 700, color: group.accent }}>
                                    {group.title}
                                </h3>
                                <div style={{ display: "flex", flexWrap: "wrap", gap: "0.45rem" }}>
                                    {group.skills.map((skill) => (
                                        <span
                                            key={skill}
                                            style={{
                                                backgroundColor: "#141f35",
                                                border: "1px solid #223252",
                                                color: "#e2e8f0",
                                                padding: "0.3rem 0.65rem",
                                                borderRadius: 6,
                                                fontSize: "0.84rem",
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

                {/* Featured Projects & Hackathons Section */}
                <section id="projects" style={{ marginBottom: "4.5rem" }}>
                    <h2 style={{ margin: "0 0 0.4rem", fontSize: "1.75rem", fontWeight: 700, color: "#ffffff" }}>
                        Featured Projects &amp; Hackathons
                    </h2>
                    <p style={{ margin: "0 0 1.5rem", color: "#94a3b8", fontSize: "0.98rem" }}>
                        Selected hackathon prototypes and engineering builds combining AI, spatial intelligence, campus safety, and web development.
                    </p>

                    <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(260px, 1fr))", gap: "1.25rem" }}>
                        {PROJECTS.map((project) => (
                            <article
                                key={project.id}
                                style={{
                                    backgroundColor: "#0c1322",
                                    border: "1px solid #182338",
                                    borderRadius: 12,
                                    overflow: "hidden",
                                    display: "flex",
                                    flexDirection: "column",
                                    justifyContent: "space-between",
                                }}
                            >
                                <div>
                                    {project.image && (
                                        <img
                                            src={project.image}
                                            alt={project.title}
                                            style={{ width: "100%", height: 185, objectFit: "cover", display: "block" }}
                                        />
                                    )}
                                    <div style={{ padding: "1.25rem" }}>
                                        <div style={{ color: "#38bdf8", fontSize: "0.8rem", fontWeight: 600, marginBottom: "0.35rem" }}>
                                            {project.category}
                                        </div>
                                        <h3 style={{ margin: "0 0 0.55rem", fontSize: "1.15rem", fontWeight: 700, color: "#ffffff" }}>
                                            {project.title}
                                        </h3>
                                        <p style={{ margin: "0 0 1rem", color: "#cbd5e1", fontSize: "0.9rem", lineHeight: 1.55 }}>
                                            {project.description}
                                        </p>
                                        <div style={{ display: "flex", flexWrap: "wrap", gap: "0.4rem" }}>
                                            {project.stack.map((tech) => (
                                                <span
                                                    key={tech}
                                                    style={{
                                                        backgroundColor: "#141f35",
                                                        border: "1px solid #223252",
                                                        color: "#cbd5e1",
                                                        padding: "0.22rem 0.55rem",
                                                        borderRadius: 5,
                                                        fontSize: "0.78rem",
                                                    }}
                                                >
                                                    {tech}
                                                </span>
                                            ))}
                                        </div>
                                    </div>
                                </div>

                                <div
                                    style={{
                                        padding: "0.85rem 1.25rem 1.15rem",
                                        borderTop: "1px solid #141e30",
                                        display: "flex",
                                        gap: "1rem",
                                        flexWrap: "wrap",
                                        fontSize: "0.86rem",
                                    }}
                                >
                                    <a href={project.repoUrl} target="_blank" rel="noreferrer" style={{ color: "#60a5fa", textDecoration: "none", fontWeight: 600 }}>
                                        GitHub →
                                    </a>
                                    {project.liveUrl && (
                                        <a href={project.liveUrl} target="_blank" rel="noreferrer" style={{ color: "#38bdf8", textDecoration: "none", fontWeight: 600 }}>
                                            Live Demo →
                                        </a>
                                    )}
                                </div>
                            </article>
                        ))}
                    </div>
                </section>

                {/* Resume & Achievements Section */}
                <section
                    id="resume"
                    style={{
                        marginBottom: "3.5rem",
                        backgroundColor: "#0c1322",
                        border: "1px solid #182338",
                        borderRadius: 12,
                        padding: "1.75rem",
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "center",
                        flexWrap: "wrap",
                        gap: "1.25rem",
                    }}
                >
                    <div style={{ maxWidth: 680 }}>
                        <h2 style={{ margin: "0 0 0.5rem", fontSize: "1.5rem", fontWeight: 700, color: "#ffffff" }}>
                            Resume &amp; Achievements
                        </h2>
                        <p style={{ margin: 0, color: "#cbd5e1", fontSize: "0.95rem", lineHeight: 1.6 }}>
                            Includes B.Tech CSE coursework at REVA University, Codomax Full-Stack Web Development Internship, Fsafe
                            Safety Campus, IdeateBLR &apos;26 &amp; Smart India Hackathon prototypes, and consistent DSA practice on
                            LeetCode and HackerRank.
                        </p>
                    </div>
                    <button
                        type="button"
                        onClick={() => window.print()}
                        style={{
                            backgroundColor: "#0284c7",
                            color: "#ffffff",
                            border: "none",
                            borderRadius: 8,
                            padding: "0.7rem 1.2rem",
                            fontWeight: 600,
                            fontSize: "0.9rem",
                            cursor: "pointer",
                        }}
                    >
                        Print / Save Resume PDF
                    </button>
                </section>

                {/* Contact Section */}
                <section id="contact" style={{ marginBottom: "2.5rem" }}>
                    <h2 style={{ margin: "0 0 0.45rem", fontSize: "1.6rem", fontWeight: 700, color: "#ffffff" }}>Contact</h2>
                    <p style={{ margin: "0 0 1.25rem", color: "#94a3b8", fontSize: "0.96rem" }}>
                        Open to software engineering internships, hackathon collaborations, and full-stack or AI/ML projects.
                    </p>
                    <div style={{ display: "flex", gap: "0.9rem", flexWrap: "wrap" }}>
                        <a
                            href="https://github.com/Archana2007TA"
                            target="_blank"
                            rel="noreferrer"
                            style={{
                                backgroundColor: "#0c1322",
                                border: "1px solid #1e2d4a",
                                color: "#38bdf8",
                                padding: "0.65rem 1.1rem",
                                borderRadius: 8,
                                textDecoration: "none",
                                fontWeight: 600,
                                fontSize: "0.9rem",
                            }}
                        >
                            GitHub: github.com/Archana2007TA
                        </a>
                        <a
                            href="https://github.com/Archana2007TA/developer_portfolio"
                            target="_blank"
                            rel="noreferrer"
                            style={{
                                backgroundColor: "#0c1322",
                                border: "1px solid #1e2d4a",
                                color: "#e2e8f0",
                                padding: "0.65rem 1.1rem",
                                borderRadius: 8,
                                textDecoration: "none",
                                fontWeight: 600,
                                fontSize: "0.9rem",
                            }}
                        >
                            Portfolio Source Repository
                        </a>
                    </div>
                </section>
            </main>

            <footer
                style={{
                    borderTop: "1px solid #141e30",
                    padding: "1.4rem 1.5rem",
                    textAlign: "center",
                    color: "#64748b",
                    fontSize: "0.84rem",
                }}
            >
                © 2026 Archana T A · Built with React, TypeScript &amp; Vite
            </footer>
        </div>
    );
}