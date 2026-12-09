package com.example.charactercatalog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.charactercatalog.ui.theme.*
import com.example.charactercatalog.ui.viewmodel.CatalogViewModel

@Composable
fun CharacterListScreen(viewModel: CatalogViewModel, onCharacterClick: (Int) -> Unit) {
    val items by viewModel.filteredCharacters.collectAsStateWithLifecycle(initialValue = emptyList())
    val favorites by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    Column(Modifier.fillMaxSize()) {
        Column(Modifier.padding(horizontal = 22.dp).padding(top = 20.dp, bottom = 10.dp)) {
            SectionLabel("Гид по мультивселенной")
            Spacer(Modifier.height(8.dp))
            Text("Все персонажи", style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.8).sp)
            Spacer(Modifier.height(4.dp))
            Text("Открой историю каждого героя", color = SubtleText)
            Spacer(Modifier.height(22.dp))
            OutlinedTextField(
                value = query,
                onValueChange = viewModel::updateQuery,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("Поиск по имени или виду") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Каталог", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                Text("${items.size} из ${viewModel.count}", color = SubtleText)
            }
        }
        if (items.isEmpty()) {
            EmptyState("Ничего не найдено", "Попробуй изменить поисковый запрос")
        } else {
            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 10.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(items, key = { it.id }) { character ->
                    CharacterCard(
                        character = character,
                        isFavorite = character.id in favorites,
                        onClick = { onCharacterClick(character.id) },
                        onFavoriteClick = { viewModel.toggleFavorite(character.id) }
                    )
                }
            }
        }
    }
}
