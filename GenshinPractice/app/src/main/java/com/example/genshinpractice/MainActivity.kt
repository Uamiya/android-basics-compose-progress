package com.example.genshinpractice


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.genshinpractice.data.Character
import com.example.genshinpractice.data.characters
import com.example.genshinpractice.ui.theme.GenshinPracticeTheme
import com.example.genshinpractice.utils.ContentType

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GenshinPracticeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val windowSize = calculateWindowSizeClass(this)
                    GenshinApp(windowSize = windowSize.widthSizeClass)
                }
            }
        }
    }
}

@Composable
fun GenshinApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    // Индекс выбранного персонажа. Null = ничего не выбрано (показываем список).
    // RememberSaveable сохраняет выбор при повороте экрана.
    var selectedIndex by rememberSaveable { mutableStateOf<Int?>(null) }

    val contentType = when (windowSize) {
        WindowWidthSizeClass.Expanded -> ContentType.LIST_AND_DETAIL
        else -> ContentType.LIST_ONLY
    }

    Scaffold(
        topBar = {
            GenshinAppBar(
                title = if (contentType == ContentType.LIST_ONLY && selectedIndex != null) {
                    stringResource(characters[selectedIndex!!].name)
                } else {
                    stringResource(R.string.app_name)
                },
                canNavigateBack = contentType == ContentType.LIST_ONLY && selectedIndex != null,
                onBack = { selectedIndex = null }
            )
        }
    ) { padding ->
        if (contentType == ContentType.LIST_AND_DETAIL) {
            CharacterListAndDetail(
                selectedIndex = selectedIndex,
                onCharacterClick = { index -> selectedIndex = index },
                modifier = Modifier.padding(padding)
            )
        } else {
            if (selectedIndex == null) {
                CharacterList(
                    onCharacterClick = { index -> selectedIndex = index },
                    modifier = Modifier.padding(padding)
                )
            } else {
                CharacterDetail(
                    character = characters[selectedIndex!!],
                    onBackPressed = { selectedIndex = null },
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenshinAppBar(
    title: String,
    canNavigateBack: Boolean,
    onBack: () -> Unit
) {
    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    )
}

@Composable
fun CharacterList(
    onCharacterClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(characters) { index, character ->
            CharacterListItem(
                character = character,
                onClick = { onCharacterClick(index) }
            )
        }
    }
}

@Composable
fun CharacterListItem(
    character: Character,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(character.imageResourceId),
                contentDescription = null,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    text = stringResource(character.name),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = stringResource(character.element),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CharacterDetail(
    character: Character,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
    isFullScreen: Boolean = true
) {
    // Перехватываем системную кнопку "Назад"
    BackHandler { onBackPressed() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        if (isFullScreen) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBackPressed) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Text("Back to list", fontSize = 16.sp)
            }
            Spacer(Modifier.height(16.dp))
        }

        Image(
            painter = painterResource(character.imageResourceId),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(character.name),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(character.element),
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = character.description,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    }
}

@Composable
fun CharacterListAndDetail(
    selectedIndex: Int?,
    onCharacterClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // По умолчанию на планшете показываем первого персонажа, если ничего не выбрано
    val characterToShow = characters[selectedIndex ?: 0]
    val context = LocalContext.current

    Row(modifier = modifier.fillMaxSize()) {
        CharacterList(
            onCharacterClick = onCharacterClick,
            modifier = Modifier.weight(1f)
        )
        VerticalDivider()
        CharacterDetail(
            character = characterToShow,
            // На широком экране кнопка "Назад" внутри деталей не нужна,
            // а системный Back должен закрыть приложение
            onBackPressed = { (context as? android.app.Activity)?.finish() },
            modifier = Modifier.weight(1f),
            isFullScreen = false
        )
    }
}

// Превью для разных размеров экрана (как требует курс)
@Preview(showBackground = true, widthDp = 350)
@Composable
fun CompactPreview() {
    GenshinPracticeTheme {
        GenshinApp(windowSize = WindowWidthSizeClass.Compact)
    }
}

@Preview(showBackground = true, widthDp = 700)
@Composable
fun MediumPreview() {
    GenshinPracticeTheme {
        GenshinApp(windowSize = WindowWidthSizeClass.Medium)
    }
}

@Preview(showBackground = true, widthDp = 1000)
@Composable
fun ExpandedPreview() {
    GenshinPracticeTheme {
        GenshinApp(windowSize = WindowWidthSizeClass.Expanded)
    }
}

@Preview(showBackground = true, widthDp = 1000)
@Composable
fun ListAndDetailPreview() {
    GenshinPracticeTheme {
        CharacterListAndDetail(
            selectedIndex = 1,
            onCharacterClick = {}
        )
    }
}