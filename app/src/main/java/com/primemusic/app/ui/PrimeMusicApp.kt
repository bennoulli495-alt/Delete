package com.primemusic.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FolderSpecial
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.primemusic.app.ui.components.MiniPlayerBar
import com.primemusic.app.ui.model.PrimeTab
import com.primemusic.app.ui.model.SampleMusicData
import com.primemusic.app.ui.model.SongUiModel
import com.primemusic.app.ui.screens.HomeScreen
import com.primemusic.app.ui.screens.LibraryScreen
import com.primemusic.app.ui.screens.NowPlayingScreen
import com.primemusic.app.ui.screens.TelegramFolderScreen
import kotlinx.coroutines.launch

private data class NavTabItem(
    val tab: PrimeTab,
    val icon: ImageVector
)

@Composable
fun PrimeMusicApp() {
    val allSongs = remember { SampleMusicData.songs }
    val telegramSongs = remember(allSongs) { allSongs.filter { it.isFromTelegram } }
    val playlists = remember { SampleMusicData.playlists }

    var selectedTab by remember { mutableStateOf(PrimeTab.HOME) }
    var searchQuery by remember { mutableStateOf("") }
    var currentSong by remember { mutableStateOf(allSongs.first()) }
    var isPlaying by remember { mutableStateOf(false) }
    var isVinylMode by remember { mutableStateOf(true) }
    var isFavorite by remember { mutableStateOf(false) }
    var isShuffleOn by remember { mutableStateOf(false) }
    var isRepeatOn by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0.28f) }
    var showNowPlaying by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val navItems = remember {
        listOf(
            NavTabItem(PrimeTab.HOME, Icons.Rounded.Home),
            NavTabItem(PrimeTab.LIBRARY, Icons.Rounded.LibraryMusic),
            NavTabItem(PrimeTab.TELEGRAM, Icons.Rounded.FolderSpecial)
        )
    }

    fun selectAndPlaySong(song: SongUiModel) {
        currentSong = song
        isPlaying = true
        progress = 0.05f
    }

    fun skipToNext() {
        val index = allSongs.indexOfFirst { it.id == currentSong.id }
        val nextIndex = if (index >= 0) (index + 1) % allSongs.size else 0
        currentSong = allSongs[nextIndex]
        isPlaying = true
        progress = 0.05f
    }

    fun skipToPrevious() {
        val index = allSongs.indexOfFirst { it.id == currentSong.id }
        val prevIndex = if (index > 0) index - 1 else allSongs.lastIndex
        currentSong = allSongs[prevIndex]
        isPlaying = true
        progress = 0.05f
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                Column(modifier = Modifier.navigationBarsPadding()) {
                    MiniPlayerBar(
                        song = currentSong,
                        isPlaying = isPlaying,
                        progress = progress,
                        onTogglePlayPause = { isPlaying = !isPlaying },
                        onSkipNext = { skipToNext() },
                        onOpenNowPlaying = { showNowPlaying = true }
                    )

                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        navItems.forEach { item ->
                            val selected = selectedTab == item.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { selectedTab = item.tab },
                                icon = {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.tab.label
                                    )
                                },
                                label = { Text(item.tab.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    PrimeTab.HOME -> HomeScreen(
                        songs = allSongs,
                        playlists = playlists,
                        currentSongId = currentSong.id,
                        isPlaying = isPlaying,
                        onSongClick = { selectAndPlaySong(it) },
                        onOpenTelegramTab = { selectedTab = PrimeTab.TELEGRAM }
                    )

                    PrimeTab.LIBRARY -> LibraryScreen(
                        songs = allSongs,
                        searchQuery = searchQuery,
                        currentSongId = currentSong.id,
                        isPlaying = isPlaying,
                        onSearchQueryChange = { searchQuery = it },
                        onSongClick = { selectAndPlaySong(it) }
                    )

                    PrimeTab.TELEGRAM -> TelegramFolderScreen(
                        telegramSongs = telegramSongs,
                        currentSongId = currentSong.id,
                        isPlaying = isPlaying,
                        onRefreshClick = {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Scanning Telegram folders (UI preview)")
                            }
                        },
                        onSongClick = { selectAndPlaySong(it) }
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = showNowPlaying,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            NowPlayingScreen(
                song = currentSong,
                isPlaying = isPlaying,
                isVinylMode = isVinylMode,
                isFavorite = isFavorite,
                isShuffleOn = isShuffleOn,
                isRepeatOn = isRepeatOn,
                progress = progress,
                currentTimeText = "1:04",
                onCollapse = { showNowPlaying = false },
                onToggleArtworkStyle = { isVinylMode = !isVinylMode },
                onToggleFavorite = { isFavorite = !isFavorite },
                onToggleShuffle = { isShuffleOn = !isShuffleOn },
                onToggleRepeat = { isRepeatOn = !isRepeatOn },
                onSeek = { progress = it },
                onPrevious = { skipToPrevious() },
                onTogglePlayPause = { isPlaying = !isPlaying },
                onNext = { skipToNext() }
            )
        }
    }
}
