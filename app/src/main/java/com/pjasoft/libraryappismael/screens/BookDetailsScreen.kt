package com.pjasoft.libraryappismael.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pjasoft.libraryappismael.books
import com.pjasoft.libraryappismael.ui.theme.LibraryAppTheme

@Composable
fun BookDatailScren(
    id : Int
){
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    //voy a emular que hago una peticion a una API / DB
    //MUY IMPORTANTE ¡¡
    val book = books.firstOrNull{b -> b.id == id }

    if (book == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        Surface(
            color = colors.primary,
            shape = RoundedCornerShape(bottomStart = 60.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 80.dp, bottom = 60.dp)
            ) {
                Card(
                    elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .width(200.dp)
                        .height(300.dp)
                        .padding(bottom = 10.dp)

                ) {
                    AsyncImage(
                        model = book.image,
                        contentDescription = book.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                    )
                }




                Text(
                    text = book.title,
                    style = typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.onPrimary
                )
                Text(
                    text = book.author,
                    style = typography.titleMedium,
                    color = colors.onPrimary
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun BookDatailScrenPreview() {
    LibraryAppTheme() {
        BookDatailScren(id = 1)
    }
}