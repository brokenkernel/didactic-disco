package com.brokenkernel.introspection

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.brokenkernel.introspection.navigation.IntrospectionScaffold
import com.brokenkernel.introspection.ui.theme.IntrospectionTheme

public class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntrospectionTheme {
                IntrospectionScaffold()
            }
        }
    }
}
