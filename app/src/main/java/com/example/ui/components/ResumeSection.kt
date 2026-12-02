package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Print
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.PortfolioRepository
import com.example.model.EducationProfile
import com.example.model.ProjectItem
import com.example.model.ResumeExperienceItem
import com.example.model.ResumeTab
import com.example.model.SkillGroup
import com.example.ui.theme.BioEmerald
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianBorderSubtle
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.SignalAmber
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResumeSection(
    selectedTab: ResumeTab,
    onSelectTab: (ResumeTab) -> Unit,
    education: EducationProfile,
    skillGroups: List<SkillGroup>,
    projects: List<ProjectItem>,
    experiences: List<ResumeExperienceItem>,
    onPrintResume: () -> Unit,
    onOpenFullResume: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            indexTag = "04 // RESUME",
            title = "Curriculum Vitae",
            subtitle = "Structured resume preview covering academic track, engineering skills, projects, and workshops.",
            icon = Icons.Outlined.Description,
            accentColor = SignalAmber,
        )

        Spacer(modifier = Modifier.height(14.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(
                onClick = onPrintResume,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("resume_print_pdf_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricCyan,
                    contentColor = ObsidianBg,
                ),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Print,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Print / Save as PDF",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                )
            }

            OutlinedButton(
                onClick = onOpenFullResume,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("resume_full_preview_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SignalAmber.copy(alpha = 0.5f)),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Visibility,
                    contentDescription = null,
                    tint = SignalAmber,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Full Resume View",
                    style = MaterialTheme.typography.labelLarge,
                    color = SignalAmber,
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        PortfolioSurfaceCard {
            Column(modifier = Modifier.padding(18.dp)) {
                // Header strip of Resume Preview
                Column {
                    Text(
                        text = PortfolioRepository.DEVELOPER_NAME,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = PortfolioRepository.DEVELOPER_ROLE,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ElectricCyan,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${PortfolioRepository.EMAIL}  •  github.com/Archana2007TA  •  Bengaluru",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted,
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ResumeTab.entries.forEach { tab ->
                        val selected = tab == selectedTab
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectTab(tab) },
                            modifier = Modifier
                                .heightIn(min = 44.dp)
                                .testTag("resume_tab_${tab.name.lowercase()}"),
                            label = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = ObsidianSurfaceVariant,
                                labelColor = TextSecondary,
                                selectedContainerColor = SignalAmber.copy(alpha = 0.16f),
                                selectedLabelColor = SignalAmber,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = ObsidianBorder,
                                selectedBorderColor = SignalAmber,
                            ),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = ObsidianBorderSubtle)
                Spacer(modifier = Modifier.height(14.dp))

                when (selectedTab) {
                    ResumeTab.EDUCATION -> ResumeEducationPreview(education)
                    ResumeTab.SKILLS -> ResumeSkillsPreview(skillGroups)
                    ResumeTab.PROJECTS -> ResumeProjectsPreview(projects)
                    ResumeTab.EXPERIENCE -> ResumeExperiencePreview(experiences)
                }
            }
        }
    }
}

@Composable
private fun ResumeEducationPreview(education: EducationProfile) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = education.degree,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = education.duration,
                style = MaterialTheme.typography.labelSmall,
                color = ElectricCyan,
            )
        }
        Text(
            text = "${education.institution}, ${education.location}",
            style = MaterialTheme.typography.bodyMedium,
            color = BioEmerald,
        )
        Text(
            text = "Relevant Coursework: ${education.courses.joinToString(", ") { it.title }}",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
        )
        education.highlights.forEach { item ->
            AccentBulletRow(text = item, accentColor = ElectricCyan)
        }
    }
}

@Composable
private fun ResumeSkillsPreview(skillGroups: List<SkillGroup>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        skillGroups.forEach { group ->
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ObsidianSurfaceVariant,
                border = BorderStroke(1.dp, ObsidianBorderSubtle),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = group.title,
                        style = MaterialTheme.typography.labelMedium,
                        color = ElectricCyan,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = group.skills.joinToString("  •  ") { it.name },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }
    }
}

@Composable
private fun ResumeProjectsPreview(projects: List<ProjectItem>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        projects.forEach { project ->
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ObsidianSurfaceVariant,
                border = BorderStroke(1.dp, ObsidianBorderSubtle),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = project.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = project.impactMetric,
                            style = MaterialTheme.typography.labelSmall,
                            color = BioEmerald,
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = project.shortDescription,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = project.tags.joinToString(" · "),
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricCyan,
                    )
                }
            }
        }
    }
}

@Composable
private fun ResumeExperiencePreview(experiences: List<ResumeExperienceItem>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        experiences.forEach { exp ->
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ObsidianSurfaceVariant,
                border = BorderStroke(1.dp, ObsidianBorderSubtle),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = exp.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = exp.period,
                            style = MaterialTheme.typography.labelSmall,
                            color = SignalAmber,
                        )
                    }
                    Text(
                        text = "${exp.organization} · ${exp.type}",
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricCyan,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    exp.bullets.forEach { bullet ->
                        AccentBulletRow(text = bullet, accentColor = SignalAmber)
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun ResumeFullPreviewDialog(
    education: EducationProfile,
    skillGroups: List<SkillGroup>,
    projects: List<ProjectItem>,
    experiences: List<ResumeExperienceItem>,
    onPrintResume: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxWidth()
                    .testTag("full_resume_modal"),
                shape = MaterialTheme.shapes.large,
                color = ObsidianSurface,
                border = BorderStroke(1.dp, ObsidianBorder),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "RESUME // ARCHANA T A",
                            style = MaterialTheme.typography.labelMedium,
                            color = SignalAmber,
                        )
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("close_resume_modal_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = stringResource(R.string.cd_close_modal),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }

                    Text(
                        text = PortfolioRepository.DEVELOPER_NAME,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = PortfolioRepository.DEVELOPER_ROLE,
                        style = MaterialTheme.typography.titleMedium,
                        color = ElectricCyan,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${PortfolioRepository.EMAIL}  |  ${PortfolioRepository.GITHUB_URL}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted,
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = ObsidianBorder)
                    Spacer(modifier = Modifier.height(14.dp))

                    Text("EDUCATION", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Spacer(modifier = Modifier.height(8.dp))
                    ResumeEducationPreview(education)

                    Spacer(modifier = Modifier.height(16.dp))
                    Text("TECHNICAL SKILLS", style = MaterialTheme.typography.labelMedium, color = BioEmerald)
                    Spacer(modifier = Modifier.height(8.dp))
                    ResumeSkillsPreview(skillGroups)

                    Spacer(modifier = Modifier.height(16.dp))
                    Text("PROJECTS", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Spacer(modifier = Modifier.height(8.dp))
                    ResumeProjectsPreview(projects)

                    Spacer(modifier = Modifier.height(16.dp))
                    Text("WORKSHOPS & EXPERIENCE", style = MaterialTheme.typography.labelMedium, color = SignalAmber)
                    Spacer(modifier = Modifier.height(8.dp))
                    ResumeExperiencePreview(experiences)

                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Button(
                            onClick = onPrintResume,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ElectricCyan,
                                contentColor = ObsidianBg,
                            ),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Print,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Print / Save PDF",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                        OutlinedButton(
                            onClick = onDismiss,
                            modifier = Modifier.heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, ObsidianBorder),
                        ) {
                            Text("Close", color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
        }
    }
}
