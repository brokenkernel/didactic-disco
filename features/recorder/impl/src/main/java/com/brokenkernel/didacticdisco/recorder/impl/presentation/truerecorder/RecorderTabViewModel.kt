package com.brokenkernel.didacticdisco.recorder.impl.presentation.truerecorder

import android.content.Context
import androidx.lifecycle.ViewModel
import java.io.File

internal class RecorderTabViewModel : ViewModel() {
    private var tempfile: File? = null

    internal fun createOrGetTempFile(context: Context): File {
        val nonNullTempFile = tempfile
        if (nonNullTempFile == null) {
            val cacheDir: File? = context.cacheDir
            val result: File =
                File.createTempFile("recorder", ".mp4", cacheDir)
            tempfile = result
            return result
        }
        return nonNullTempFile
    }
}
