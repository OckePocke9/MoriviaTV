package com.morivia.tv.ui.screens.collection

import com.morivia.tv.ui.theme.MoriviaTheme

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Reorder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.tv.material3.Border
import androidx.tv.material3.Button
import androidx.tv.material3.ButtonDefaults
import androidx.tv.material3.Card
import androidx.tv.material3.CardDefaults
import androidx.tv.material3.ClickableSurfaceDefaults
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Icon
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.SurfaceDefaults
import androidx.tv.material3.Switch
import androidx.tv.material3.SwitchDefaults
import androidx.tv.material3.Text
import coil3.compose.AsyncImage
import com.morivia.tv.domain.model.AddonCatalogCollectionSource
import com.morivia.tv.domain.model.catalogTypesMatch
import com.morivia.tv.domain.model.collectionCatalogKey
import com.morivia.tv.domain.model.CollectionFolder
import com.morivia.tv.domain.model.CollectionSource
import com.morivia.tv.domain.model.FolderViewMode
import com.morivia.tv.domain.model.PosterShape
import com.morivia.tv.domain.model.TmdbCollectionFilters
import com.morivia.tv.domain.model.TmdbCollectionMediaType
import com.morivia.tv.domain.model.TmdbCollectionSort
import com.morivia.tv.domain.model.TmdbCollectionSource
import com.morivia.tv.domain.model.TraktCollectionSource
import com.morivia.tv.ui.components.LoadingIndicator
import com.morivia.tv.ui.components.TvReorderList
import com.morivia.tv.ui.components.tvReorderDisabledFocusBorder
import com.morivia.tv.ui.screens.settings.SettingsVerticalScrollIndicators
import com.morivia.tv.R
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.TextStyle

