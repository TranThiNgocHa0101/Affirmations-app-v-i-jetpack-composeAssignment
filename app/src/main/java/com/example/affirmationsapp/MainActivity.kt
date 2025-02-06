package com.example.affirmationsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.affirmationsapp.model.Affirmation
import com.example.affirmationsapp.ui.theme.AffirmationsAppTheme
import com.example.affirmationsapp.data.Datasource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AffirmationsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AffirmationsList(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AffirmationsList(modifier: Modifier = Modifier) {
    val affirmations = Datasource().loadAffirmation()
    LazyColumn(
        modifier = modifier.fillMaxSize() // Đảm bảo danh sách chiếm toàn bộ màn hình
    ) {
        items(affirmations) { affirmation ->
            AffirmationCard(affirmation = affirmation)
        }
    }
}

@Composable
fun AffirmationCard(affirmation: Affirmation, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.padding(8.dp)) { // Thêm padding giữa các thẻ
        Image(
            painter = painterResource(id = affirmation.imageResourceId),
            contentDescription = stringResource(id = affirmation.stringResourceId),
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp), // Kích thước ảnh cố định nhưng không bị cắt
            contentScale = ContentScale.Fit // 👈 Giữ nguyên tỷ lệ ảnh
        )
        Text(
            text = stringResource(id = affirmation.stringResourceId),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

// 🔹 Preview danh sách đầy đủ
@Preview(showBackground = true)
@Composable
fun AffirmationsListPreview() {
    AffirmationsAppTheme {
        AffirmationsList()
    }
}
