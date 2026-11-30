package com.brokenkernel.didacticdisco.recorder.impl.presentation.view

import android.Manifest
import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.brokenkernel.didacticdisco.recorder.impl.R
import com.brokenkernel.didacticdisco.recorder.impl.presentation.viewmodel.RecorderTabViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import java.io.FileOutputStream

private fun createRecorder(context: Context): MediaRecorder {
    val recorder =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        } else {
            @Suppress("DEPRECATION")
            MediaRecorder()
        }
    return recorder
}

@OptIn(ExperimentalPermissionsApi::class)
@Composable
internal fun RecorderTab(viewmodel: RecorderTabViewModel = viewModel()) {
    val audioRecordPermissionState =
        rememberPermissionState(
            Manifest.permission.RECORD_AUDIO,
        )
    var errors by remember {
        mutableStateOf("")
    }
    val context = LocalContext.current
    val recorder = createRecorder(context)
    recorder.setOnErrorListener { recorder, what, extra ->
        errors += "$recorder // $what // $extra"
    }
    val outputFile = viewmodel.createOrGetTempFile(context)
    val fos = FileOutputStream(outputFile)
    var isRecording by remember { mutableStateOf(false) }
    Column {
        when {
            !audioRecordPermissionState.status.isGranted -> {
                Button(
                    onClick = {
                        audioRecordPermissionState.launchPermissionRequest()
                    },
                ) {
                    Text(stringResource(R.string.request_permission_to_record))
                }
            }

            isRecording -> {
                Button(
                    onClick = {
                        recorder.apply {
                            pause()
                            stop()
                            reset()
                            fos.close()
                            isRecording = false
                        }
                    },
                ) {
                    Text(stringResource(R.string.stop_recording))
                }
            }

            !isRecording -> {
                Button(
                    onClick = {
                        recorder.apply {
                            setAudioSource(MediaRecorder.AudioSource.MIC)
                            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                            setOutputFile(fos.fd)
                            try {
                                prepare()
                            } catch (e: Exception) {
                                errors += "${e.stackTraceToString()}"
                            }
                            start()
                            isRecording = true
                        }
                    },
                ) {
                    Text(stringResource(R.string.record))
                }
            }
        }

        Button(
            onClick = {},
        ) {
            Text(stringResource(R.string.play))
        }
        HorizontalDivider()
        Card {
            Text("File")
            Text(text = outputFile.toString())
        }
        Card(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Text(text = errors)
        }
    }
}
