package com.example.sample_project_jetpack_compose.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.sample_project_jetpack_compose.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileRoute(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var cityDraft by remember(uiState.cityLabel) { mutableStateOf(uiState.cityLabel) }

    ProfileScreen(
        modifier = modifier,
        uiState = uiState,
        cityDraft = cityDraft,
        onCityDraftChange = { cityDraft = it },
        onSaveCity = { viewModel.saveCityLabel(cityDraft) },
        onUseCelsiusChange = viewModel::setUseCelsius,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    cityDraft: String,
    onCityDraftChange: (String) -> Unit,
    onSaveCity: () -> Unit,
    onUseCelsiusChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = { Text(text = stringResource(id = R.string.profile_title)) })
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(24.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(id = R.string.profile_weather_icon_heading),
                style = MaterialTheme.typography.titleMedium,
            )

            val iconCode = uiState.weatherIconCode ?: "10d"
            AsyncImage(
                model = "https://openweathermap.org/img/wn/$iconCode@2x.png",
                contentDescription = stringResource(id = R.string.cd_weather_icon),
                modifier = Modifier
                    .size(96.dp)
                    .align(Alignment.CenterHorizontally),
                contentScale = ContentScale.Fit,
            )

            Text(
                text = stringResource(id = R.string.profile_city_heading),
                style = MaterialTheme.typography.titleMedium,
            )

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = cityDraft,
                onValueChange = onCityDraftChange,
                label = { Text(text = stringResource(id = R.string.profile_city_label)) },
                singleLine = true,
            )

            Button(
                onClick = onSaveCity,
                modifier = Modifier.align(Alignment.End),
            ) {
                Text(text = stringResource(id = R.string.profile_save_city))
            }

            Spacer(modifier = Modifier.height(8.dp))

            RowSwitch(
                title = stringResource(id = R.string.profile_use_celsius),
                checked = uiState.useCelsius,
                onCheckedChange = onUseCelsiusChange,
            )
        }
    }
}

@Composable
private fun RowSwitch(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}
