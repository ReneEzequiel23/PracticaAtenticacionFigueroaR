package figueroa.rene.practicaautenticacionfigueroarene.presentation.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import figueroa.rene.practicaatenticacionfigueroar.ui.theme.Black
import figueroa.rene.practicaautenticacionfigueroarene.presentation.model.Artist

@Composable
fun HomeScreen( viewModel: HomeViewModel = HomeViewModel()) {
    val artists: State<List<Artist>> = viewModel.artist.collectAsState()
    Column(
        Modifier.fillMaxSize()
            .background(Black)
    ) {
        Text(
            "Popular Artist",
            color = White,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.padding(16.dp)
        )

        //val artists = emptyList<Artist>()

        LazyRow {
            items(artists.value) {
                ArtistItem(it)
            }
        }
    }
}

@Composable
fun ArtistItem(artist: Artist){
    Column(horizontalAlignment = Alignment.CenterHorizontally){
    AsyncImage(
        modifier = Modifier.size(60.dp).clip(CircleShape),
        model = artist.image,
        contentDescription = "imagen"

    )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = artist.name.orEmpty(), color = Color.White)
    }
}

@Preview
@Composable
fun ArtistItemPreview(){
    val artist = Artist(
        "name",
        "description",
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS70CqGaZ23V3UDmCeRSOz6CRKhL_6YL-bkXjdiYPnq_DJVnIirOPklhiIkATjZWl6LgN_aBkP-50KuCGvr6yDTgxfgFzhOBBKHf2KGGA&s=10",
        //emptyList()
    )
    ArtistItem(artist)
}



