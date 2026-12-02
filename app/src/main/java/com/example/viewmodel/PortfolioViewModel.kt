package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.PortfolioRepository
import com.example.model.PortfolioSection
import com.example.model.PortfolioUiState
import com.example.model.ProjectCategory
import com.example.model.ProjectItem
import com.example.model.ResumeTab
import com.example.model.SkillCategoryType
import com.example.model.SubmittedMessage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PortfolioViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        PortfolioUiState(
            education = PortfolioRepository.educationProfile,
            skillGroups = PortfolioRepository.skillGroups,
            projects = PortfolioRepository.projects,
            resumeExperiences = PortfolioRepository.resumeExperiences,
        )
    )
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    fun setActiveSection(section: PortfolioSection) {
        _uiState.update { it.copy(activeSection = section) }
    }

    fun selectSkillCategory(category: SkillCategoryType) {
        _uiState.update { it.copy(selectedSkillCategory = category) }
    }

    fun selectProjectCategory(category: ProjectCategory) {
        _uiState.update { it.copy(selectedProjectCategory = category) }
    }

    fun openProjectDetail(project: ProjectItem) {
        _uiState.update { it.copy(selectedProject = project) }
    }

    fun closeProjectDetail() {
        _uiState.update { it.copy(selectedProject = null) }
    }

    fun selectResumeTab(tab: ResumeTab) {
        _uiState.update { it.copy(selectedResumeTab = tab) }
    }

    fun setResumeModalOpen(open: Boolean) {
        _uiState.update { it.copy(isResumeModalOpen = open) }
    }

    fun updateContactName(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    name = value,
                    nameError = null,
                )
            )
        }
    }

    fun updateContactEmail(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    email = value,
                    emailError = null,
                )
            )
        }
    }

    fun updateContactSubject(value: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(subject = value))
        }
    }

    fun updateContactMessage(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    message = value,
                    messageError = null,
                )
            )
        }
    }

    fun submitContactForm(): Boolean {
        val current = _uiState.value.contactForm
        val trimmedName = current.name.trim()
        val trimmedEmail = current.email.trim()
        val trimmedSubject = current.subject.trim().ifEmpty { "Portfolio Inquiry" }
        val trimmedMessage = current.message.trim()

        val nameError = if (trimmedName.length < 2) "Please enter your name (at least 2 characters)." else null
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        val emailError = when {
            trimmedEmail.isEmpty() -> "Email address is required."
            !emailRegex.matches(trimmedEmail) -> "Please enter a valid email address."
            else -> null
        }
        val messageError = if (trimmedMessage.length < 10) "Please write a message of at least 10 characters." else null

        if (nameError != null || emailError != null || messageError != null) {
            _uiState.update {
                it.copy(
                    contactForm = current.copy(
                        nameError = nameError,
                        emailError = emailError,
                        messageError = messageError,
                    )
                )
            }
            return false
        }

        val timestamp = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault()).format(Date())
        _uiState.update {
            it.copy(
                contactForm = current.copy(
                    name = "",
                    email = "",
                    subject = "",
                    message = "",
                    nameError = null,
                    emailError = null,
                    messageError = null,
                    submittedMessage = SubmittedMessage(
                        name = trimmedName,
                        email = trimmedEmail,
                        subject = trimmedSubject,
                        message = trimmedMessage,
                        timestampLabel = timestamp,
                    ),
                )
            )
        }
        return true
    }

    fun resetContactConfirmation() {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(submittedMessage = null))
        }
    }
}
