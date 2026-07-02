package com.example.placesapp.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.placesapp.domain.model.Place
import com.example.placesapp.domain.model.PlaceCategory
import com.example.placesapp.ui.components.CategoryChip
import com.example.placesapp.ui.components.PlaceLargeCard
import com.example.placesapp.ui.components.PlaceRowCard
import com.example.placesapp.ui.state.UiState
import com.example.placesapp.ui.theme.BgLight
import com.example.placesapp.ui.theme.CardWhite
import com.example.placesapp.ui.theme.Terracotta
import com.example.placesapp.ui.theme.TextDark
import com.example.placesapp.ui.theme.TextGray

/**
 * HomeScreen — მთავარი ეკრანი ბოთომ-ნავიგაციით (bottom sheet/nav bar).
 * იყენებს:
 *  - LazyRow — კატეგორიის ჩიპებისთვის და Discover ბარათებისთვის
 *  - LazyHorizontalGrid — "People Liked" ბლოკისთვის (ორ რიგად)
 *  - LazyColumn — მთელი გვerdis სქროლისთვის
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onPlaceClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableIntStateOf(0) }

    // Context — ერთჯერადი ივენთების (offline) Toast-ად საჩვენებლად
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.events.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        containerColor = BgLight,
        bottomBar = {
            NavigationBar(containerColor = CardWhite) {
                val items = listOf(
                    Icons.Default.Home to "Home",
                    Icons.Default.Favorite to "Liked",
                    Icons.Default.Notifications to "Alerts",
                    Icons.Default.Person to "Profile"
                )
                items.forEachIndexed { index, (icon, label) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = 10.sp) }
                    )
                }
            }
        }
    ) { padding ->
        when (val state = uiState) {
            is UiState.Loading -> LoadingView(Modifier.padding(padding))
            is UiState.Error -> ErrorView(state.message, Modifier.padding(padding)) {
                viewModel.refresh()
            }
            is UiState.Success -> HomeContent(
                places = state.data,
                selectedCategory = selectedCategory,
                onSelectCategory = viewModel::selectCategory,
                onPlaceClick = onPlaceClick,
                contentPadding = padding
            )
        }
    }
}

@Composable
private fun HomeContent(
    places: List<Place>,
    selectedCategory: PlaceCategory,
    onSelectCategory: (PlaceCategory) -> Unit,
    onPlaceClick: (Int) -> Unit,
    contentPadding: PaddingValues
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- Header (Howdy + location) ---
        item {
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("Howdy 👋 Alex!", fontSize = 20.sp,
                        fontWeight = FontWeight.Bold, color = TextDark)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = Terracotta,
                            modifier = Modifier.size(14.dp))
                        Text("Sant Paulo, Milan, Italy",
                            fontSize = 12.sp, color = TextGray)
                    }
                }
                Box(
                    modifier = Modifier.size(44.dp)
                        .clip(CircleShape).background(Terracotta),
                    contentAlignment = Alignment.Center
                ) { Text("A", color = androidx.compose.ui.graphics.Color.White,
                    fontWeight = FontWeight.Bold) }
            }
        }

        // --- Search bar ---
        item {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(CardWhite)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, null, tint = TextGray)
                Text("  Start searching here...", color = TextGray, fontSize = 14.sp)
            }
        }

        // --- Discover Places title ---
        item {
            Text("Discover Places", fontSize = 18.sp,
                fontWeight = FontWeight.Bold, color = TextDark)
        }

        // --- Category chips (LazyRow + Enum) ---
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(PlaceCategory.entries.toList()) { category ->
                    CategoryChip(
                        category = category,
                        selected = category == selectedCategory,
                        onClick = { onSelectCategory(category) }
                    )
                }
            }
        }

        // --- Discover large cards (LazyRow) ---
        item {
            if (places.isEmpty()) {
                Text("No places in this category", color = TextGray, fontSize = 13.sp)
            } else {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(places) { place ->
                        PlaceLargeCard(place = place, onClick = { onPlaceClick(place.id) })
                    }
                }
            }
        }

        // --- People Liked title ---
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("People Liked", fontSize = 18.sp,
                    fontWeight = FontWeight.Bold, color = TextDark)
                Text("View all →", fontSize = 13.sp, color = Terracotta)
            }
        }

        // --- People Liked (LazyHorizontalGrid — ორ რიგად) ---
        if (places.isNotEmpty()) {
            item {
                LazyHorizontalGrid(
                    rows = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxWidth().height(160.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    gridItems(places) { place ->
                        Box(modifier = Modifier.width(260.dp)) {
                            PlaceRowCard(place = place, onClick = { onPlaceClick(place.id) })
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun LoadingView(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Terracotta)
    }
}

@Composable
private fun ErrorView(message: String, modifier: Modifier = Modifier, onRetry: () -> Unit) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(message, color = TextGray)
            Spacer(Modifier.height(12.dp))
            Text("Tap to retry", color = Terracotta,
                modifier = Modifier.clip(RoundedCornerShape(8.dp))
                    .background(Terracotta.copy(alpha = 0.12f))
                    .clickable { onRetry() }
                    .padding(horizontal = 16.dp, vertical = 8.dp))
        }
    }
}
