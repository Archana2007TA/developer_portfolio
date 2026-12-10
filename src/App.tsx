import fsafeImg from "./assets/img_project_fsafe.png";

interface Project {
    id: string;
    title: string;
    tagline: string;
    description: string;
    tags: string[];
    image?: string;
    repoUrl: string;
    liveUrl?: string;
}

const PROJECTS: Project[] = [
    {
        id: "fsafe",
        title: "Fsafe — Safety Campus",
        tagline: "Campus Safety & Incident Alert Platform",
        description:
            "Real-time campus safety and incident-reporting web platform built for student safety alerts, SOS support, and Safe Walk coordination.",
        tags: ["React", "Vite", "Supabase", "Campus Safety"],
        image: fsafeImg,
        repoUrl: "https://github.com/ANTOJERRIN/Fsafe.git", // Replace with your exact Fsafe repo URL
        liveUrl: "https://fsafe.onrender.com/", // Replace with your friend's Vercel URL
    },
    {
        id: "minesafe_vision",
        title: "MineSafe Vision",
        tagline: "Open-Cast Mining Fog & Obstacle Alert System",
        description:
            "Real-time computer vision safety system cutting through heavy mine dust and fog to detect haul-road obstacles and trigger operator warnings.",
        tags: ["Python", "OpenCV", "Object Detection", "Edge Alerts"],
        repoUrl: "https://github.com/Archana2007TA",
    },
    {
        id: "vanarakshak",
        title: "Vanarakshak",
        tagline: "AI Forest Monitoring & Wildlife Sanctuary Management",
        description:
            "Intelligent conservation platform integrating camera-trap vision classification, perimeter telemetry, and ranger patrol dispatch.",
        tags: ["Python", "Computer Vision", "FastAPI", "React", "Supabase"],
        repoUrl: "https://github.com/Archana2007TA",
    },
    {
        id: "chronoshield",
        title: "ChronoShield",
        tagline: "Urban Heat & PM2.5 Spatial Prediction Engine",
        description:
            "Predicts hyperlocal urban heat islands and PM2.5 particulate dispersion across city grids using spatial-temporal ML and interactive overlays.",
        tags: ["Python", "FastAPI", "Scikit-learn", "Spatial GIS", "React"],
        repoUrl: "https://github.com/Archana2007TA",
    },
];

export default function App() {
    return (
        <main
            style={{
                fontFamily: "system-ui, sans-serif",
                maxWidth: 960,
                margin: "0 auto",
                padding: "2rem",
                color: "#f8fafc",
                backgroundColor: "#090d16",
                minHeight: "100vh",
            }}
        >
            <h1 style={{ color: "#ffffff" }}>Archana T A</h1>
            <p style={{ color: "#cbd5e1" }}>Computer Science &amp; Full-Stack / AI-ML Engineering Student</p>

            <section style={{ display: "grid", gap: "1.5rem", marginTop: "2rem" }}>
                {PROJECTS.map((project) => (
                    <article
                        key={project.id}
                        style={{
                            border: "1px solid #1e293b",
                            backgroundColor: "#0f172a",
                            borderRadius: 12,
                            padding: "1.25rem",
                        }}
                    >
                        {project.image && (
                            <img
                                src={project.image}
                                alt={project.title}
                                style={{ width: "100%", maxHeight: 260, objectFit: "cover", borderRadius: 8, marginBottom: "1rem" }}
                            />
                        )}
                        <h2 style={{ margin: "0 0 0.25rem", color: "#ffffff" }}>{project.title}</h2>
                        <p style={{ margin: "0 0 0.75rem", color: "#94a3b8" }}>{project.tagline}</p>
                        <p style={{ margin: "0 0 0.75rem", color: "#e2e8f0" }}>{project.description}</p>
                        <div style={{ display: "flex", flexWrap: "wrap", gap: "0.5rem", marginBottom: "1rem" }}>
                            {project.tags.map((tag) => (
                                <span
                                    key={tag}
                                    style={{
                                        background: "#1e293b",
                                        color: "#f1f5f9",
                                        padding: "0.25rem 0.6rem",
                                        borderRadius: 6,
                                        fontSize: 13,
                                    }}
                                >
                                    {tag}
                                </span>
                            ))}
                        </div>
                        <div style={{ display: "flex", gap: "1rem" }}>
                            <a href={project.repoUrl} target="_blank" rel="noreferrer" style={{ color: "#60a5fa" }}>
                                GitHub Repo
                            </a>
                            {project.liveUrl && (
                                <a href={project.liveUrl} target="_blank" rel="noreferrer" style={{ color: "#60a5fa" }}>
                                    Live Demo (Vercel)
                                </a>
                            )}
                        </div>
                    </article>
                ))}
            </section>
        </main>
    );
}