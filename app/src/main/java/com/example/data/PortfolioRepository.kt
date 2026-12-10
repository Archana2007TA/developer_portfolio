package com.example.data

import com.example.R
import com.example.model.EducationCourse
import com.example.model.EducationProfile
import com.example.model.HeroStat
import com.example.model.ProjectCategory
import com.example.model.ProjectItem
import com.example.model.ResumeExperienceItem
import com.example.model.SkillCategoryType
import com.example.model.SkillGroup
import com.example.model.SkillItem

object PortfolioRepository {

    const val DEVELOPER_NAME = "Archana T A"
    const val DEVELOPER_ROLE = "Computer Science & Full-Stack / AI-ML Engineering Student"
    const val EMAIL = "archanata207@gmail.com"
    const val GITHUB_URL = "https://github.com/Archana2007TA"
    const val LINKEDIN_URL = "https://www.linkedin.com/in/archana-ta"

    val heroStats = listOf(
        HeroStat(value = "4+", label = "Core Systems Built"),
        HeroStat(value = "AI / Full-Stack", label = "Engineering Focus"),
        HeroStat(value = "REVA Univ.", label = "B.Tech CSE"),
    )

    val educationProfile = EducationProfile(
        degree = "B.Tech in Computer Science & Engineering",
        institution = "REVA University",
        location = "Bengaluru, India",
        duration = "2024 – 2028",
        currentSemester = "Current Focus • Core CS Semester",
        focusSummary = "Building strong algorithmic problem-solving, relational schema engineering, full-stack web architecture, and applied machine learning skills.",
        courses = listOf(
            EducationCourse(
                code = "CS-DSA",
                title = "Data Structures & Algorithms",
                focusDetail = "Trees, graphs, dynamic programming, spatial indexing, and asymptotic complexity optimization.",
            ),
            EducationCourse(
                code = "CS-DBMS",
                title = "Database Management Systems",
                focusDetail = "Relational normalization, SQL query tuning, ACID transactions, and PostgreSQL/Supabase modeling.",
            ),
            EducationCourse(
                code = "CS-WEB",
                title = "Web Technologies",
                focusDetail = "Modern React/TypeScript SPA design, REST APIs, authentication flows, and responsive UI systems.",
            ),
            EducationCourse(
                code = "MA-DM",
                title = "Discrete Mathematics",
                focusDetail = "Graph theory, combinatorics, propositional logic, and mathematical foundations for ML.",
            ),
        ),
        highlights = listOf(
            "Architected end-to-end environmental AI, computer vision, and full-stack web platforms alongside core CS coursework.",
            "Active builder in hackathons and interdisciplinary engineering prototypes combining FastAPI, React, and spatial analytics.",
            "Hands-on experience bridging edge IoT telemetry alerts with cloud-backed dashboards and relational databases.",
        ),
    )

    val skillGroups = listOf(
        SkillGroup(
            category = SkillCategoryType.LANGUAGES,
            title = "Programming Languages",
            subtitle = "Core systems, scripting, typed web, and relational querying",
            skills = listOf(
                SkillItem("Python", 0.92f, "Primary", "ML pipelines, FastAPI backends, OpenCV vision"),
                SkillItem("JavaScript / TypeScript", 0.88f, "Strong", "Typed React interfaces, Node.js services"),
                SkillItem("C", 0.82f, "Core CS", "Memory management, pointers, DSA implementations"),
                SkillItem("SQL", 0.86f, "Strong", "Complex joins, indexing, schema design & analytics"),
            ),
        ),
        SkillGroup(
            category = SkillCategoryType.WEB_FRAMEWORKS,
            title = "Frontend & Backend",
            subtitle = "End-to-end responsive web applications and high-speed APIs",
            skills = listOf(
                SkillItem("React", 0.88f, "Strong", "Component architecture, hooks, responsive SPAs"),
                SkillItem("HTML5 / CSS3", 0.90f, "Strong", "Semantic layout, Tailwind CSS, accessible contrast"),
                SkillItem("Node.js / Express", 0.83f, "Proficient", "REST APIs, JWT auth middleware, CRUD routing"),
                SkillItem("FastAPI", 0.87f, "Strong", "Async Python inference endpoints & OpenAPI docs"),
            ),
        ),
        SkillGroup(
            category = SkillCategoryType.DATABASES_TOOLS,
            title = "Databases & Developer Tools",
            subtitle = "Persistent cloud data stores, version control, and deployment",
            skills = listOf(
                SkillItem("PostgreSQL / Supabase", 0.85f, "Strong", "Auth, row-level rules, geospatial & relational data"),
                SkillItem("MySQL", 0.84f, "Proficient", "Normalized schemas, stored queries, ACID workflows"),
                SkillItem("Git / GitHub", 0.90f, "Daily", "Branching workflows, PR reviews, open-source hosting"),
                SkillItem("Vercel", 0.84f, "Proficient", "CI/CD frontend previews and production edge deploys"),
            ),
        ),
        SkillGroup(
            category = SkillCategoryType.AI_SPATIAL_IOT,
            title = "AI / ML, Spatial & IoT Systems",
            subtitle = "Applied predictive modeling, computer vision, and sensor telemetry",
            skills = listOf(
                SkillItem("Scikit-learn & ML Pipelines", 0.85f, "Strong", "Spatial regression, feature engineering, PM2.5 prediction"),
                SkillItem("OpenCV & Vision Detection", 0.84f, "Strong", "Fog dehazing, obstacle detection, real-time alert frames"),
                SkillItem("Spatial Interpolation & GIS", 0.82f, "Applied", "Urban micro-climate grids & GeoJSON heat layers"),
                SkillItem("IoT Telemetry & Edge Alerts", 0.80f, "Applied", "Environmental sensor ingestion & ranger/mine warning dispatch"),
            ),
        ),
    )

