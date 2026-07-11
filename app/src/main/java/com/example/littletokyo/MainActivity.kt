package com.example.littletokyo


import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.littletokyo.pages.GltfViewerScreen
import com.example.littletokyo.ui.theme.LittleTokyoTheme
import com.google.android.filament.utils.Utils

class MainActivity : ComponentActivity() {

    companion object {
        init { Utils.init() }
        private const val STATIC_MODEL_TAG = "use-static-model"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Keep screen on
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        // Get the static model flag from intent
        val useStaticModel = intent.getBooleanExtra(STATIC_MODEL_TAG, false)

        setContent {
            LittleTokyoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GltfViewerScreen(useStaticModel = useStaticModel)
                }
            }
        }
    }
}