@OptIn(ExperimentalTvMaterial3Api::class, androidx.compose.ui.ExperimentalComposeUiApi::class)
@Composable
fun FolderEditorContent(
    viewModel: CollectionEditorViewModel,
    uiState: CollectionEditorUiState
) {
    val folder = uiState.editingFolder ?: return

    val sourcesScrollState = key(folder.id) { rememberScrollState() }
    val sourceRowHeightCache = remember(folder.id) { mutableMapOf<String, Float>() }
    val titleFocusRequester = remember(folder.id) { FocusRequester() }
    val noneCoverFocusRequester = remember(folder.id) { FocusRequester() }
    val emojiCoverFocusRequester = remember(folder.id) { FocusRequester() }
    val imageCoverFocusRequester = remember(folder.id) { FocusRequester() }
    val addCatalogFocusRequester = remember(folder.id) { FocusRequester() }
    val addTmdbFocusRequester = remember(folder.id) { FocusRequester() }
    val addTraktFocusRequester = remember(folder.id) { FocusRequester() }
    val sourceGenreFocusRequesters = remember(folder.id) { mutableMapOf<String, FocusRequester>() }
    val sourceEditFocusRequesters = remember(folder.id) { mutableMapOf<String, FocusRequester>() }
    val sourceRemoveFocusRequesters = remember(folder.id) { mutableMapOf<String, FocusRequester>() }
    var pendingFocusTarget by remember(folder.id) {
        mutableStateOf<FolderFocusTarget?>(FolderFocusTarget.Title)
    }

    val sourceKeys = remember(folder.sources) { collectionSourceKeys(folder.sources) }

    LaunchedEffect(sourceKeys) {
        val validKeys = sourceKeys.toSet()
        sourceGenreFocusRequesters.keys.retainAll(validKeys)
        sourceEditFocusRequesters.keys.retainAll(validKeys)
        sourceRemoveFocusRequesters.keys.retainAll(validKeys)
    }

    val genrePickerIndex = uiState.genrePickerSourceIndex
    val genrePickerSource = genrePickerIndex?.let { folder.sources.getOrNull(it) as? AddonCatalogCollectionSource }
    val genrePickerCatalog = genrePickerSource?.let { source ->
        uiState.availableCatalogs.find {
            it.addonId == source.addonId && catalogTypesMatch(it.type, source.type) && it.catalogId == source.catalogId
        }
    }
    val showGenrePicker = genrePickerIndex != null &&
        genrePickerSource != null &&
        genrePickerCatalog != null &&
        genrePickerCatalog.genreOptions.isNotEmpty()
    val activePickerOpen = uiState.showCatalogPicker ||
        uiState.showTmdbSourcePicker ||
        uiState.showTraktSourcePicker ||
        uiState.showEmojiPicker ||
        showGenrePicker

    val ensureComposedSourceKey = when (val target = pendingFocusTarget) {
        is FolderFocusTarget.SourceGenre -> sourceKeys.getOrNull(target.sourceIndex)
        is FolderFocusTarget.SourceEdit -> sourceKeys.getOrNull(target.sourceIndex)
        is FolderFocusTarget.SourceRemove -> sourceKeys.takeIf { it.isNotEmpty() }
            ?.let { it[target.sourceIndex.coerceIn(0, it.lastIndex)] }
        else -> null
    }

    LaunchedEffect(folder.id, activePickerOpen, pendingFocusTarget, sourceKeys) {
        if (activePickerOpen) return@LaunchedEffect
        val target = pendingFocusTarget ?: return@LaunchedEffect
        val requester = when (target) {
            FolderFocusTarget.Title -> titleFocusRequester
            FolderFocusTarget.EmojiCover -> emojiCoverFocusRequester
            FolderFocusTarget.AddCatalog -> addCatalogFocusRequester
            FolderFocusTarget.AddTmdb -> addTmdbFocusRequester
            FolderFocusTarget.AddTrakt -> addTraktFocusRequester
            is FolderFocusTarget.SourceGenre -> {
                sourceKeys.getOrNull(target.sourceIndex)
                    ?.let { sourceGenreFocusRequesters.getOrPut(it) { FocusRequester() } }
                    ?: addCatalogFocusRequester
            }
            is FolderFocusTarget.SourceEdit -> {
                sourceKeys.getOrNull(target.sourceIndex)
                    ?.let { sourceEditFocusRequesters.getOrPut(it) { FocusRequester() } }
                    ?: addCatalogFocusRequester
            }
            is FolderFocusTarget.SourceRemove -> {
                if (sourceKeys.isEmpty()) {
                    addCatalogFocusRequester
                } else {
                    val targetKey = sourceKeys[target.sourceIndex.coerceIn(0, sourceKeys.lastIndex)]
                    sourceRemoveFocusRequesters.getOrPut(targetKey) { FocusRequester() }
                }
            }
        }
        val focused = requestFocusWhenReady(requester)
        if (!focused && requester !== titleFocusRequester) {
            requestFocusWhenReady(addCatalogFocusRequester) || requestFocusWhenReady(titleFocusRequester)
        }
        if (pendingFocusTarget == target) {
            pendingFocusTarget = null
        }
    }

    if (uiState.showCatalogPicker) {
        BackHandler { viewModel.hideCatalogPicker() }
        CatalogPickerContent(
            catalogs = uiState.availableCatalogs,
            alreadyAdded = folder.sources,
            onToggle = { viewModel.toggleCatalogSource(it) },
            onBack = { viewModel.hideCatalogPicker() }
        )
        return
    }

    if (uiState.showTmdbSourcePicker) {
        BackHandler { viewModel.hideTmdbSourcePicker() }
        TmdbSourcePickerContent(
            uiState = uiState,
            presets = viewModel.tmdbPresets(),
            isEditing = uiState.editingTmdbSourceIndex != null,
            onModeChange = { viewModel.setTmdbBuilderMode(it) },
            onInputChange = { viewModel.setTmdbInput(it) },
            onTitleChange = { viewModel.setTmdbTitleInput(it) },
            onMediaTypeChange = { viewModel.setTmdbMediaType(it) },
            onMediaBothChange = { viewModel.setTmdbMediaBoth(it) },
            onSortChange = { viewModel.setTmdbSortBy(it) },
            onFiltersChange = { viewModel.setTmdbFilters(it) },
            onSearchCompanies = { viewModel.searchTmdbCompanies() },
            onSearchCollections = { viewModel.searchTmdbCollections() },
            onAddSource = { viewModel.addTmdbSource(it) },
            onAddSources = { viewModel.addTmdbSources(it) },
            onAddFromInput = { viewModel.addTmdbSourceFromInput() },
            onAddDiscover = { viewModel.addDiscoverSource() },
            onBack = { viewModel.hideTmdbSourcePicker() }
        )
        return
    }

    if (uiState.showTraktSourcePicker) {
        BackHandler { viewModel.hideTraktSourcePicker() }
        TraktSourcePickerContent(
            uiState = uiState,
            isEditing = uiState.editingTraktSourceIndex != null,
            onInputChange = { viewModel.setTraktInput(it) },
            onTitleChange = { viewModel.setTraktTitleInput(it) },
            onMediaTypeChange = { viewModel.setTraktMediaType(it) },
            onMediaBothChange = { viewModel.setTraktMediaBoth(it) },
            onSortChange = { viewModel.setTraktSortBy(it) },
            onSortHowChange = { viewModel.setTraktSortHow(it) },
            onSearch = { viewModel.searchTraktLists() },
            onAddFromInput = { viewModel.addTraktSourceFromInput() },
            onAddResult = { viewModel.addTraktSourceFromResult(it) },
            onBack = { viewModel.hideTraktSourcePicker() }
        )
        return
    }

    if (uiState.showEmojiPicker) {
        BackHandler { viewModel.hideEmojiPicker() }
        EmojiPickerContent(
            selectedEmoji = folder.coverEmoji,
            onSelect = { emoji ->
                viewModel.updateFolderCoverEmoji(emoji)
                viewModel.hideEmojiPicker()
            },
            onBack = { viewModel.hideEmojiPicker() }
        )
        return
    }

    if (showGenrePicker) {
        val activeGenreIndex = genrePickerIndex
        val activeGenreSource = genrePickerSource
        val activeGenreCatalog = genrePickerCatalog
        BackHandler { viewModel.hideGenrePicker() }
        GenrePickerContent(
            title = activeGenreCatalog.catalogName,
            selectedGenre = activeGenreSource.genre,
            genreOptions = activeGenreCatalog.genreOptions,
            allowAll = !activeGenreCatalog.genreRequired,
            onSelect = { genre ->
                viewModel.updateCatalogSourceGenre(activeGenreIndex, genre)
                viewModel.hideGenrePicker()
            },
            onBack = { viewModel.hideGenrePicker() }
        )
        return
    }

    var showUnsavedFolderDialog by remember(folder.id) { mutableStateOf(false) }

    BackHandler(enabled = uiState.movingSourceKey == null) {
        when {
            showUnsavedFolderDialog -> showUnsavedFolderDialog = false
            uiState.hasUnsavedFolderChanges -> showUnsavedFolderDialog = true
            else -> viewModel.cancelFolderEdit()
        }
    }

    val sourceItems = remember(sourceKeys, folder.sources) {
        sourceKeys.zip(folder.sources).mapIndexed { index, (key, source) ->
            FolderSourceItem(key = key, index = index, source = source)
        }
    }

    val sourcesMovingIndex = sourceItems.indexOfFirst { it.key == uiState.movingSourceKey }
    Box(modifier = Modifier.fillMaxSize()) {
        TvReorderList(
            items = sourceItems,
            key = { it.key },
            canMove = { sourceItems.size > 1 && uiState.movingSourceKey == null },
            movingKey = uiState.movingSourceKey,
            onStartMove = viewModel::enterSourceMoveMode,
            onMoveBy = viewModel::moveSourceDuringDrag,
            onConfirmMove = { viewModel.confirmSourceMove() },
            onCancelMove = viewModel::cancelSourceMove,
            modifier = Modifier.fillMaxSize(),
            scrollState = sourcesScrollState,
            ensureComposedKey = ensureComposedSourceKey,
            rowHeightCache = sourceRowHeightCache,
            contentPadding = PaddingValues(
                top = MoriviaTheme.spacing.xxxl,
                start = MoriviaTheme.spacing.xxxl,
                end = MoriviaTheme.spacing.xxxl,
                bottom = MoriviaTheme.spacing.xxxl
            ),
            header = {
                Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.collections_editor_edit_folder),
                        style = MaterialTheme.typography.headlineMedium.copy(textDirection = TextDirection.Content),
                        color = MoriviaTheme.colors.TextPrimary,
                    )
                    val cancelButtonFocusRequester = remember(folder.id) { FocusRequester() }
                    val saveButtonFocusRequester = remember(folder.id) { FocusRequester() }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.sm),
                        modifier = Modifier.focusEntryTarget(
                            if (uiState.canSaveFolder) saveButtonFocusRequester else cancelButtonFocusRequester
                        )
                    ) {
                        MoriviaButton(
                            onClick = {
                                if (uiState.hasUnsavedFolderChanges) {
                                    showUnsavedFolderDialog = true
                                } else {
                                    viewModel.cancelFolderEdit()
                                }
                            },
                            modifier = Modifier.focusRequester(cancelButtonFocusRequester),
                            enabled = uiState.movingSourceKey == null
                        ) {
                            Text(stringResource(R.string.collections_cancel))
                        }
                        MoriviaButton(
                            onClick = { viewModel.saveFolderEdit() },
                            modifier = Modifier.focusRequester(saveButtonFocusRequester),
                            enabled = uiState.canSaveFolder
                        ) {
                            Text(stringResource(R.string.collections_editor_save))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.xl))

                Text(stringResource(R.string.collections_editor_folder_title), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                MoriviaTextField(
                    value = folder.title,
                    onValueChange = { viewModel.updateFolderTitle(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .blockHorizontalFocus(),
                    placeholder = stringResource(R.string.collections_editor_placeholder_folder),
                    focusRequester = titleFocusRequester
                )
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.lg))

                val hasEmoji = !folder.coverEmoji.isNullOrBlank()
                val coverMode = when {
                    folder.coverImageUrl != null -> "image"
                    hasEmoji -> "emoji"
                    else -> "none"
                }
                val selectedCoverFocusRequester = when (coverMode) {
                    "emoji" -> emojiCoverFocusRequester
                    "image" -> imageCoverFocusRequester
                    else -> noneCoverFocusRequester
                }

                Text(stringResource(R.string.collections_editor_cover), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md),
                    modifier = Modifier.focusEntryTarget(selectedCoverFocusRequester)
                ) {
                    Button(
                        onClick = { viewModel.clearFolderCover() },
                        modifier = Modifier
                            .focusRequester(noneCoverFocusRequester)
                            .semantics {
                                role = Role.RadioButton
                                selected = coverMode == "none"
                            },
                        colors = ButtonDefaults.colors(
                            containerColor = if (coverMode == "none") MoriviaTheme.colors.Secondary.copy(alpha = 0.3f) else MoriviaTheme.colors.BackgroundCard,
                            contentColor = if (coverMode == "none") MoriviaTheme.colors.Secondary else MoriviaTheme.colors.TextSecondary,
                            focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                            focusedContentColor = MoriviaTheme.colors.Primary
                        ),
                        border = ButtonDefaults.border(
                            border = if (coverMode == "none") Border(
                                border = BorderStroke(MoriviaTheme.spacing.xxs, MoriviaTheme.colors.Secondary),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            ) else Border.None,
                            focusedBorder = Border(
                                border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            )
                        ),
                        shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                    ) { Text(stringResource(R.string.collections_editor_cover_none)) }

                    Button(
                        onClick = {
                            pendingFocusTarget = FolderFocusTarget.EmojiCover
                            viewModel.showEmojiPicker()
                        },
                        modifier = Modifier
                            .focusRequester(emojiCoverFocusRequester)
                            .semantics {
                                role = Role.RadioButton
                                selected = coverMode == "emoji"
                            },
                        colors = ButtonDefaults.colors(
                            containerColor = if (coverMode == "emoji") MoriviaTheme.colors.Secondary.copy(alpha = 0.3f) else MoriviaTheme.colors.BackgroundCard,
                            contentColor = if (coverMode == "emoji") MoriviaTheme.colors.Secondary else MoriviaTheme.colors.TextSecondary,
                            focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                            focusedContentColor = MoriviaTheme.colors.Primary
                        ),
                        border = ButtonDefaults.border(
                            border = if (coverMode == "emoji") Border(
                                border = BorderStroke(MoriviaTheme.spacing.xxs, MoriviaTheme.colors.Secondary),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            ) else Border.None,
                            focusedBorder = Border(
                                border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            )
                        ),
                        shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                    ) {
                        if (hasEmoji) {
                            Text("${folder.coverEmoji}  ${stringResource(R.string.collections_editor_cover_emoji)}")
                        } else {
                            Text(stringResource(R.string.collections_editor_cover_emoji))
                        }
                    }

                    Button(
                        onClick = { viewModel.switchToImageMode() },
                        modifier = Modifier
                            .focusRequester(imageCoverFocusRequester)
                            .semantics {
                                role = Role.RadioButton
                                selected = coverMode == "image"
                            },
                        colors = ButtonDefaults.colors(
                            containerColor = if (coverMode == "image") MoriviaTheme.colors.Secondary.copy(alpha = 0.3f) else MoriviaTheme.colors.BackgroundCard,
                            contentColor = if (coverMode == "image") MoriviaTheme.colors.Secondary else MoriviaTheme.colors.TextSecondary,
                            focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                            focusedContentColor = MoriviaTheme.colors.Primary
                        ),
                        border = ButtonDefaults.border(
                            border = if (coverMode == "image") Border(
                                border = BorderStroke(MoriviaTheme.spacing.xxs, MoriviaTheme.colors.Secondary),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            ) else Border.None,
                            focusedBorder = Border(
                                border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            )
                        ),
                        shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                    ) { Text(stringResource(R.string.collections_editor_cover_image_url)) }
                }

                if (coverMode == "image") {
                    Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md)
                    ) {
                        MoriviaTextField(
                            value = folder.coverImageUrl ?: "",
                            onValueChange = { viewModel.updateFolderCoverImage(it) },
                            modifier = Modifier
                                .weight(1f)
                                .blockHorizontalFocus(),
                            placeholder = stringResource(R.string.collections_editor_url_short_placeholder)
                        )
                        if (!folder.coverImageUrl.isNullOrBlank()) {
                            Surface(
                                modifier = Modifier
                                    .width(MoriviaTheme.spacing.huge)
                                    .height(MoriviaTheme.spacing.huge),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md),
                                colors = SurfaceDefaults.colors(containerColor = MoriviaTheme.colors.BackgroundCard)
                            ) {
                                AsyncImage(
                                    model = folder.coverImageUrl,
                                    contentDescription = stringResource(R.string.cd_preview),
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(MoriviaTheme.radii.md)),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.md))
                Text(stringResource(R.string.collections_editor_focus_gif), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                MoriviaTextField(
                    value = folder.focusGifUrl.orEmpty(),
                    onValueChange = { viewModel.updateFolderFocusGifUrl(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .blockHorizontalFocus(),
                    placeholder = stringResource(R.string.collections_editor_placeholder_gif)
                )

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.md))
                Card(
                    onClick = { viewModel.updateFolderFocusGifEnabled(!folder.focusGifEnabled) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .blockHorizontalFocus()
                        .semantics {
                            role = Role.Switch
                            toggleableState = if (folder.focusGifEnabled) ToggleableState.On else ToggleableState.Off
                        },
                    colors = CardDefaults.colors(
                        containerColor = MoriviaTheme.colors.BackgroundCard,
                        focusedContainerColor = MoriviaTheme.colors.FocusBackground
                    ),
                    border = CardDefaults.border(
                        focusedBorder = Border(
                            border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                            shape = RoundedCornerShape(MoriviaTheme.radii.md)
                        )
                    ),
                    scale = CardDefaults.scale(focusedScale = 1f),
                    shape = CardDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = MoriviaTheme.spacing.lg, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(stringResource(R.string.collections_editor_play_gif), style = MaterialTheme.typography.bodyLarge, color = MoriviaTheme.colors.TextPrimary)
                        Switch(
                            checked = folder.focusGifEnabled,
                            onCheckedChange = null,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MoriviaTheme.colors.Secondary,
                                checkedTrackColor = MoriviaTheme.colors.Secondary.copy(alpha = 0.3f),
                                uncheckedThumbColor = MoriviaTheme.colors.TextSecondary,
                                uncheckedTrackColor = MoriviaTheme.colors.BackgroundCard
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.md))
                Text(stringResource(R.string.collections_editor_hero_backdrop), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md)
                ) {
                    MoriviaTextField(
                        value = folder.heroBackdropUrl.orEmpty(),
                        onValueChange = { viewModel.updateFolderHeroBackdropUrl(it) },
                        modifier = Modifier
                            .weight(1f)
                            .blockHorizontalFocus(),
                        placeholder = stringResource(R.string.collections_editor_placeholder_hero_backdrop)
                    )
                    if (!folder.heroBackdropUrl.isNullOrBlank()) {
                        Surface(
                            modifier = Modifier
                                .width(MoriviaTheme.spacing.huge)
                                .height(MoriviaTheme.spacing.huge),
                            shape = RoundedCornerShape(MoriviaTheme.radii.md),
                            colors = SurfaceDefaults.colors(containerColor = MoriviaTheme.colors.BackgroundCard)
                        ) {
                            AsyncImage(
                                model = folder.heroBackdropUrl,
                                contentDescription = stringResource(R.string.cd_preview),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(MoriviaTheme.radii.md)),
                                contentScale = ContentScale.FillBounds
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.md))
                Text(stringResource(R.string.collections_editor_hero_video), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                MoriviaTextField(
                    value = folder.heroVideoUrl.orEmpty(),
                    onValueChange = { viewModel.updateFolderHeroVideoUrl(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .blockHorizontalFocus(),
                    placeholder = stringResource(R.string.collections_editor_placeholder_hero_video)
                )

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.md))
                Text(stringResource(R.string.collections_editor_title_logo), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md)
                ) {
                    MoriviaTextField(
                        value = folder.titleLogoUrl.orEmpty(),
                        onValueChange = { viewModel.updateFolderTitleLogoUrl(it) },
                        modifier = Modifier
                            .weight(1f)
                            .blockHorizontalFocus(),
                        placeholder = stringResource(R.string.collections_editor_placeholder_title_logo)
                    )
                    if (!folder.titleLogoUrl.isNullOrBlank()) {
                        Surface(
                            modifier = Modifier
                                .width(100.dp)
                                .height(MoriviaTheme.spacing.huge),
                            shape = RoundedCornerShape(MoriviaTheme.radii.md),
                            colors = SurfaceDefaults.colors(containerColor = MoriviaTheme.colors.BackgroundCard)
                        ) {
                            AsyncImage(
                                model = folder.titleLogoUrl,
                                contentDescription = stringResource(R.string.cd_preview),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(MoriviaTheme.radii.md)),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.lg))
                Text(stringResource(R.string.collections_editor_tile_shape), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                val shapeFocusRequesters = remember { PosterShape.entries.associateWith { FocusRequester() } }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md),
                    modifier = Modifier.focusEntryTarget(
                        shapeFocusRequesters[folder.tileShape] ?: FocusRequester.Default
                    )
                ) {
                    PosterShape.entries.forEach { shape ->
                        val label = when (shape) {
                            PosterShape.POSTER -> stringResource(R.string.collections_editor_shape_poster)
                            PosterShape.LANDSCAPE -> stringResource(R.string.collections_editor_shape_wide)
                            PosterShape.SQUARE -> stringResource(R.string.collections_editor_shape_square)
                        }
                        val isSelected = folder.tileShape == shape
                        Button(
                            onClick = { viewModel.updateFolderTileShape(shape) },
                            modifier = Modifier
                                .focusRequester(shapeFocusRequesters[shape]!!)
                                .semantics {
                                    role = Role.RadioButton
                                    selected = isSelected
                                },
                            colors = ButtonDefaults.colors(
                                containerColor = if (isSelected) MoriviaTheme.colors.Secondary.copy(alpha = 0.3f) else MoriviaTheme.colors.BackgroundCard,
                                contentColor = if (isSelected) MoriviaTheme.colors.Secondary else MoriviaTheme.colors.TextSecondary,
                                focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                                focusedContentColor = MoriviaTheme.colors.Primary
                            ),
                            border = ButtonDefaults.border(
                                border = if (isSelected) Border(
                                    border = BorderStroke(MoriviaTheme.spacing.xxs, MoriviaTheme.colors.Secondary),
                                    shape = RoundedCornerShape(MoriviaTheme.radii.md)
                                ) else Border.None,
                                focusedBorder = Border(
                                    border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                    shape = RoundedCornerShape(MoriviaTheme.radii.md)
                                )
                            ),
                            shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                        ) {
                            Text(label)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.lg))
                Card(
                    onClick = { viewModel.updateFolderHideTitle(!folder.hideTitle) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .blockHorizontalFocus()
                        .semantics {
                            role = Role.Switch
                            toggleableState = if (folder.hideTitle) ToggleableState.On else ToggleableState.Off
                        },
                    colors = CardDefaults.colors(
                        containerColor = MoriviaTheme.colors.BackgroundCard,
                        focusedContainerColor = MoriviaTheme.colors.FocusBackground
                    ),
                    border = CardDefaults.border(
                        focusedBorder = Border(
                            border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                            shape = RoundedCornerShape(MoriviaTheme.radii.md)
                        )
                    ),
                    shape = CardDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md)),
                    scale = CardDefaults.scale(focusedScale = 1.02f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.collections_editor_hide_title),
                                style = MaterialTheme.typography.titleMedium.copy(textDirection = TextDirection.Content),
                                color = MoriviaTheme.colors.TextPrimary,
                            )
                            Spacer(modifier = Modifier.height(MoriviaTheme.spacing.xs))
                            Text(
                                text = stringResource(R.string.collections_editor_hide_title_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MoriviaTheme.colors.TextSecondary
                            )
                        }
                        Spacer(modifier = Modifier.width(MoriviaTheme.spacing.md))
                        Switch(
                            checked = folder.hideTitle,
                            onCheckedChange = null,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MoriviaTheme.colors.Secondary,
                                checkedTrackColor = MoriviaTheme.colors.Secondary.copy(alpha = 0.3f),
                                uncheckedThumbColor = MoriviaTheme.colors.TextSecondary,
                                uncheckedTrackColor = MoriviaTheme.colors.BackgroundCard
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.lg))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.collections_editor_catalogs), style = MaterialTheme.typography.labelLarge, color = MoriviaTheme.colors.TextSecondary)
                    Text(
                        "${folder.sources.size} ${stringResource(R.string.collections_editor_sources).lowercase()}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MoriviaTheme.colors.TextTertiary
                    )
                }
                Spacer(modifier = Modifier.height(MoriviaTheme.spacing.lg))
                }
            },
            footer = {
            Row(
                modifier = Modifier
                    .padding(top = if (sourceItems.isEmpty()) 0.dp else MoriviaTheme.spacing.lg)
                    .focusEntryTarget(addCatalogFocusRequester),
                horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.md)
            ) {
                MoriviaButton(
                    onClick = {
                        pendingFocusTarget = FolderFocusTarget.AddCatalog
                        viewModel.showCatalogPicker()
                    },
                    modifier = Modifier.focusRequester(addCatalogFocusRequester),
                    enabled = uiState.movingSourceKey == null
                ) {
                    Icon(Icons.Default.Add, null)
                    Spacer(modifier = Modifier.width(MoriviaTheme.spacing.sm))
                    Text(stringResource(R.string.collections_editor_add_catalog))
                }
                MoriviaButton(
                    onClick = {
                        pendingFocusTarget = FolderFocusTarget.AddTmdb
                        viewModel.showTmdbSourcePicker()
                    },
                    modifier = Modifier.focusRequester(addTmdbFocusRequester),
                    enabled = uiState.movingSourceKey == null
                ) {
                    Icon(Icons.Default.Add, null)
                    Spacer(modifier = Modifier.width(MoriviaTheme.spacing.sm))
                    Text(stringResource(R.string.collections_editor_add_tmdb_source))
                }
                MoriviaButton(
                    onClick = {
                        pendingFocusTarget = FolderFocusTarget.AddTrakt
                        viewModel.showTraktSourcePicker()
                    },
                    modifier = Modifier.focusRequester(addTraktFocusRequester),
                    enabled = uiState.movingSourceKey == null
                ) {
                    Icon(Icons.Default.Add, null)
                    Spacer(modifier = Modifier.width(MoriviaTheme.spacing.sm))
                    Text(stringResource(R.string.collections_editor_add_trakt_source))
                }
            }
            },
        ) { item, isMoving, onStartMove, onConfirmMove ->
        val source = item.source
        val index = item.index
        val reorderActive = uiState.movingSourceKey != null
        val addonSource = source as? AddonCatalogCollectionSource
        val tmdbSource = source as? TmdbCollectionSource
        val traktSource = source as? TraktCollectionSource
        val catalog = addonSource?.let { addon ->
            uiState.availableCatalogs.find {
                it.addonId == addon.addonId && catalogTypesMatch(it.type, addon.type) && it.catalogId == addon.catalogId
            }
        }
        val addonCatalogInfo = addonSource?.let { src ->
            val exactKey = collectionCatalogKey(src.addonId, src.type, src.catalogId)
            uiState.addonCatalogInfoByKey[exactKey]
                ?: uiState.addonCatalogInfoByKey[collectionCatalogKey(src.addonId, src.type, src.catalogId.substringBefore(","))]
        }
        val isMissing = addonSource != null && catalog == null && addonCatalogInfo == null
        val sourceKey = item.key
        val genreFocusRequester = sourceGenreFocusRequesters.getOrPut(sourceKey) { FocusRequester() }
        val editFocusRequester = sourceEditFocusRequesters.getOrPut(sourceKey) { FocusRequester() }
        val removeFocusRequester = sourceRemoveFocusRequesters.getOrPut(sourceKey) { FocusRequester() }
        val genreLabel = addonSource?.genre ?: if (catalog?.genreRequired == true) {
            stringResource(R.string.collections_editor_select_genre)
        } else {
            stringResource(R.string.collections_editor_all_genres)
        }
        val addonTypeLabel = when (addonSource?.type?.lowercase()) {
            "movie" -> stringResource(R.string.type_movie)
            "series", "tv" -> stringResource(R.string.type_series)
            else -> addonSource?.type.orEmpty()
        }
        val hasGenreOptions = addonSource != null && catalog?.genreOptions?.isNotEmpty() == true
        val cardColor by animateColorAsState(
            targetValue = if (isMoving) {
                MoriviaTheme.colors.FocusBackground
            } else {
                MoriviaTheme.colors.BackgroundCard
            },
            animationSpec = com.morivia.tv.ui.theme.MoriviaMotion.focusTween(),
            label = "sourceCardColor",
        )
        Surface(
            shape = RoundedCornerShape(MoriviaTheme.radii.md),
            colors = SurfaceDefaults.colors(containerColor = cardColor),
            border = if (isMoving) {
                Border(
                    border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                    shape = RoundedCornerShape(MoriviaTheme.radii.md)
                )
            } else if (isMissing) Border(
                border = BorderStroke(MoriviaTheme.spacing.hairline, MoriviaTheme.colors.Error.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(MoriviaTheme.radii.md)
            ) else Border.None,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(MoriviaTheme.spacing.md),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = catalog?.catalogName?.replaceFirstChar { it.uppercase() }
                            ?: tmdbSource?.title
                            ?: traktSource?.title
                            ?: addonCatalogInfo?.catalogName?.replaceFirstChar { it.uppercase() }
                            ?: addonSource?.catalogId
                            ?: stringResource(R.string.collections_editor_source),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isMissing) MoriviaTheme.colors.Error else MoriviaTheme.colors.TextPrimary
                    )
                    Text(
                        text = when {
                            isMissing && addonSource.addonId in uiState.installedAddonIds -> stringResource(R.string.collections_editor_catalog_missing)
                            isMissing -> stringResource(R.string.collections_editor_addon_missing, addonSource.addonId)
                            addonSource != null && catalog != null -> "$addonTypeLabel - ${catalog.addonName}"
                            addonSource != null && addonCatalogInfo != null -> "$addonTypeLabel - ${addonCatalogInfo.addonName}"
                            tmdbSource != null -> tmdbSourceSubtitle(tmdbSource)
                            traktSource != null -> traktSourceSubtitle(traktSource)
                            else -> stringResource(R.string.collections_editor_source)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isMissing) MoriviaTheme.colors.Error.copy(alpha = 0.7f) else MoriviaTheme.colors.TextTertiary
                    )
                    if (hasGenreOptions) {
                        Spacer(modifier = Modifier.height(MoriviaTheme.spacing.sm))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.sm)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(MoriviaTheme.colors.BackgroundElevated)
                                    .padding(horizontal = 10.dp, vertical = MoriviaTheme.spacing.xs)
                            ) {
                                Text(
                                    text = stringResource(R.string.collections_editor_genre_filter),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MoriviaTheme.colors.TextSecondary
                                )
                            }
                            Text(
                                text = genreLabel,
                                style = MaterialTheme.typography.bodySmall,
                                color = MoriviaTheme.colors.TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(MoriviaTheme.spacing.sm),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.trapHorizontalFocus()
                ) {
                    if (hasGenreOptions) {
                        Button(
                            onClick = {
                                pendingFocusTarget = FolderFocusTarget.SourceGenre(index)
                                viewModel.showGenrePicker(index)
                            },
                            enabled = !reorderActive,
                            modifier = Modifier.focusRequester(genreFocusRequester),
                            colors = ButtonDefaults.colors(
                                containerColor = MoriviaTheme.colors.BackgroundElevated,
                                contentColor = MoriviaTheme.colors.TextSecondary,
                                focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                                focusedContentColor = MoriviaTheme.colors.Primary
                            ),
                            border = ButtonDefaults.border(
                                focusedBorder = Border(
                                    border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                    shape = RoundedCornerShape(MoriviaTheme.radii.md)
                                ),
                                focusedDisabledBorder = tvReorderDisabledFocusBorder(RoundedCornerShape(MoriviaTheme.radii.md))
                            ),
                            shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                        ) {
                            Text(stringResource(R.string.collections_editor_choose_genre))
                        }
                    }
                    Button(
                        onClick = if (isMoving) onConfirmMove else onStartMove,
                        enabled = isMoving || (sourceItems.size > 1 && !reorderActive),
                        colors = ButtonDefaults.colors(
                            containerColor = if (isMoving) MoriviaTheme.colors.Secondary else MoriviaTheme.colors.BackgroundCard,
                            contentColor = if (isMoving) MoriviaTheme.colors.OnSecondary else MoriviaTheme.colors.TextSecondary,
                            focusedContainerColor = if (isMoving) MoriviaTheme.colors.SecondaryVariant else MoriviaTheme.colors.FocusBackground,
                            focusedContentColor = if (isMoving) MoriviaTheme.colors.OnSecondary else MoriviaTheme.colors.Primary
                        ),
                        border = ButtonDefaults.border(
                            focusedBorder = Border(
                                border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            ),
                            focusedDisabledBorder = tvReorderDisabledFocusBorder(RoundedCornerShape(MoriviaTheme.radii.md))
                        ),
                        shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Reorder,
                            contentDescription = stringResource(R.string.cd_reorder)
                        )
                    }
                    if (tmdbSource != null) {
                        Button(
                            onClick = {
                                pendingFocusTarget = FolderFocusTarget.SourceEdit(index)
                                viewModel.editTmdbSource(index)
                            },
                            enabled = !reorderActive,
                            modifier = Modifier.focusRequester(editFocusRequester),
                            colors = ButtonDefaults.colors(
                                containerColor = MoriviaTheme.colors.BackgroundCard,
                                contentColor = MoriviaTheme.colors.TextSecondary,
                                focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                                focusedContentColor = MoriviaTheme.colors.TextPrimary
                            ),
                            border = ButtonDefaults.border(
                                focusedBorder = Border(
                                    border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                    shape = RoundedCornerShape(MoriviaTheme.radii.md)
                                ),
                                focusedDisabledBorder = tvReorderDisabledFocusBorder(RoundedCornerShape(MoriviaTheme.radii.md))
                            ),
                            shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                        ) {
                            Icon(Icons.Default.Edit, stringResource(R.string.cd_edit))
                        }
                    }
                    if (traktSource != null) {
                        Button(
                            onClick = {
                                pendingFocusTarget = FolderFocusTarget.SourceEdit(index)
                                viewModel.editTraktSource(index)
                            },
                            enabled = !reorderActive,
                            modifier = Modifier.focusRequester(editFocusRequester),
                            colors = ButtonDefaults.colors(
                                containerColor = MoriviaTheme.colors.BackgroundCard,
                                contentColor = MoriviaTheme.colors.TextSecondary,
                                focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                                focusedContentColor = MoriviaTheme.colors.TextPrimary
                            ),
                            border = ButtonDefaults.border(
                                focusedBorder = Border(
                                    border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                    shape = RoundedCornerShape(MoriviaTheme.radii.md)
                                ),
                                focusedDisabledBorder = tvReorderDisabledFocusBorder(RoundedCornerShape(MoriviaTheme.radii.md))
                            ),
                            shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                        ) {
                            Icon(Icons.Default.Edit, stringResource(R.string.cd_edit))
                        }
                    }
                    Button(
                        onClick = {
                            pendingFocusTarget = FolderFocusTarget.SourceRemove(index)
                            viewModel.removeCatalogSource(index)
                        },
                        enabled = !reorderActive,
                        modifier = Modifier.focusRequester(removeFocusRequester),
                        colors = ButtonDefaults.colors(
                            containerColor = MoriviaTheme.colors.BackgroundCard,
                            contentColor = MoriviaTheme.colors.TextSecondary,
                            focusedContainerColor = MoriviaTheme.colors.FocusBackground,
                            focusedContentColor = MoriviaTheme.colors.Error
                        ),
                        border = ButtonDefaults.border(
                            focusedBorder = Border(
                                border = MoriviaTheme.focusRing.border(MoriviaTheme.spacing.xxs),
                                shape = RoundedCornerShape(MoriviaTheme.radii.md)
                            ),
                            focusedDisabledBorder = tvReorderDisabledFocusBorder(RoundedCornerShape(MoriviaTheme.radii.md))
                        ),
                        shape = ButtonDefaults.shape(RoundedCornerShape(MoriviaTheme.radii.md))
                    ) {
                        Icon(Icons.Default.Close, stringResource(R.string.cd_remove))
                    }
                }
            }
        }
        }
        SettingsVerticalScrollIndicators(
            state = sourcesScrollState,
            suppressBackward = sourcesMovingIndex == 0,
            suppressForward = sourcesMovingIndex >= 0 &&
                sourcesMovingIndex == sourceItems.lastIndex,
            forceBackward = sourcesMovingIndex > 0,
            forceForward = sourcesMovingIndex in 0 until sourceItems.lastIndex
        )
    }

    if (showUnsavedFolderDialog) {
        val canSave = uiState.canSaveFolder
        UnsavedChangesDialog(
            title = stringResource(
                if (canSave) R.string.collections_editor_folder_unsaved_title
                else R.string.collections_editor_folder_unsaved_incomplete_title
            ),
            subtitle = stringResource(
                if (canSave) R.string.collections_editor_folder_unsaved_subtitle
                else R.string.collections_editor_folder_unsaved_missing_source
            ),
            canSave = canSave,
            onSave = {
                showUnsavedFolderDialog = false
                viewModel.saveFolderEdit()
            },
            onDiscard = {
                showUnsavedFolderDialog = false
                viewModel.cancelFolderEdit()
            },
            onDismiss = { showUnsavedFolderDialog = false }
        )
    }
}

private sealed interface FolderFocusTarget {
    data object Title : FolderFocusTarget
    data object EmojiCover : FolderFocusTarget
    data object AddCatalog : FolderFocusTarget
    data object AddTmdb : FolderFocusTarget
    data object AddTrakt : FolderFocusTarget
    data class SourceGenre(val sourceIndex: Int) : FolderFocusTarget
    data class SourceEdit(val sourceIndex: Int) : FolderFocusTarget
    data class SourceRemove(val sourceIndex: Int) : FolderFocusTarget
}

private data class FolderSourceItem(
    val key: String,
    val index: Int,
    val source: CollectionSource
)
