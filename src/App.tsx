import fsafeImg from "./assets/img_project_fsafe.png";

interface HackathonProject {
    id: string;
    title: string;
    eventBadge: string;
    tagline: string;
    description: string;
    stack: string[];
    image?: string;
    repoUrl: string;
    liveUrl?: string;
}

interface EducationItem {
    degree: string;
    institution: string;
    location: string;
    period: string;
    focus: string;
}

interface SkillGroup {
    category: string;
    items: string[];
}

const EDUCATION: EducationItem[] = [
    {
        degree: "B.Tech in Artificial Intelligence and Machine Learning (AIML)",
        institution: "REVA University",
        location: "Bengaluru, India",
        period: "Pursuing",
        focus: "AI/ML, Data Structures & Algorithms, Object-Oriented Programming, Database Systems, Web Development",
    },
];

const SKILLS: SkillGroup[] = [
    {
        category: "Languages",
        items: ["Python", "TypeScript", "JavaScript", "C", "Java", "Kotlin", "SQL"],
    },
    {
        category: "Frontend & Full-Stack",
        items: ["React", "Vite", "HTML5", "CSS3", "Supabase", "FastAPI", "Flask"],
    },
    {
        category: "AI / ML & Data",
        items: ["Computer Vision", "YOLO / OpenCV", "Scikit-learn", "Data Analysis & Visualization"],
    },
    {
        category: "Tools & DevOps",
        items: ["Git & GitHub", "Docker", "VS Code", "Vercel", "Render"],
    },
];

const HACKATHON_PROJECTS: HackathonProject[] = [
    {
        id: "fsafe",
        title: "Fsafe — Safety Campus",
        eventBadge: "Hackathon Project",
        tagline: "Campus Safety & Incident Alert Platform",
        description:
            "Real-time campus safety and incident-reporting platform built for student safety alerts, SOS support, and Safe Walk coordination.",
        stack: ["React", "Vite", "Supabase", "Campus Safety"],
        image: fsafeImg,
        repoUrl: "https://github.com/ANTOJERRIN/Fsafe.git",
        liveUrl: "https://fsafe.onrender.com/",
    },
    {
        id: "minesafe_vision",
        title: "MineSafe Vision",
        eventBadge: "Smart India Hackathon (SIH)",
        tagline: "Open-Cast Mining Fog & Obstacle Alert System",
        description:
            "Driver assistance and safety alert prototype for foggy open-cast mining zones using object detection, visibility checks, and hazard warnings.",
        stack: ["Python", "Computer Vision", "Object Detection", "Safety Alerts"],
        repoUrl: "https://github.com/Archana2007TA",
    },
    {
        id: "vanarakshak",
        title: "Vanarakshak",
        eventBadge: "IdeateBLR '26",
        tagline: "AI Forest Monitoring & Wildlife Protection System",
        description:
            "Forest monitoring and wildlife sanctuary safety solution combining vision-based detection, telemetry, and rapid alert workflows.",
        stack: ["Python", "Computer Vision", "Web & Cloud", "Wildlife Conservation"],
        repoUrl: "https://github.com/Archana2007TA",
    },
    {
        id: "chronoshield",
        title: "ChronoShield",
        eventBadge: "Project / Concept",
        tagline: "Urban Microclimate & PM2.5 Spatial Prediction Engine",
        description:
            "Spatial prediction engine modeling urban heat and PM2.5 air quality patterns across city grids with interactive visual overlays.",
        stack: ["Python", "FastAPI", "Scikit-learn", "Spatial Analytics", "React"],
        repoUrl: "https://github.com/Archana2007TA",
    },
];

