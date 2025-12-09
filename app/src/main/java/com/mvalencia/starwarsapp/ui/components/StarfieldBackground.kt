package com.mvalencia.starwarsapp.ui.components

import android.widget.VideoView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.utils.Constants

@Composable
fun StarfieldBackground(
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = { context ->
            val videoView = VideoView(context)

            val videoUri = "${Constants.ANDROID_RESOURCE_PREFIX}${context.packageName}/${R.raw.fondo_star_wars}".toUri()

            videoView.setVideoURI(videoUri)

            videoView.setOnPreparedListener { mp ->
                mp.isLooping = true
                mp.setVolume(Constants.VOLUME_OFF, Constants.VOLUME_OFF)
                videoView.start()

                videoView.post {
                    val videoWidth = mp.videoWidth.toFloat()
                    val videoHeight = mp.videoHeight.toFloat()
                    val viewWidth = videoView.width.toFloat()
                    val viewHeight = videoView.height.toFloat()

                    val scaleX = viewWidth / videoWidth
                    val scaleY = viewHeight / videoHeight
                    val baseScale = maxOf(scaleX, scaleY)

                    val finalScale = baseScale * Constants.EXTRA_ZOOM

                    videoView.scaleX = finalScale
                    videoView.scaleY = finalScale
                }
            }

            videoView
        },
        update = { videoView ->
            if (!videoView.isPlaying) videoView.start()
        }
    )
}
