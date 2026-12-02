package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.PortfolioRepository
import com.example.model.PortfolioSection
import com.example.ui.components.ContactSection
import com.example.ui.components.EducationSection
import com.example.ui.components.HeroSection
import com.example.ui.components.PortfolioNavigationRail
import com.example.ui.components.PortfolioTopBar
import com.example.ui.components.ProjectDetailModal
import com.example.ui.components.ProjectsSection
import com.example.ui.components.ResumeFullPreviewDialog
import com.example.ui.components.ResumeSection
import com.example.ui.components.SkillsSection
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorderSubtle
import com.example.ui.theme.TextMuted
import com.example.util.PortfolioActions
import com.example.viewmodel.PortfolioViewModel
import kotlinx.coroutines.launch

@Composable
fun PortfolioScreen(
    viewModel: PortfolioViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val visibleSection by remember {
        derivedStateOf {
            val index = listState.firstVisibleItemIndex
            PortfolioSection.entries.firstOrNull { it.itemIndex == index }
                ?: PortfolioSection.HERO
        }
    }

    LaunchedEffect(visibleSection) {
        viewModel.setActiveSection(visibleSection)
    }

    fun scrollToSection(section: PortfolioSection) {
        viewModel.setActiveSection(section)
        coroutineScope.launch {
            listState.animateScrollToItem(section.itemIndex)
        }
    }

    if (uiState.selectedProject != null) {
        BackHandler { viewModel.closeProjectDetail() }
    } else if (uiState.isResumeModalOpen) {
        BackHandler { viewModel.setResumeModalOpen(false) }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
    ) {
        val isWideLayout = maxWidth >= 840.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (isWideLayout) {
                PortfolioNavigationRail(
                    activeSection = uiState.activeSection,
                    onSelectSection = ::scrollToSection,
                )
            }

            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = ObsidianBg,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                topBar = {
                    PortfolioTopBar(
                        activeSection = uiState.activeSection,
                        onSelectSection = ::scrollToSection,
                        onOpenResumeModal = { viewModel.setResumeModalOpen(true) },
                        showNavPills = !isWideLayout,
                    )
                },
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.TopCenter,
                ) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .widthIn(max = 980.dp)
                            .fillMaxSize()
                            .testTag("portfolio_scroll_list"),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                            bottom = 32.dp,
                        ),
                        verticalArrangement = Arrangement.spacedBy(32.dp),
                    ) {
                        item(key = "hero") {
                            HeroSection(
                                onViewProjectsClick = { scrollToSection(PortfolioSection.PROJECTS) },
                                onResumeClick = { viewModel.setResumeModalOpen(true) },
                            )
                        }

                        item(key = "education") {
                            EducationSection(education = uiState.education)
                        }

                        item(key = "skills") {
                            SkillsSection(
                                skillGroups = uiState.skillGroups,
                                selectedCategory = uiState.selectedSkillCategory,
                                onSelectCategory = viewModel::selectSkillCategory,
                            )
                        }

                        item(key = "projects") {
                            ProjectsSection(
                                projects = uiState.projects,
                                selectedCategory = uiState.selectedProjectCategory,
                                onSelectCategory = viewModel::selectProjectCategory,
                                onProjectClick = viewModel::openProjectDetail,
                                onOpenRepo = { url -> PortfolioActions.openUrl(context, url) },
                            )
                        }

                        item(key = "resume") {
                            ResumeSection(
                                selectedTab = uiState.selectedResumeTab,
                                onSelectTab = viewModel::selectResumeTab,
                                education = uiState.education,
                                skillGroups = uiState.skillGroups,
                                projects = uiState.projects,
                                experiences = uiState.resumeExperiences,
                                onPrintResume = { PortfolioActions.printOrExportResume(context) },
                                onOpenFullResume = { viewModel.setResumeModalOpen(true) },
                            )
                        }

                        item(key = "contact") {
                            ContactSection(
                                formState = uiState.contactForm,
                                onNameChange = viewModel::updateContactName,
                                onEmailChange = viewModel::updateContactEmail,
                                onSubjectChange = viewModel::updateContactSubject,
                                onMessageChange = viewModel::updateContactMessage,
                                onSubmit = {
                                    val ok = viewModel.submitContactForm()
                                    if (ok) {
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar("Message validated & ready to send!")
                                        }
                                    }
                                },
                                onResetConfirmation = viewModel::resetContactConfirmation,
                                onCopyEmail = {
                                    PortfolioActions.copyToClipboard(
                                        context,
                                        "Email",
                                        PortfolioRepository.EMAIL,
                                    )
                                },
                                onOpenEmail = { subject, body ->
                                    PortfolioActions.composeEmail(
                                        context = context,
                                        recipient = PortfolioRepository.EMAIL,
                                        subject = subject,
                                        body = body,
                                    )
                                },
                                onOpenGitHub = {
                                    PortfolioActions.openUrl(context, PortfolioRepository.GITHUB_URL)
                                },
                                onOpenLinkedIn = {
                                    PortfolioActions.openUrl(context, PortfolioRepository.LINKEDIN_URL)
                                },
                            )
                        }

                        item(key = "footer") {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .windowInsetsPadding(WindowInsets.navigationBars)
                                    .padding(top = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                HorizontalDivider(color = ObsidianBorderSubtle)
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Archana T A  •  Computer Science & Full-Stack / AI-ML Engineering",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextMuted,
                                    textAlign = TextAlign.Center,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "REVA University, Bengaluru  •  Built with Kotlin & Jetpack Compose",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextMuted.copy(alpha = 0.75f),
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    uiState.selectedProject?.let { project ->
        ProjectDetailModal(
            project = project,
            onDismiss = viewModel::closeProjectDetail,
            onOpenGitHub = { url -> PortfolioActions.openUrl(context, url) },
        )
    }

    if (uiState.isResumeModalOpen) {
        ResumeFullPreviewDialog(
            education = uiState.education,
            skillGroups = uiState.skillGroups,
            projects = uiState.projects,
            experiences = uiState.resumeExperiences,
            onPrintResume = { PortfolioActions.printOrExportResume(context) },
            onDismiss = { viewModel.setResumeModalOpen(false) },
        )
    }
}
