package com.morivia.tv.ui.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.tv.material3.Border
import androidx.tv.material3.Card
import androidx.tv.material3.CardDefaults
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.morivia.tv.R
import com.morivia.tv.domain.model.MemberTier
import com.morivia.tv.ui.theme.MoriviaTheme

@Composable
internal fun DebugMemberTierCard(
    selectedTier: MemberTier?,
    onTierSelected: (MemberTier?) -> Unit
) {
    val options = listOf(
        null to stringResource(R.string.debug_member_tier_none),
        MemberTier.SUPPORTER to stringResource(R.string.debug_member_tier_one),
        MemberTier.SUPPORTER_PLUS to stringResource(R.string.debug_member_tier_two)
    )
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.xs)) {
            Text(
                text = stringResource(R.string.debug_member_tier_title),
                style = MaterialTheme.typography.titleMedium,
                color = MoriviaTheme.colors.TextPrimary
            )
            Text(
                text = stringResource(R.string.debug_member_tier_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MoriviaTheme.colors.TextSecondary
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.sm)
        ) {
            options.forEach { (tier, label) ->
                val selected = tier == selectedTier
                val shape = RoundedCornerShape(MoriviaTheme.radii.sm)
                Card(
                    onClick = { onTierSelected(tier) },
                    modifier = Modifier
                        .weight(1f)
                        .semantics {
                            role = Role.RadioButton
                            this.selected = selected
                        },
                    colors = CardDefaults.colors(
                        containerColor = if (selected) {
                            MoriviaTheme.colors.Secondary.copy(alpha = 0.2f)
                        } else {
                            MoriviaTheme.colors.BackgroundCard
                        },
                        focusedContainerColor = MoriviaTheme.colors.FocusBackground
                    ),
                    border = CardDefaults.border(
                        border = if (selected) {
                            Border(
                                border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.hairline),
                                shape = shape
                            )
                        } else {
                            Border.None
                        },
                        focusedBorder = Border(
                            border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                            shape = shape
                        )
                    ),
                    shape = CardDefaults.shape(shape),
                    scale = CardDefaults.scale(focusedScale = 1.04f)
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = MoriviaTheme.colors.TextPrimary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = MoriviaTheme.spacing.md, vertical = MoriviaTheme.spacing.lg),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
