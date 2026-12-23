package com.primemusic.app.ui

import android.app.Application
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.primemusic.app.ui.model.PrimeTab
import com.primemusic.app.ui.model.SampleMusicData
import com.primemusic.app.ui.model.SongUiModel

class PrimeMusicViewModel(application: Application) : AndroidViewModel(application) {

    // ExoPlayer ကို applicationContext နဲ့ ဖန်တီးတယ် — Activity leak မဖြစ်အောင်
    val player: ExoPlayer = ExoPlayer.Builder(application).build()

    var currentSong by mutableStateOf<SongUiModel?>(null)
        private set

    var isPlaying by mutableStateOf(false)
        private set

    var progress by mutableFloatStateOf(0f)
        private set

    var isShuffleOn by mutableStateOf(false)
        private set

    var isRepeatOn by mutableStateOf(false)
        private set

    val allSongs: List<SongUiModel> = SampleMusicData.songs

    init {
        // Player state ပြောင်းတိုင်း UI state ကို sync လုပ်တယ်
        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(playing: Boolean) {
                isPlaying = playing
            }

            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_ENDED) {
                    // သီချင်းဆုံးသွားရင် နောက်တစ်ပုဒ်ကို ဆက်ဖွင့်
                    skipToNext()
                }
            }
        })
    }

    fun playSong(song: SongUiModel) {
        currentSong = song
        progress = 0f

        // ⚠️ ဒီနေရာမှာ song.uri ကို သုံးရမယ် — လက်ရှိ SongUiModel မှာ uri မပါသေးဘူး
        // အောက်က "SongUiModel ကို ပြင်ခြင်း" ကို ကြည့်ပါ
        val mediaItem = MediaItem.fromUri(song.uri)
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
    }

    fun togglePlay() {
        if (currentSong == null && allSongs.isNotEmpty()) {
            playSong(allSongs.first())
            return
        }
        if (player.isPlaying) {
            player.pause()
        } else {
            player.play()
        }
    }

    fun skipToNext() {
        val list = allSongs
        if (list.isEmpty()) return
        val currentIndex = list.indexOfFirst { it.id == currentSong?.id }
        val nextIndex = if (isShuffleOn) {
            list.indices.filter { it != currentIndex }.random()
        } else {
            (currentIndex + 1) % list.size
        }
        playSong(list[nextIndex])
    }

    fun skipToPrevious() {
        val list = allSongs
        if (list.isEmpty()) return
        val currentIndex = list.indexOfFirst { it.id == currentSong?.id }
        val prevIndex = if (currentIndex <= 0) list.lastIndex else currentIndex - 1
        playSong(list[prevIndex])
    }

    fun toggleShuffle() {
        isShuffleOn = !isShuffleOn
    }

    fun toggleRepeat() {
        isRepeatOn = !isRepeatOn
        player.repeatMode = if (isRepeatOn) Player.REPEAT_MODE_ONE else Player.REPEAT_MODE_OFF
    }

    fun seekTo(fraction: Float) {
        progress = fraction.coerceIn(0f, 1f)
        val duration = player.duration
        if (duration > 0) {
            player.seekTo((duration * fraction).toLong())
        }
    }

    /** Progress bar ကို update လုပ်ဖို့ UI က ဒါကို ခေါ်မယ် */
    fun updateProgress() {
        val duration = player.duration
        if (duration > 0) {
            progress = player.currentPosition.toFloat() / duration.toFloat()
        }
    }

    override fun onCleared() {
        super.onCleared()
        // Player ကို လွှတ်ပေးရမယ် — မဟုတ်ရင် resource ပေါက်မယ်
        player.release()
    }
}
