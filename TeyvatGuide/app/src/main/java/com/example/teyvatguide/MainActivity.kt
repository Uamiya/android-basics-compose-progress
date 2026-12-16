package com.example.teyvatguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.teyvatguide.ui.theme.TeyvatGuideTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TeyvatGuideTheme {
                val windowSize = calculateWindowSizeClass(this)
                TeyvatApp(windowSize = windowSize.widthSizeClass)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeyvatApp(
    windowSize: WindowWidthSizeClass,
    viewModel: TeyvatViewModel = viewModel()
) {
    val isExpanded = windowSize == WindowWidthSizeClass.Expanded
    val selectedRegion = allRegions.find { it.id == viewModel.selectedRegionId }
    val selectedLocation = selectedRegion?.locations?.find { it.id == viewModel.selectedLocationId }

    // Определяем заголовок и кнопку "Назад"
    val title = when {
        selectedLocation != null -> selectedLocation.name
        selectedRegion != null -> selectedRegion.name
        else -> "Teyvat"
    }
    val canGoBack = (selectedRegion != null || selectedLocation != null)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title, style = MaterialTheme.typography.displayMedium) },
                navigationIcon = {
                    if (canGoBack) {
                        IconButton(onClick = {
                            if (selectedLocation != null) viewModel.clearLocation()
                            else viewModel.clearSelection()
                        }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        // АДАПТИВНЫЙ МАКЕТ
        if (isExpanded) {
            Row(modifier = Modifier.padding(padding).fillMaxSize()) {
                // Левая панель: Регионы ИЛИ Локации
                Box(modifier = Modifier.weight(1f)) {
                    if (selectedRegion == null) {
                        RegionsList(onRegionClick = { viewModel.selectRegion(it.id) })
                    } else {
                        LocationsList(
                            region = selectedRegion,
                            onLocationClick = { viewModel.selectLocation(it.id) }
                        )
                    }
                }
                // Правая панель: Детали локации (или подсказка)
                Box(modifier = Modifier.weight(1.5f)) {
                    if (selectedLocation != null) {
                        LocationDetails(location = selectedLocation, regionName = selectedRegion.name)
                    } else {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Выбери локацию слева", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        } else {
            // Компактный экран (телефон): по очереди
            Box(modifier = Modifier.padding(padding)) {
                when {
                    selectedRegion == null -> RegionsList(onRegionClick = { viewModel.selectRegion(it.id) })
                    selectedLocation == null -> LocationsList(
                        region = selectedRegion,
                        onLocationClick = { viewModel.selectLocation(it.id) }
                    )
                    else -> LocationDetails(location = selectedLocation, regionName = selectedRegion.name)
                }
            }
        }
    }
}

@Composable
fun RegionsList(onRegionClick: (Region) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("9 nations of Teyvat", style = MaterialTheme.typography.displayLarge, modifier = Modifier.padding(bottom = 8.dp))
        }
        items(allRegions) { region ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onRegionClick(region) },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                ) {
                    Image(
                        painter = painterResource(region.backgroundRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Затемнение для читаемости
                    Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))
                    Text(
                        text = region.name,
                        style = MaterialTheme.typography.displayMedium,
                        color = Color.White,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}

@Composable
fun LocationsList(region: Region, onLocationClick: (Location) -> Unit) {
    // Фон региона сзади списка
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(region.backgroundRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        // Полупрозрачный градиент, чтобы текст читался
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.6f),
                            Color.Black.copy(alpha = 0.85f)
                        )
                    )
                )
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Locations of: ${region.name}",
                    style = MaterialTheme.typography.displayLarge,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(region.locations) { loc ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onLocationClick(loc) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = loc.name, style = MaterialTheme.typography.titleLarge)
                        Text(text = loc.id, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

@Composable
fun LocationDetails(location: Location, regionName: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(location.imageRes),
            contentDescription = location.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(RoundedCornerShape(16.dp))
        )
        Spacer(Modifier.height(16.dp))
        Text(text = location.name, style = MaterialTheme.typography.displayMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Region: $regionName",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = location.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}