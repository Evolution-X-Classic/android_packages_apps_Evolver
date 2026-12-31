/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import androidx.activity.compose.LocalActivity
import androidx.appcompat.R as AppCompatR
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.window.embedding.ActivityEmbeddingController
import com.android.settingslib.spa.framework.compose.LocalNavController
import com.android.settingslib.spa.framework.theme.settingsBackground
import kotlin.math.roundToInt

private val CollapsedHeight = 56.dp
private val ExpandedTitleHeight = 120.dp

// Like the "fade" titleCollapseMode of Settings, one title is gone before the other shows up.
private const val EXPANDED_TITLE_GONE = 0.4f
private const val COLLAPSED_TITLE_START = 0.5f

/**
 * The scaffold of every page. Unlike RegularScaffold of SPA, it never shows both titles at once,
 * and pages that fit on the screen stretch as well, both like in Settings.
 *
 * @param isFirstLayerPage hides the back button when shown next to the Settings homepage.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EvolverScaffold(
    title: String,
    isFirstLayerPage: Boolean = false,
    content: @Composable () -> Unit,
) {
    val activity = LocalActivity.current
    LaunchedEffect(activity, title) { activity?.title = title }

    // Starts collapsed, like Settings.
    val collapsedOffset = with(LocalDensity.current) { -ExpandedTitleHeight.toPx() }
    val scrollBehavior =
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
            // The saved offsets are in pixels, so start over when the display size changes.
            key(collapsedOffset) {
                rememberTopAppBarState(
                    initialHeightOffsetLimit = collapsedOffset,
                    initialHeightOffset = collapsedOffset,
                )
            }
        )

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { EvolverTopAppBar(title, scrollBehavior.state, isFirstLayerPage) },
        containerColor = MaterialTheme.colorScheme.settingsBackground,
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { padding ->
        val direction = LocalLayoutDirection.current
        BoxWithConstraints(
            Modifier.padding(
                start = padding.calculateStartPadding(direction),
                top = padding.calculateTopPadding(),
                end = padding.calculateEndPadding(direction),
            )
        ) {
            // Compose only stretches what can scroll, so leave a pixel to scroll.
            val minHeight = with(LocalDensity.current) { maxHeight + 1.toDp() }
            Column(
                Modifier.verticalScroll(rememberScrollState())
                    .heightIn(min = minHeight)
                    .padding(bottom = padding.calculateBottomPadding())
            ) {
                content()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun EvolverTopAppBar(title: String, state: TopAppBarState, isFirstLayerPage: Boolean) {
    val showsCollapsedTitle by
        remember(state) { derivedStateOf { state.collapsedFraction >= COLLAPSED_TITLE_START } }
    Column(
        Modifier.windowInsetsPadding(
                WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top)
            )
            // Passes drags of the bar on to the scroll behavior.
            .scrollable(rememberScrollableState { 0f }, Orientation.Vertical)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(CollapsedHeight).padding(start = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (!isFirstLayerPage || !isActivityEmbedded()) BackButton()
            Title(
                title = title,
                style = MaterialTheme.typography.titleLargeEmphasized,
                maxLines = 1,
                visible = showsCollapsedTitle,
                alpha = {
                    (state.collapsedFraction - COLLAPSED_TITLE_START) / (1 - COLLAPSED_TITLE_START)
                },
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        Box(
            modifier =
                Modifier.fillMaxWidth().clipToBounds().layout { measurable, constraints ->
                    val fullHeight = ExpandedTitleHeight.roundToPx()
                    val placeable =
                        measurable.measure(
                            constraints.copy(minHeight = fullHeight, maxHeight = fullHeight)
                        )
                    val height = (fullHeight + state.heightOffset.roundToInt()).coerceAtLeast(0)
                    layout(placeable.width, height) { placeable.place(0, height - fullHeight) }
                },
            contentAlignment = Alignment.BottomStart,
        ) {
            Title(
                title = title,
                style = MaterialTheme.typography.displaySmallEmphasized,
                maxLines = 2,
                visible = !showsCollapsedTitle,
                alpha = { 1 - state.collapsedFraction / EXPANDED_TITLE_GONE },
                modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 28.dp),
            )
        }
    }
}

@Composable
private fun Title(
    title: String,
    style: TextStyle,
    maxLines: Int,
    visible: Boolean,
    alpha: () -> Float,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    // The heights are fixed, so the titles don't follow the font size, as in Settings.
    CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale = 1f)) {
        Text(
            text = title,
            modifier =
                modifier
                    .then(
                        if (visible) Modifier.semantics { heading() }
                        else Modifier.clearAndSetSemantics {}
                    )
                    .graphicsLayer { this.alpha = alpha().coerceIn(0f, 1f) },
            color = MaterialTheme.colorScheme.onSurface,
            overflow = TextOverflow.Ellipsis,
            maxLines = maxLines,
            style = style,
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun BackButton() {
    val navController = LocalNavController.current
    FilledTonalIconButton(
        onClick = { navController.navigateBack() },
        shape = IconButtonDefaults.smallRoundShape,
        colors =
            IconButtonDefaults.filledTonalIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
            ),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
            contentDescription = stringResource(AppCompatR.string.abc_action_bar_up_description),
        )
    }
}

@Composable
private fun isActivityEmbedded(): Boolean {
    val activity = LocalActivity.current ?: return false
    return remember(activity) {
        ActivityEmbeddingController.getInstance(activity).isActivityEmbedded(activity)
    }
}
