package com.rohitkhandelwal.dynamicuianalyzer

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.rohitkhandelwal.dynamicuianalyzer.data.parser.JsonScreenParser
import com.rohitkhandelwal.dynamicuianalyzer.data.repository.AssetScreenRepository
import com.rohitkhandelwal.dynamicuianalyzer.ui.screens.ViewerScreen
import com.rohitkhandelwal.dynamicuianalyzer.ui.screens.ViewerViewModel
import com.rohitkhandelwal.dynamicuianalyzer.ui.theme.DynamicUIAnalyzerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = AssetScreenRepository(
            context = applicationContext,
            parser = JsonScreenParser()
        )

        val viewModel = ViewerViewModel(
            screenRepository = repository
        )

        setContent {
            DynamicUIAnalyzerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ViewerScreen(
                        uiState = viewModel.uiState,
                        viewModel = viewModel,
                        showToast = { message ->
                            Toast.makeText(
                                applicationContext,
                                message,
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
