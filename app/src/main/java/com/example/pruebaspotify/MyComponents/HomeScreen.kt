package com.example.pruebaspotify

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pruebaspotify.MyComponents.ButtomComponent
import com.example.pruebaspotify.MyComponents.CustomBlockInform

// ---- MODELOS ----
data class GridItem(val img: Int, val title: String)
data class CardItem(val img: Int, val title: String, val subtitle: String? = null)

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Scaffold(
            topBar = { TopBar() },
            bottomBar = { BottomBar() }
        ) { innerPadding ->
            ContentList(
                quickItems = sampleQuickGrid(),
                madeForYou = sampleCarousel("Mix diario"),
                keepListening = sampleCarousel("Seguir escuchando"),
                trending = sampleCarousel("Tendencias"),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Inicio",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(24.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.n1),
                    contentDescription = "Notificaciones",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Box(modifier = Modifier.size(24.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.n2),
                    contentDescription = "Perfil",
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun ContentList(
    quickItems: List<GridItem>,
    madeForYou: List<CardItem>,
    keepListening: List<CardItem>,
    trending: List<CardItem>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(bottom = 12.dp)
    ) {
        item {
            SectionTitle("Accesos rápidos")
            QuickGrid(quickItems)
        }
        item {
            SectionTitle("Hecho para ti")
            CarouselRow(madeForYou)
        }
        item {
            SectionTitle("Seguir escuchando")
            CarouselRow(keepListening)
        }
        item {
            SectionTitle("Tendencias")
            CarouselRow(trending)
        }
        item {
            Spacer(modifier = Modifier.height(12.dp))
            MiniPlayer()
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
    )
}

@Composable
fun QuickGrid(items: List<GridItem>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 0.dp, max = 240.dp)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        userScrollEnabled = false
    ) {
        items(items) { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomBlockInform(
                    imgReference = item.img,
                    textInfo = item.title,
                    fontText = 10
                ) { 0 }
            }
        }
    }
}

@Composable
fun CarouselRow(items: List<CardItem>) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items.size) { index ->
            val it = items[index]
            Column(modifier = Modifier.width(140.dp)) {
                Box(
                    modifier = Modifier
                        .height(140.dp)
                        .fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(id = it.img),
                        contentDescription = it.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = it.title,
                    maxLines = 1,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                it.subtitle?.let { sub ->
                    Text(
                        text = sub,
                        maxLines = 1,
                        fontSize = 12.sp,
                        modifier = Modifier.alpha(0.75f)
                    )
                }
            }
        }
    }
}

@Composable
fun MiniPlayer() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(48.dp)) {
            Image(
                painter = painterResource(id = R.drawable.n1),
                contentDescription = "Carátula",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("Canción de ejemplo", maxLines = 1, fontWeight = FontWeight.SemiBold)
            Text("Artista • Álbum", maxLines = 1, fontSize = 12.sp, modifier = Modifier.alpha(0.8f))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Box(modifier = Modifier.size(28.dp)) {
            Image(
                painter = painterResource(id = R.drawable.p3),
                contentDescription = "Play/Pausa",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    Divider(modifier = Modifier.padding(top = 8.dp))
}

@Composable
fun BottomBar() {
    Column {
        Divider()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ButtomComponent(R.drawable.p1, "Inicio", fontText = 8) { 0 }
            ButtomComponent(R.drawable.p2, "Buscar", fontText = 8) { 0 }
            ButtomComponent(R.drawable.p3, "Biblioteca", fontText = 8) { 0 }
            ButtomComponent(R.drawable.p4, "Premium", fontText = 8) { 0 }
        }
    }
}

// ---- DATA DEMO ----
private fun sampleQuickGrid() = listOf(
    GridItem(R.drawable.n1, "Tus mezclas"),
    GridItem(R.drawable.n2, "Escuchados"),
    GridItem(R.drawable.n1, "Favoritos"),
    GridItem(R.drawable.n2, "Descubrir")
)

private fun sampleCarousel(prefix: String) = listOf(
    CardItem(R.drawable.n1, "$prefix 1", "Playlist"),
    CardItem(R.drawable.n2, "$prefix 2", "Álbum"),
    CardItem(R.drawable.n1, "$prefix 3", "Artista"),
    CardItem(R.drawable.n2, "$prefix 4", "Podcast")
)

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    com.example.pruebaspotify.ui.theme.PruebaSpotifyTheme {
        HomeScreen()
    }
}
