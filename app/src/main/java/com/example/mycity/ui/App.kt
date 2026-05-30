package com.example.mycity.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.R
import com.example.mycity.data.Layout
import com.example.mycity.data.Screen
import com.example.mycity.ui.layouts.Single
import com.example.mycity.ui.layouts.Split

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(widthSize: WindowWidthSizeClass, modifier: Modifier = Modifier) {
    val viewModel: ViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val layout: Layout = when (widthSize) {
        WindowWidthSizeClass.Expanded -> Layout.SPLIT
        else -> Layout.SINGLE
    }
    val showBackButton = when (layout) {
        Layout.SINGLE -> uiState.currentScreen != Screen.CITIES
        Layout.SPLIT -> uiState.currentScreen == Screen.RECOMMENDATION_DETAIL
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        stringResource(R.string.app_name),
                        style = MaterialTheme.typography.displayMedium
                    )
                },
                navigationIcon = {
                    if (showBackButton) {
                        IconButton(onClick = { viewModel.navigateBack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        when (layout) {
            Layout.SINGLE -> Single(
                viewModel = viewModel,
                modifier = modifier.padding(innerPadding)
            )

            Layout.SPLIT -> Split(
                viewModel = viewModel,
                modifier = modifier.padding(innerPadding)
            )
        }
    }
}
