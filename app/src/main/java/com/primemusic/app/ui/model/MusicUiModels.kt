package com.primemusic.app.ui.model

import androidx.compose.ui.graphics.Color

enum class PrimeTab(val label: String) {
    HOME("Home"),
    LIBRARY("Library"),
    TELEGRAM("Telegram")
}

data class SongUiModel(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val durationText: String,
    val folderName: String,
    val isFromTelegram: Boolean = false,
    val coverColor: Color = Color(0xFF1ED760)
)

data class PlaylistUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val songCount: Int,
    val accentColor: Color
)

object SampleMusicData {
    val songs: List<SongUiModel> = listOf(
        SongUiModel(
            id = "1",
            title = "Midnight Rain Echo",
            artist = "Lin Htet",
            album = "Night Drive",
            durationText = "3:42",
            folderName = "Music",
            isFromTelegram = false,
            coverColor = Color(0xFF1ED760)
        ),
        SongUiModel(
            id = "2",
            title = "Neon City Lights",
            artist = "May Thu",
            album = "After Hours",
            durationText = "4:05",
            folderName = "Download",
            isFromTelegram = false,
            coverColor = Color(0xFF38BDF8)
        ),
        SongUiModel(
            id = "3",
            title = "Lost Acoustic Session",
            artist = "Kaung Myat",
            album = "Telegram Saved",
            durationText = "2:58",
            folderName = "Telegram",
            isFromTelegram = true,
            coverColor = Color(0xFFF59E0B)
        ),
        SongUiModel(
            id = "4",
            title = "Silent Horizon Mix",
            artist = "Thiri",
            album = "Channel Audio",
            durationText = "5:14",
            folderName = "Telegram Audio",
            isFromTelegram = true,
            coverColor = Color(0xFFA855F7)
        ),
        SongUiModel(
            id = "5",
            title = "Sunday Morning Walk",
            artist = "Zayar",
            album = "Slow Beats",
            durationText = "3:19",
            folderName = "Music",
            isFromTelegram = false,
            coverColor = Color(0xFFEC4899)
        )
    )

    val playlists: List<PlaylistUiModel> = listOf(
        PlaylistUiModel(
            id = "p1",
            name = "Telegram Saved Tracks",
            subtitle = "From chat & channel saves",
            songCount = 2,
            accentColor = Color(0xFF38BDF8)
        ),
        PlaylistUiModel(
            id = "p2",
            name = "Offline Favorites",
            subtitle = "Ready anytime without net",
            songCount = 3,
            accentColor = Color(0xFF1ED760)
        ),
        PlaylistUiModel(
            id = "p3",
            name = "Late Night Chill",
            subtitle = "Dark mode vibes",
            songCount = 4,
            accentColor = Color(0xFFA855F7)
        )
    )
}