    val projects = listOf(
        ProjectItem(
            id = "fsafe",
            title = "Fsafe — Safety Campus",
            tagline = "Campus Safety & Incident Alert Platform",
            shortDescription = "Real-time campus safety and incident reporting system designed to keep university environments secure with instant alerts and emergency coordination.",
            fullOverview = "Fsafe (Safety Campus) provides students and campus response teams with direct channels for real-time safety alerts, emergency SOS dispatch, Safe Walk escorts, and geolocated hazard reporting across university grounds.",
            category = ProjectCategory.FULL_STACK,
            tags = listOf("React", "Vite", "Supabase", "Campus Safety", "Real-Time Alerts"),
            highlights = listOf(
                "Built live-alert incident reporting platform with rapid student-responder communication workflows.",
                "Designed responsive emergency SOS and location-aware escort assistance features.",
                "Deployed functional web interface with collaborative team members on Vercel.",
            ),
            architectureSteps = listOf(
                "Student / Responder Web App -> React + Vite",
                "Backend & Database Layer -> Supabase Real-Time Auth & Storage",
                "Continuous Deployment -> Vercel & GitHub",
            ),
            impactMetric = "Live Campus Safety System",
            repoUrl = "https://github.com/ANTOJERRIN/Fsafe.git",
            liveLabel = "https://fsafe.onrender.com/",
            imageRes = R.drawable.img_project_fsafe,
        ),
        ProjectItem(
            id = "chronoshield",
            title = "ChronoShield",
            tagline = "Urban Heat & PM2.5 Spatial Prediction Engine",
            shortDescription = "Predicts hyperlocal urban heat islands and PM2.5 particulate dispersion across city grids using spatial-temporal ML and interactive thermal overlays.",
            fullOverview = "ChronoShield combines meteorological telemetry, satellite land-surface indicators, and spatial regression models to forecast urban heat spikes and PM2.5 air-quality hotspots at neighborhood granularity. Built to help city planners and citizens identify high-risk micro-climates ahead of peak afternoon thermal load.",
            category = ProjectCategory.AI_ML,
            tags = listOf("Python", "FastAPI", "Scikit-learn", "Spatial GIS", "React", "PostgreSQL"),
            highlights = listOf(
                "Spatial-temporal feature pipeline interpolating sparse sensor stations into continuous 500m city heat & PM2.5 grids.",
                "Async FastAPI inference service delivering sub-120ms risk contour GeoJSON payloads to the web dashboard.",
                "Interactive alert thresholds highlighting vulnerable urban corridors for proactive heat-mitigation planning.",
            ),
            architectureSteps = listOf(
                "Telemetry & Weather Ingestion -> Spatial Kriging / Feature Grid",
                "Gradient Boosted ML Regressor -> PM2.5 & Heat Index Forecast",
                "FastAPI REST Layer + PostgreSQL Cache -> Interactive Heatmap UI",
            ),
            impactMetric = "500m Spatial Grid Forecasting",
            repoUrl = "https://github.com/Archana2007TA",
            liveLabel = "Spatial ML Engine",
            imageRes = R.drawable.img_project_chronoshield,
        ),
        ProjectItem(
            id = "vanarakshak",
            title = "Vanarakshak",
            tagline = "AI Forest Monitoring & Wildlife Sanctuary Management",
            shortDescription = "Intelligent conservation platform integrating camera-trap vision classification, acoustic/IoT perimeter telemetry, and ranger patrol dispatch.",
            fullOverview = "Vanarakshak empowers forest departments and sanctuary rangers with real-time situational awareness across protected zones. It pairs automated wildlife species & intrusion detection with zone health telemetry, incident logging, and patrol route coordination backed by Supabase.",
            category = ProjectCategory.AI_ML,
            tags = listOf("Python", "Computer Vision", "FastAPI", "React", "Supabase", "IoT Telemetry"),
            highlights = listOf(
                "Automated wildlife sighting & perimeter anomaly classification pipeline reducing manual camera-trap review effort.",
                "Live sanctuary zone status board tracking sensor heartbeats, water-hole levels, and geo-tagged incident alerts.",
                "Role-aware ranger incident log with persistent PostgreSQL/Supabase audit trails and response checklists.",
            ),
            architectureSteps = listOf(
                "Field Camera & IoT Nodes -> Anomaly & Species Vision Classifier",
                "FastAPI Alert Broker -> Supabase Realtime Incident Store",
                "Sanctuary Command UI -> Patrol Dispatch & Analytics",
            ),
            impactMetric = "Real-Time Sanctuary Telemetry",
            repoUrl = "https://github.com/Archana2007TA",
            liveLabel = "Conservation AI",
            imageRes = R.drawable.img_project_vanarakshak,
        ),
        ProjectItem(
            id = "minesafe_vision",
            title = "MineSafe Vision",
            tagline = "Open-Cast Mining Fog & Obstacle Alert System",
            shortDescription = "Real-time computer vision safety system cutting through heavy mine dust and fog to detect haul-road obstacles and trigger immediate operator warnings.",
            fullOverview = "Open-cast mining operations suffer severe visibility drops during early-morning fog and haul-truck dust plumes. MineSafe Vision applies real-time atmospheric contrast enhancement and obstacle detection to flag heavy machinery, personnel, and berm hazards before collision thresholds are crossed.",
            category = ProjectCategory.VISION_IOT,
            tags = listOf("Python", "OpenCV", "Object Detection", "Edge Alerts", "TypeScript"),
            highlights = listOf(
                "Multi-stage CLAHE & dark-channel dehazing pipeline restoring frame contrast in low-visibility fog conditions.",
                "Bounding-box proximity estimation classifying critical haul-road obstacles by distance zone.",
                "Low-latency audio-visual operator alert telemetry designed for ruggedized cab and control-room displays.",
            ),
            architectureSteps = listOf(
                "Cab Camera Stream -> Adaptive Fog & Dust Dehazing Filter",
                "Vision Obstacle Detector -> Distance Zone Risk Scorer",
                "Edge Alert Dispatcher -> Cab HUD & Control Room Log",
            ),
            impactMetric = "Low-Visibility Hazard Detection",
            repoUrl = "https://github.com/Archana2007TA",
            liveLabel = "Industrial Vision",
            imageRes = R.drawable.img_project_minesafe,
        ),
        ProjectItem(
            id = "devblog",
            title = "DevBlog",
            tagline = "Full-Stack Developer Blogging Platform with Auth & CRUD",
            shortDescription = "Production-style technical publishing app featuring JWT/session authentication, rich markdown authoring, tag filtering, and relational persistence.",
            fullOverview = "DevBlog is a full-stack web application engineered from the ground up with clean separation between its React/TypeScript frontend and Express/PostgreSQL backend. Authors can register, publish technical articles, edit drafts, manage tags, and engage through structured post feeds.",
            category = ProjectCategory.FULL_STACK,
            tags = listOf("React", "TypeScript", "Node.js", "Express", "PostgreSQL", "Vercel"),
            highlights = listOf(
                "Secure user authentication with hashed credentials, protected author routes, and role-validated mutations.",
                "Complete CRUD article lifecycle supporting markdown previews, category tags, and instant search filtering.",
                "Normalized PostgreSQL relational schema connecting users, posts, and topic tags with clean REST endpoints.",
            ),
            architectureSteps = listOf(
                "React + TypeScript SPA -> Protected Auth & Editor Views",
                "Node.js / Express REST API -> Validation & Auth Middleware",
                "PostgreSQL / Supabase DB -> Indexed Posts, Users & Tags",
            ),
            impactMetric = "End-to-End Auth & CRUD",
            repoUrl = "https://github.com/Archana2007TA",
            liveLabel = "Full-Stack Web App",
            imageRes = null,
        ),
    )

