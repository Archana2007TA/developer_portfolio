package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.FolderSpecial
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.PortfolioSection
import com.example.ui.theme.BioEmerald
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorderSubtle
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.TextMuted

private fun sectionIcon(section: PortfolioSection): ImageVector = when (section) {
    PortfolioSection.HERO -> Icons.Outlined.Home
    PortfolioSection.EDUCATION -> Icons.Outlined.School
    PortfolioSection.SKILLS -> Icons.Outlined.Code
    PortfolioSection.PROJECTS -> Icons.Outlined.FolderSpecial
    PortfolioSection.RESUME -> Icons.Outlined.Description
    PortfolioSection.CONTACT -> Icons.Outlined.Email
}

@Composable
fun PortfolioTopBar(
    activeSection: PortfolioSection,
    onSelectSection: (PortfolioSection) -> Unit,
    onOpenResumeModal: () -> Unit,
    showNavPills: Boolean,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = ObsidianBg.copy(alpha = 0.94f),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onSelectSection(PortfolioSection.HERO) }
                        .padding(vertical = 4.dp, horizontal = 2.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                brush = Brush.linearGradient(listOf(ElectricCyan, BioEmerald)),
                                shape = RoundedCornerShape(10.dp),
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "AT",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = ObsidianBg,
                        )
                    }
                    Column {
                        Text(
                            text = "archana.dev",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "CSE · Full-Stack & AI/ML",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted,
                        )
                    }
                }

                Surface(
                    onClick = onOpenResumeModal,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("top_bar_resume_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = ObsidianSurfaceVariant,
                    border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.4f)),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Description,
                            contentDescription = "Open Resume",
                            tint = ElectricCyan,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "Resume",
                            style = MaterialTheme.typography.labelLarge,
                            color = ElectricCyan,
                        )
                    }
                }
            }

            if (showNavPills) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    PortfolioSection.entries.forEach { section ->
                        val isSelected = section == activeSection
                        Surface(
                            onClick = { onSelectSection(section) },
                            modifier = Modifier
                                .heightIn(min = 40.dp)
                                .testTag("nav_pill_${section.name.lowercase()}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) ElectricCyan.copy(alpha = 0.16f) else ObsidianSurface,
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (isSelected) ElectricCyan else ObsidianBorderSubtle,
                            ),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = sectionIcon(section),
                                    contentDescription = null,
                                    tint = if (isSelected) ElectricCyan else TextMuted,
                                    modifier = Modifier.size(15.dp),
                                )
                                Text(
                                    text = section.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isSelected) ElectricCyan else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = ObsidianBorderSubtle, thickness = 1.dp)
        }
    }
}

@Composable
fun PortfolioNavigationRail(
    activeSection: PortfolioSection,
    onSelectSection: (PortfolioSection) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationRail(
        modifier = modifier
            .fillMaxHeight()
            .width(88.dp),
        containerColor = ObsidianSurface,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        PortfolioSection.entries.forEach { section ->
            val selected = section == activeSection
            NavigationRailItem(
                selected = selected,
                onClick = { onSelectSection(section) },
                modifier = Modifier.testTag("nav_rail_${section.name.lowercase()}"),
                icon = {
                    Icon(
                        imageVector = sectionIcon(section),
                        contentDescription = section.label,
                    )
                },
                label = {
                    Text(
                        text = section.label,
                        style = MaterialTheme.typography.labelSmall,
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = ElectricCyan,
                    selectedTextColor = ElectricCyan,
                    indicatorColor = ElectricCyan.copy(alpha = 0.16f),
                    unselectedIconColor = TextMuted,
                    unselectedTextColor = TextMuted,
                ),
            )
        }
    }
}
