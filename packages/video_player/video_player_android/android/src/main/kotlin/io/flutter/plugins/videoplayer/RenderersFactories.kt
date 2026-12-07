// Copyright 2013 The Flutter Authors
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.
package io.flutter.plugins.videoplayer

import android.content.Context
import androidx.annotation.OptIn
import androidx.annotation.VisibleForTesting
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultRenderersFactory

/** Creates the renderers of a player with the Android renderer settings of its [VideoPlayerOptions]. */
@OptIn(UnstableApi::class)
internal object RenderersFactories {
  @JvmStatic
  fun create(context: Context, options: VideoPlayerOptions): DefaultRenderersFactory {
    val renderersFactory = DefaultRenderersFactory(context)
    configure(renderersFactory, options)
    return renderersFactory
  }

  @VisibleForTesting
  @JvmStatic
  fun configure(renderersFactory: DefaultRenderersFactory, options: VideoPlayerOptions) {
    renderersFactory.setEnableDecoderFallback(options.enableDecoderFallback)
    if (options.disableMediaCodecAsyncQueueing) {
      renderersFactory.forceDisableMediaCodecAsynchronousQueueing()
    }
  }
}
