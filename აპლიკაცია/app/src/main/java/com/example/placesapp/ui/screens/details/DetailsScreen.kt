package com.example.placesapp.ui.screens.details

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.placesapp.domain.model.Place
import com.example.placesapp.ui.state.UiState
import com.example.placesapp.ui.theme.BgLight
import com.example.placesapp.ui.theme.CardWhite
import com.example.placesapp.ui.theme.StarYellow
import com.example.placesapp.ui.theme.Terracotta
import com.example.placesapp.ui.theme.TextDark
import com.example.placesapp.ui.theme.TextGray

/**
 * DetailsScreen — Place Details ეკრანი.
 * იტვირთება placeId-ს მიხედვით (ნავიგაციის არგუმენტი / Bundle).
 */
@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(Modifier.fillMaxSize().background(BgLight)) {
        when (val state = uiState) {
            is UiState.Loading ->
                CircularProgressIndicator(
                    color = Terracotta,
                    modifier = Modifier.align(Alignment.Center)
                )
            is UiState.Error ->
                Text(
                    state.message, color = TextGray,
                    modifier = Modifier.align(Alignment.Center)
                )
            is UiState.Success ->
                DetailsContent(place = state.data, onBack = onBack)
        }
    }
}

@Composable
private fun DetailsContent(place: Place, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        // --- Hero image + back + favorite ---
        Box(Modifier.fillMaxWidth().height(320.dp)) {
            AsyncImage(
                model = place.imageUrl,
                contentDescription = place.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier.padding(16.dp).size(40.dp)
                    .clip(CircleShape).background(Color.White.copy(alpha = 0.85f))
                    .align(Alignment.TopStart)
                    .clickable { onBack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack, "Back",
                    tint = TextDark
                )
            }
            Box(
                modifier = Modifier.padding(16.dp).size(48.dp)
                    .clip(CircleShape).background(CardWhite)
                    .align(Alignment.BottomEnd),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Favorite, "Like", tint = Terracotta)
            }
        }

        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = Terracotta,
                    modifier = Modifier.size(16.dp))
                Text(" ${place.location}", fontSize = 13.sp, color = TextGray)
            }
            Spacer(Modifier.height(8.dp))
            Text(place.name, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Spacer(Modifier.height(12.dp))
            Text("\"${place.description}\"", fontSize = 14.sp, color = TextGray)
            Spacer(Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, null, tint = StarYellow,
                    modifier = Modifier.size(16.dp))
                Text(" ${place.rating}   ", fontWeight = FontWeight.SemiBold, color = TextDark)
                Text("Read Reviews", color = Terracotta, fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                Text(place.travelTime, fontSize = 12.sp, color = TextGray)
            }

            Spacer(Modifier.height(20.dp))
            Text("Services in ${place.name}", fontSize = 16.sp,
                fontWeight = FontWeight.Bold, color = TextDark)
            Spacer(Modifier.height(12.dp))
            ServiceRow(place)
        }

        Spacer(Modifier.weight(1f))
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Terracotta),
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth().padding(20.dp).height(54.dp)
        ) {
            Text("Get Directions", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ServiceRow(place: Place) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardWhite)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = place.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp))
        )
        Column(Modifier.padding(start = 12.dp).weight(1f)) {
            Text(place.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = Terracotta,
                    modifier = Modifier.size(12.dp))
                Text(place.location, fontSize = 11.sp, color = TextGray)
            }
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Terracotta.copy(alpha = 0.15f))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) { Text(place.category.label, fontSize = 11.sp, color = Terracotta) }
    }
}