export default function App() {
    return (
        <div
            style={{
                minHeight: "100vh",
                backgroundColor: "#090d16",
                color: "#f8fafc",
                fontFamily: "system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif",
                lineHeight: 1.6,
            }}
        >
            <main style={{ maxWidth: 1000, margin: "0 auto", padding: "3rem 1.5rem" }}>
                {/* Header / Intro */}
                <header style={{ marginBottom: "3rem", borderBottom: "1px solid #1e293b", paddingBottom: "2rem" }}>
                    <p style={{ margin: "0 0 0.5rem", color: "#38bdf8", fontWeight: 600, fontSize: 14 }}>
                        AI &amp; ML · Full-Stack Web · Hackathons
                    </p>
                    <h1 style={{ margin: "0 0 0.5rem", color: "#ffffff", fontSize: "2.25rem" }}>Archana T A</h1>
                    <p style={{ margin: 0, color: "#cbd5e1", fontSize: "1.05rem" }}>
                        B.Tech AIML student building practical AI, full-stack web applications, and safety-focused hackathon solutions.
                    </p>
                </header>

                {/* Education Section */}
                <section style={{ marginBottom: "3rem" }}>
                    <h2 style={{ margin: "0 0 1rem", color: "#ffffff", fontSize: "1.5rem" }}>Education</h2>
                    <div style={{ display: "grid", gap: "1rem" }}>
                        {EDUCATION.map((edu) => (
                            <div
                                key={edu.institution}
                                style={{
                                    backgroundColor: "#0f172a",
                                    border: "1px solid #1e293b",
                                    borderRadius: 12,
                                    padding: "1.25rem",
                                }}
                            >
                                <div style={{ display: "flex", justifyContent: "space-between", flexWrap: "wrap", gap: "0.5rem" }}>
                                    <h3 style={{ margin: 0, color: "#ffffff", fontSize: "1.125rem" }}>{edu.degree}</h3>
                                    <span style={{ color: "#94a3b8", fontSize: 14 }}>{edu.period}</span>
                                </div>
                                <p style={{ margin: "0.35rem 0 0.5rem", color: "#38bdf8", fontWeight: 500 }}>
                                    {edu.institution} — {edu.location}
                                </p>
                                <p style={{ margin: 0, color: "#cbd5e1", fontSize: 14 }}>{edu.focus}</p>
                            </div>
                        ))}
                    </div>
                </section>

                {/* Skills Section */}
                <section style={{ marginBottom: "3rem" }}>
                    <h2 style={{ margin: "0 0 1rem", color: "#ffffff", fontSize: "1.5rem" }}>Skills</h2>
                    <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(220px, 1fr))", gap: "1rem" }}>
                        {SKILLS.map((group) => (
                            <div
                                key={group.category}
                                style={{
                                    backgroundColor: "#0f172a",
                                    border: "1px solid #1e293b",
                                    borderRadius: 12,
                                    padding: "1.25rem",
                                }}
                            >
                                <h3 style={{ margin: "0 0 0.75rem", color: "#ffffff", fontSize: "1rem" }}>{group.category}</h3>
                                <div style={{ display: "flex", flexWrap: "wrap", gap: "0.4rem" }}>
                                    {group.items.map((item) => (
                                        <span
                                            key={item}
                                            style={{
                                                backgroundColor: "#1e293b",
                                                color: "#e2e8f0",
                                                padding: "0.25rem 0.6rem",
                                                borderRadius: 6,
                                                fontSize: 13,
                                            }}
                                        >
                                            {item}
                                        </span>
                                    ))}
                                </div>
                            </div>
                        ))}
                    </div>
                </section>

                {/* Hackathons & Projects Section */}
                <section>
                    <h2 style={{ margin: "0 0 1rem", color: "#ffffff", fontSize: "1.5rem" }}>Hackathons &amp; Projects</h2>
                    <div style={{ display: "grid", gap: "1.5rem" }}>
                        {HACKATHON_PROJECTS.map((project) => (
                            <article
                                key={project.id}
                                style={{
                                    backgroundColor: "#0f172a",
                                    border: "1px solid #1e293b",
                                    borderRadius: 12,
                                    padding: "1.25rem",
                                }}
                            >
                                {project.image && (
                                    <img
                                        src={project.image}
                                        alt={project.title}
                                        style={{
                                            width: "100%",
                                            maxHeight: 280,
                                            objectFit: "cover",
                                            borderRadius: 8,
                                            marginBottom: "1rem",
                                        }}
                                    />
                                )}
                                <div style={{ display: "flex", alignItems: "center", gap: "0.75rem", flexWrap: "wrap", marginBottom: "0.25rem" }}>
                                    <h3 style={{ margin: 0, color: "#ffffff", fontSize: "1.25rem" }}>{project.title}</h3>
                                    <span
                                        style={{
                                            backgroundColor: "#172554",
                                            color: "#93c5fd",
                                            border: "1px solid #1d4ed8",
                                            padding: "0.15rem 0.55rem",
                                            borderRadius: 999,
                                            fontSize: 12,
                                            fontWeight: 600,
                                        }}
                                    >
                                        {project.eventBadge}
                                    </span>
                                </div>
                                <p style={{ margin: "0 0 0.6rem", color: "#94a3b8", fontSize: 14 }}>{project.tagline}</p>
                                <p style={{ margin: "0 0 0.9rem", color: "#e2e8f0" }}>{project.description}</p>
                                <div style={{ display: "flex", flexWrap: "wrap", gap: "0.45rem", marginBottom: "1rem" }}>
                                    {project.stack.map((tech) => (
                                        <span
                                            key={tech}
                                            style={{
                                                backgroundColor: "#1e293b",
                                                color: "#f1f5f9",
                                                padding: "0.25rem 0.6rem",
                                                borderRadius: 6,
                                                fontSize: 13,
                                            }}
                                        >
                                            {tech}
                                        </span>
                                    ))}
                                </div>
                                <div style={{ display: "flex", gap: "1.25rem", flexWrap: "wrap" }}>
                                    <a href={project.repoUrl} target="_blank" rel="noreferrer" style={{ color: "#60a5fa", fontWeight: 500 }}>
                                        GitHub Repository
                                    </a>
                                    {project.liveUrl && (
                                        <a href={project.liveUrl} target="_blank" rel="noreferrer" style={{ color: "#38bdf8", fontWeight: 500 }}>
                                            Live Demo
                                        </a>
                                    )}
                                </div>
                            </article>
                        ))}
                    </div>
                </section>
            </main>
        </div>
    );
}