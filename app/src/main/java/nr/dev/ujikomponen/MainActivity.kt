package nr.dev.ujikomponen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import nr.dev.ujikomponen.ui.theme.UjiKomponenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UjiKomponenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Comps(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

val DodgerBlue = Color(30, 144, 255)
@Composable
fun Comps(modifier: Modifier) {
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Column(modifier) {
        Row(
            Modifier.fillMaxWidth()
                .background(DodgerBlue).padding(12.dp)
        ) {
            Text("Uji Komponen", color = Color.White)
        }
        Spacer(Modifier.height(20.dp))
        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    scope.launch {
                        loading = true
                        delay(3000)
                        loading = false
                    }
                },
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Load")
            }
            if(loading) CircularProgressIndicator()
        }
//        LazyColumn(Modifier.fillMaxWidth().padding(12.dp).scrollable()) { }
    }
}