    val resumeExperiences = listOf(
        ResumeExperienceItem(
            title = "Applied AI/ML & Spatial Modeling Workshop",
            organization = "REVA University Technical Series",
            period = "2025 – Present",
            type = "Workshop",
            bullets = listOf(
                "Built spatial regression and air-quality forecasting prototypes using Python, Scikit-learn, and GIS grid interpolation.",
                "Presented ChronoShield architecture covering feature pipelines and FastAPI model serving.",
            ),
        ),
        ResumeExperienceItem(
            title = "Full-Stack Web Engineering Track",
            organization = "Independent & Academic Lab Projects",
            period = "2024 – Present",
            type = "Hands-On Build",
            bullets = listOf(
                "Engineered DevBlog with React, TypeScript, Node.js/Express, and PostgreSQL authentication & CRUD workflows.",
                "Deployed responsive frontend interfaces on Vercel with Git/GitHub CI workflows.",
            ),
        ),
        ResumeExperienceItem(
            title = "Computer Vision & IoT Safety Hackathon Prototype",
            organization = "Smart Industrial & Conservation Track",
            period = "2025",
            type = "Hackathon / Project",
            bullets = listOf(
                "Developed MineSafe Vision dehazing + obstacle alerting pipeline and Vanarakshak wildlife sanctuary telemetry dashboard.",
                "Collaborated on edge-to-cloud alert schemas bridging OpenCV inference with Supabase/FastAPI.",
            ),
        ),
    )

