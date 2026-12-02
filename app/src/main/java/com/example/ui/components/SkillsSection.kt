package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material.icons.outlined.Web
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.SkillCategoryType
import com.example.model.SkillGroup
import com.example.model.SkillItem
import com.example.ui.theme.BioEmerald
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianBorderSubtle
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.SignalAmber
import com.example.ui.theme.TextMuted

private fun skillCategoryIcon(type: SkillCategoryType): ImageVector = when (type) {
    SkillCategoryType.ALL -> Icons.Outlined.Code
    SkillCategoryType.LANGUAGES -> Icons.Outlined.Terminal
    SkillCategoryType.WEB_FRAMEWORKS -> Icons.Outlined.Web
    SkillCategoryType.DATABASES_TOOLS -> Icons.Outlined.Storage
    SkillCategoryType.AI_SPATIAL_IOT -> Icons.Outlined.Memory
}

private fun skillCategoryAccent(type: SkillCategoryType): Color = when (type) {
    SkillCategoryType.LANGUAGES -> ElectricCyan
    SkillCategoryType.WEB_FRAMEWORKS -> BioEmerald
    SkillCategoryType.DATABASES_TOOLS -> SignalAmber
    SkillCategoryType.AI_SPATIAL_IOT -> ElectricCyan
    SkillCategoryType.ALL -> ElectricCyan
}

@Composable
fun SkillsSection(
    skillGroups: List<SkillGroup>,
    selectedCategory: SkillCategoryType,
    onSelectCategory: (SkillCategoryType) -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleGroups = if (selectedCategory == SkillCategoryType.ALL) {
        skillGroups
    } else {
        skillGroups.filter { it.category == selectedCategory }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            indexTag = "02 // TECHNICAL SKILLS",
            title = "Engineering Stack",
            subtitle = "From low-level C & Python ML pipelines to full-stack TypeScript web apps and spatial telemetry.",
            icon = Icons.Outlined.Code,
            accentColor = BioEmerald,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            SkillCategoryType.entries.forEach { category ->
                val selected = category == selectedCategory
                FilterChip(
                    selected = selected,
                    onClick = { onSelectCategory(category) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("skill_filter_${category.name.lowercase()}"),
                    label = {
                        Text(
                            text = category.label,
                            style = MaterialTheme.typography.labelMedium,
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = ObsidianSurface,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        selectedContainerColor = BioEmerald.copy(alpha = 0.16f),
                        selectedLabelColor = BioEmerald,
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = ObsidianBorder,
                        selectedBorderColor = BioEmerald,
                    ),
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val useTwoColumns = maxWidth >= 680.dp && visibleGroups.size > 1
            if (useTwoColumns) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    visibleGroups.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            pair.forEach { group ->
                                SkillGroupCard(
                                    group = group,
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
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    visibleGroups.forEach { group ->
                        SkillGroupCard(group = group)
                    }
                }
            }
        }
    }
}

@Composable
private fun SkillGroupCard(
    group: SkillGroup,
    modifier: Modifier = Modifier,
) {
    val accent = skillCategoryAccent(group.category)
    PortfolioSurfaceCard(modifier = modifier) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(accent.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = skillCategoryIcon(group.category),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Column {
                    Text(
                        text = group.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = group.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                group.skills.forEach { skill ->
                    SkillBarRow(skill = skill, accent = accent)
                }
            }
        }
    }
}

@Composable
private fun SkillBarRow(
    skill: SkillItem,
    accent: Color,
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = ObsidianSurfaceVariant,
        border = BorderStroke(1.dp, ObsidianBorderSubtle),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = skill.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = accent.copy(alpha = 0.14f),
                ) {
                    Text(
                        text = skill.levelLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { skill.level },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = accent,
                trackColor = ObsidianBorder,
                strokeCap = StrokeCap.Round,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = skill.context,
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
            )
        }
    }
}
