package com.example.mycity.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mycity.data.City
import com.example.mycity.ui.ViewModel

@Composable
fun CitiesList(cities: List<City>, viewModel: ViewModel, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(cities) { city ->
            CityItem(city = city, onClick = { viewModel.selectCity(it) })
        }
    }
}

@Composable
fun CityItem(city: City, onClick: (City) -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier, onClick = { onClick(city) }) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(city.nameRes), style = MaterialTheme.typography.displayMedium)

            Image(
                painter = painterResource(city.imageRes),
                contentDescription = stringResource(city.nameRes),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            )
        }
    }
}
