package com.example

import com.example.model.ProjectCategory
import com.example.model.ResumeTab
import com.example.model.SkillCategoryType
import com.example.viewmodel.PortfolioViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PortfolioViewModelTest {

    @Test
    fun `initial state contains expected projects and skill groups`() {
        val vm = PortfolioViewModel()
        val state = vm.uiState.value

        assertEquals(4, state.projects.size)
        assertEquals(4, state.skillGroups.size)
        assertEquals("REVA University", state.education.institution)
        assertEquals(SkillCategoryType.ALL, state.selectedSkillCategory)
        assertEquals(ProjectCategory.ALL, state.selectedProjectCategory)
    }

    @Test
    fun `contact form rejects invalid inputs and accepts valid submission`() {
        val vm = PortfolioViewModel()

        // Invalid empty submission
        assertFalse(vm.submitContactForm())
        assertNotNull(vm.uiState.value.contactForm.nameError)
        assertNotNull(vm.uiState.value.contactForm.emailError)
        assertNotNull(vm.uiState.value.contactForm.messageError)

        // Fill valid fields
        vm.updateContactName("Rohan Sharma")
        vm.updateContactEmail("rohan@example.com")
        vm.updateContactSubject("Internship Opportunity")
        vm.updateContactMessage("Interested in discussing your ChronoShield spatial ML project.")

        assertTrue(vm.submitContactForm())
        val after = vm.uiState.value.contactForm
        assertNull(after.nameError)
        assertNull(after.emailError)
        assertNull(after.messageError)
        assertNotNull(after.submittedMessage)
        assertEquals("Rohan Sharma", after.submittedMessage?.name)
    }

    @Test
    fun `project modal and resume tabs update uiState`() {
        val vm = PortfolioViewModel()
        val chrono = vm.uiState.value.projects.first()

        vm.openProjectDetail(chrono)
        assertEquals("ChronoShield", vm.uiState.value.selectedProject?.title)

        vm.closeProjectDetail()
        assertNull(vm.uiState.value.selectedProject)

        vm.selectResumeTab(ResumeTab.PROJECTS)
        assertEquals(ResumeTab.PROJECTS, vm.uiState.value.selectedResumeTab)
    }
}
