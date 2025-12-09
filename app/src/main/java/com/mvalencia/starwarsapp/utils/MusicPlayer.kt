package com.mvalencia.starwarsapp.utils

import android.content.Context
import android.media.MediaPlayer
import com.mvalencia.starwarsapp.R

object MusicPlayer {

    private var mediaPlayer: MediaPlayer? = null

    fun start(context: Context) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context.applicationContext, R.raw.star_wars_song).apply {
                isLooping = true
                setVolume(1.0f, 1.0f)
                start()
            }
        } else {
            if (mediaPlayer?.isPlaying == false) {
                mediaPlayer?.start()
            }
        }
    }

    fun pause() {
        mediaPlayer?.takeIf { it.isPlaying }?.pause()
    }

    fun resume() {
        mediaPlayer?.takeIf { !it.isPlaying }?.start()
    }

    fun stop() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}