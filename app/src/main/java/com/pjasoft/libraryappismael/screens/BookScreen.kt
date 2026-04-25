package com.pjasoft.libraryappismael.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.pjasoft.libraryappismael.components.Header
import com.pjasoft.libraryappismael.books
import com.pjasoft.libraryappismael.components.PopularBook
import com.pjasoft.libraryappismael.ui.theme.LibraryAppTheme

@Composable
fun BookScreen (
    innerPadding: PaddingValues,
    navController: NavController
){
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        item {
            Header(
                innerPadding = innerPadding
            )
        }

        item {
            Text(
                text = "Libros populares"
            )
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
            ) {
                items(books) { index ->
                    PopularBook(
                        book = index,
                        navController = navController

                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun BookScreenPreview(){
    LibraryAppTheme {
        BookScreen(
            innerPadding = PaddingValues(15.dp),
            navController = rememberNavController()
        )
    }
}
