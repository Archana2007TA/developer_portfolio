package com.example.model

import androidx.annotation.DrawableRes

enum class PortfolioSection(val label: String, val itemIndex: Int) {
    HERO("Overview", 0),
    EDUCATION("Education", 1),
    SKILLS("Skills", 2),
    PROJECTS("Projects", 3),
    RESUME("Resume", 4),
    CONTACT("Contact", 5),
}

enum class ProjectCategory(val label: String) {
    ALL("All"),
    AI_ML("AI & Spatial ML"),
    VISION_IOT("Vision & IoT"),
    FULL_STACK("Full-Stack"),
}

enum class SkillCategoryType(val label: String) {
    ALL("All"),
    LANGUAGES("Languages"),
    WEB_FRAMEWORKS("Frontend & Backend"),
    DATABASES_TOOLS("Databases & Tools"),
    AI_SPATIAL_IOT("AI/ML & Spatial/IoT"),
}

enum class ResumeTab(val label: String) {
    EDUCATION("Education"),
    SKILLS("Skills"),
    PROJECTS("Projects"),
    EXPERIENCE("Workshops & Internships"),
}

data class HeroStat(
    val value: String,
    val label: String,
)

data class EducationCourse(
    val code: String,
    val title: String,
    val focusDetail: String,
)

data class EducationProfile(
    val degree: String,
    val institution: String,
    val location: String,
    val duration: String,
    val currentSemester: String,
    val focusSummary: String,
    val courses: List<EducationCourse>,
    val highlights: List<String>,
)

data class SkillItem(
    val name: String,
    val level: Float,
    val levelLabel: String,
    val context: String,
)

data class SkillGroup(
    val category: SkillCategoryType,
    val title: String,
    val subtitle: String,
    val skills: List<SkillItem>,
)

data class ProjectItem(
    val id: String,
    val title: String,
    val tagline: String,
    val shortDescription: String,
    val fullOverview: String,
    val category: ProjectCategory,
    val tags: List<String>,
    val highlights: List<String>,
    val architectureSteps: List<String>,
    val impactMetric: String,
    val repoUrl: String,
    val liveLabel: String,
    @DrawableRes val imageRes: Int? = null,
)

data class ResumeExperienceItem(
    val title: String,
    val organization: String,
    val period: String,
    val type: String,
    val bullets: List<String>,
)

data class SubmittedMessage(
    val name: String,
    val email: String,
    val subject: String,
    val message: String,
    val timestampLabel: String,
)

data class ContactFormState(
    val name: String = "",
    val email: String = "",
    val subject: String = "",
    val message: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val messageError: String? = null,
    val submittedMessage: SubmittedMessage? = null,
)

data class PortfolioUiState(
    val activeSection: PortfolioSection = PortfolioSection.HERO,
    val selectedSkillCategory: SkillCategoryType = SkillCategoryType.ALL,
    val selectedProjectCategory: ProjectCategory = ProjectCategory.ALL,
    val selectedProject: ProjectItem? = null,
    val selectedResumeTab: ResumeTab = ResumeTab.EDUCATION,
    val isResumeModalOpen: Boolean = false,
    val contactForm: ContactFormState = ContactFormState(),
    val education: EducationProfile,
    val skillGroups: List<SkillGroup>,
    val projects: List<ProjectItem>,
    val resumeExperiences: List<ResumeExperienceItem>,
)
