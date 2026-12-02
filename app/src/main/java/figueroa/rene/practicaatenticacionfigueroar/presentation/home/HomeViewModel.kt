package figueroa.rene.practicaautenticacionfigueroarene.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import figueroa.rene.practicaautenticacionfigueroarene.presentation.model.Artist
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class HomeViewModel: ViewModel()  {
    private var db: FirebaseFirestore = Firebase.firestore
    private val _artist = MutableStateFlow<List<Artist>>(emptyList())
    val artist: StateFlow<List<Artist>> = _artist

    init {
        //repeat(20){
         //   loadData()
       // }
        getArtists()
    }

    private fun getArtists() {
        viewModelScope.launch {
            val result: List<Artist> = withContext(Dispatchers.IO) {
                getAllArtists()
            }
            _artist.value = result
        }
    }

    private suspend fun getAllArtists(): List<Artist> {
        return try {
            db.collection("artists").get().
            await().
            documents.
            mapNotNull { snapshot ->
                snapshot.toObject(Artist::class.java)
            }
        } catch (e: Exception) {
            Log.i("aris", e.toString())
            emptyList()
        }
    }

        private fun loadData() {
        val random = (1..10000).random()
        val artist = Artist(
            name = "Random $random",
            description = "Descripción random número $random",
            image = "https://upload.wikimedia.org/wikipedia/commons/0/0b/Jiminy_Cricket_%28cropped%29.png?utm_source=es.wikipedia.org&utm_campaign=index&utm_content=original"
        )
        db.collection("artists").add(artist)
    }
}

