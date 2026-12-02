package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.Launch
import androidx.compose.material.icons.outlined.Architecture
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FolderSpecial
import androidx.compose.material.icons.outlined.Terminal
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.model.ProjectCategory
import com.example.model.ProjectItem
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

@Composable
fun ProjectsSection(
    projects: List<ProjectItem>,
    selectedCategory: ProjectCategory,
    onSelectCategory: (ProjectCategory) -> Unit,
    onProjectClick: (ProjectItem) -> Unit,
    onOpenRepo: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val filteredProjects = if (selectedCategory == ProjectCategory.ALL) {
        projects
    } else {
        projects.filter { it.category == selectedCategory }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            indexTag = "03 // FEATURED PROJECTS",
            title = "Selected Engineering Builds",
            subtitle = "Tap any project card to inspect its architecture, engineering highlights, and stack.",
            icon = Icons.Outlined.FolderSpecial,
            accentColor = ElectricCyan,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ProjectCategory.entries.forEach { category ->
                val selected = category == selectedCategory
                FilterChip(
                    selected = selected,
                    onClick = { onSelectCategory(category) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("project_filter_${category.name.lowercase()}"),
                    label = {
                        Text(
                            text = category.label,
                            style = MaterialTheme.typography.labelMedium,
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = ObsidianSurface,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        selectedContainerColor = ElectricCyan.copy(alpha = 0.16f),
                        selectedLabelColor = ElectricCyan,
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = ObsidianBorder,
                        selectedBorderColor = ElectricCyan,
                    ),
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val useTwoColumns = maxWidth >= 680.dp && filteredProjects.size > 1
            if (useTwoColumns) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    filteredProjects.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            pair.forEach { project ->
                                ProjectCard(
                                    project = project,
                                    onClick = { onProjectClick(project) },
                                    onOpenRepo = { onOpenRepo(project.repoUrl) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    filteredProjects.forEach { project ->
                        ProjectCard(
                            project = project,
                            onClick = { onProjectClick(project) },
                            onOpenRepo = { onOpenRepo(project.repoUrl) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProjectCard(
    project: ProjectItem,
    onClick: () -> Unit,
    onOpenRepo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val accent = when (project.category) {
        ProjectCategory.AI_ML -> ElectricCyan
        ProjectCategory.VISION_IOT -> SignalAmber
        ProjectCategory.FULL_STACK -> BioEmerald
        ProjectCategory.ALL -> ElectricCyan
    }

    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("project_card_${project.id}"),
        shape = MaterialTheme.shapes.medium,
        color = ObsidianSurface,
        border = BorderStroke(1.dp, ObsidianBorder),
        tonalElevation = 3.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(176.dp)
                    .background(ObsidianSurfaceVariant),
            ) {
                if (project.imageRes != null) {
                    Image(
                        painter = painterResource(id = project.imageRes),
                        contentDescription = "${project.title} visual preview",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        ObsidianSurface.copy(alpha = 0.85f),
                                    ),
                                ),
                            ),
                    )
                } else {
                    DevBlogCanvasPreview(modifier = Modifier.fillMaxSize())
                }

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = ObsidianBg.copy(alpha = 0.86f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
                ) {
                    Text(
                        text = project.liveLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    )
                }

                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = ObsidianBg.copy(alpha = 0.82f),
                    border = BorderStroke(1.dp, ObsidianBorder),
                ) {
                    Text(
                        text = project.impactMetric,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }

            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = project.tagline,
                    style = MaterialTheme.typography.labelMedium,
                    color = accent,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = project.shortDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                )
                Spacer(modifier = Modifier.height(14.dp))
                TechBadgeRow(tags = project.tags, accentColor = accent)
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    OutlinedButton(
                        onClick = onClick,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("project_details_btn_${project.id}"),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.5f)),
                    ) {
                        Text(
                            text = "Architecture & Details",
                            style = MaterialTheme.typography.labelLarge,
                            color = accent,
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(16.dp),
                        )
                    }

                    IconButton(
                        onClick = onOpenRepo,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("project_repo_btn_${project.id}"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.Launch,
                            contentDescription = "Open ${project.title} repository on GitHub",
                            tint = TextMuted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DevBlogCanvasPreview(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF0A1422), Color(0xFF0E2228)),
                ),
            )
            .padding(16.dp),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawRoundRect(
                color = Color(0xFF111C2D),
                topLeft = Offset(0f, 0f),
                size = Size(w, h),
                cornerRadius = CornerRadius(18f, 18f),
            )
            // Editor top bar dots
            drawCircle(color = Color(0xFFF87171), radius = 7f, center = Offset(24f, 22f))
            drawCircle(color = Color(0xFFFBBF24), radius = 7f, center = Offset(46f, 22f))
            drawCircle(color = Color(0xFF34D399), radius = 7f, center = Offset(68f, 22f))

            // Code / markdown block bars
            drawRoundRect(
                color = Color(0xFF34D399).copy(alpha = 0.55f),
                topLeft = Offset(24f, 48f),
                size = Size(w * 0.42f, 12f),
                cornerRadius = CornerRadius(6f, 6f),
            )
            drawRoundRect(
                color = Color(0xFF38BDF8).copy(alpha = 0.35f),
                topLeft = Offset(24f, 72f),
                size = Size(w * 0.72f, 10f),
                cornerRadius = CornerRadius(5f, 5f),
            )
            drawRoundRect(
                color = Color(0xFF94A3B8).copy(alpha = 0.25f),
                topLeft = Offset(24f, 92f),
                size = Size(w * 0.58f, 10f),
                cornerRadius = CornerRadius(5f, 5f),
            )
            drawRoundRect(
                color = Color(0xFF34D399).copy(alpha = 0.25f),
                topLeft = Offset(24f, 114f),
                size = Size(w * 0.64f, 10f),
                cornerRadius = CornerRadius(5f, 5f),
            )
        }
    }
}

@Composable
fun ProjectDetailModal(
    project: ProjectItem,
    onDismiss: () -> Unit,
    onOpenGitHub: (String) -> Unit,
) {
    val accent = when (project.category) {
        ProjectCategory.AI_ML -> ElectricCyan
        ProjectCategory.VISION_IOT -> SignalAmber
        ProjectCategory.FULL_STACK -> BioEmerald
        ProjectCategory.ALL -> ElectricCyan
    }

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
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .testTag("project_detail_modal"),
                shape = MaterialTheme.shapes.large,
                color = ObsidianSurface,
                border = BorderStroke(1.dp, ObsidianBorder),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                    ) {
                        if (project.imageRes != null) {
                            Image(
                                painter = painterResource(id = project.imageRes),
                                contentDescription = "${project.title} preview",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize(),
                            )
                        } else {
                            DevBlogCanvasPreview(modifier = Modifier.fillMaxSize())
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            ObsidianBg.copy(alpha = 0.25f),
                                            ObsidianSurface,
                                        ),
                                    ),
                                ),
                        )
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                                .size(48.dp)
                                .background(ObsidianBg.copy(alpha = 0.75f), RoundedCornerShape(12.dp))
                                .testTag("close_project_modal_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = stringResource(R.string.cd_close_modal),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(horizontal = 20.dp, vertical = 12.dp),
                        ) {
                            Text(
                                text = project.liveLabel.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                            )
                            Text(
                                text = project.title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }

                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = project.tagline,
                            style = MaterialTheme.typography.titleMedium,
                            color = accent,
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = project.fullOverview,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                        )

                        Spacer(modifier = Modifier.height(18.dp))
                        HorizontalDivider(color = ObsidianBorderSubtle)
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Architecture,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "SYSTEM ARCHITECTURE PIPELINE",
                                style = MaterialTheme.typography.labelMedium,
                                color = accent,
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            project.architectureSteps.forEachIndexed { idx, step ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = ObsidianSurfaceVariant,
                                    border = BorderStroke(1.dp, ObsidianBorderSubtle),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = "0${idx + 1}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = accent,
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = step,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Terminal,
                                contentDescription = null,
                                tint = BioEmerald,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "ENGINEERING HIGHLIGHTS",
                                style = MaterialTheme.typography.labelMedium,
                                color = BioEmerald,
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            project.highlights.forEach { bullet ->
                                AccentBulletRow(text = bullet, accentColor = BioEmerald)
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = "TECHNOLOGY STACK",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextMuted,
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        TechBadgeRow(tags = project.tags, accentColor = accent)

                        Spacer(modifier = Modifier.height(22.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Button(
                                onClick = { onOpenGitHub(project.repoUrl) },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("modal_github_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ElectricCyan,
                                    contentColor = ObsidianBg,
                                ),
                            ) {
                                Text(
                                    text = "View GitHub",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Outlined.Launch,
                                    contentDescription = null,
                                    modifier = Modifier.size(17.dp),
                                )
                            }

                            OutlinedButton(
                                onClick = onDismiss,
                                modifier = Modifier.heightIn(min = 48.dp),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, ObsidianBorder),
                            ) {
                                Text(
                                    text = "Close",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
