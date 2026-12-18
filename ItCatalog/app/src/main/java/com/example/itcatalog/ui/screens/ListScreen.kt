package com.example.itcatalog.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.itcatalog.data.Specialty
import com.example.itcatalog.data.SpecialtyRepository
import com.example.itcatalog.ui.theme.ItCatalogTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onSpecialtyClick: (Int) -> Unit
) {
    val specialties = SpecialtyRepository.specialties

    val buttonText = if (isDarkTheme) {
        "Включить светлую тему"
    } else {
        "Включить тёмную тему"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Каталог ИТ-специальностей") }
            )
        },
        bottomBar = {
            BottomAppBar {
                Button(
                    onClick = onToggleTheme,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(buttonText)
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(specialties) { specialty ->
                SpecialtyCard(
                    specialty = specialty,
                    onClick = { onSpecialtyClick(specialty.id) }
                )
            }
        }
    }
}

@Composable
fun SpecialtyCard(
    specialty: Specialty,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = specialty.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Код: ${specialty.code}",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Главный экран")
@Composable
fun ListScreenPreview() {
    ItCatalogTheme(darkTheme = false, dynamicColor = false) {
        ListScreen(
            isDarkTheme = false,
            onToggleTheme = { },
            onSpecialtyClick = { }
        )
    }
}