    fun buildPrintableResumeHtml(): String {
        val skillsRows = skillGroups.joinToString("") { group ->
            val list = group.skills.joinToString(", ") { it.name }
            "<li><strong>${group.title}:</strong> $list</li>"
        }
        val projectRows = projects.joinToString("") { p ->
            """
            <div class="item">
              <div class="row">
                <strong>${p.title} — ${p.tagline}</strong>
                <span class="meta">${p.tags.take(4).joinToString(" · ")}</span>
              </div>
              <p>${p.shortDescription}</p>
              <ul>${p.highlights.take(2).joinToString("") { "<li>$it</li>" }}</ul>
            </div>
            """.trimIndent()
        }
        val expRows = resumeExperiences.joinToString("") { exp ->
            """
            <div class="item">
              <div class="row">
                <strong>${exp.title}</strong>
                <span class="meta">${exp.organization} | ${exp.period}</span>
              </div>
              <ul>${exp.bullets.joinToString("") { "<li>$it</li>" }}</ul>
            </div>
            """.trimIndent()
        }
        return """
            <!DOCTYPE html>
            <html>
            <head>
              <meta charset="utf-8" />
              <style>
                body { font-family: sans-serif; color: #0f172a; margin: 28px; line-height: 1.45; font-size: 12px; }
                h1 { margin: 0 0 4px 0; font-size: 22px; color: #0b1225; }
                .role { font-size: 13px; color: #0369a1; font-weight: 600; margin-bottom: 6px; }
                .contact { font-size: 11px; color: #334155; margin-bottom: 16px; border-bottom: 2px solid #0284c7; padding-bottom: 10px; }
                h2 { font-size: 13px; text-transform: uppercase; letter-spacing: 0.8px; color: #0369a1; border-bottom: 1px solid #cbd5e1; padding-bottom: 3px; margin: 14px 0 8px 0; }
                .row { display: flex; justify-content: space-between; gap: 8px; }
                .meta { color: #475569; font-size: 11px; }
                .item { margin-bottom: 8px; }
                p { margin: 3px 0; }
                ul { margin: 4px 0 6px 18px; padding: 0; }
                li { margin-bottom: 2px; }
              </style>
            </head>
            <body>
              <h1>$DEVELOPER_NAME</h1>
              <div class="role">$DEVELOPER_ROLE</div>
              <div class="contact">
                Email: $EMAIL &nbsp;|&nbsp; GitHub: $GITHUB_URL &nbsp;|&nbsp; Location: Bengaluru, India
              </div>

              <h2>Education</h2>
              <div class="item">
                <div class="row">
                  <strong>${educationProfile.degree} — ${educationProfile.institution}</strong>
                  <span class="meta">${educationProfile.duration}</span>
                </div>
                <p><strong>Core Coursework:</strong> ${educationProfile.courses.joinToString(", ") { it.title }}</p>
              </div>

              <h2>Technical Skills</h2>
              <ul>$skillsRows</ul>

              <h2>Projects</h2>
              $projectRows

              <h2>Workshops &amp; Technical Experience</h2>
              $expRows
            </body>
            </html>
        """.trimIndent()
    }
}
