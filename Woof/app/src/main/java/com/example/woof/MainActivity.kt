package com.example.woof

import com.example.woof.R
import androidx.compose.ui.semantics.semantics
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.woof.data.Character
import com.example.woof.data.characters
import com.example.woof.ui.theme.WoofTheme
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WoofTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    WoofApp()
                }
            }
        }
    }
}

@Composable
fun WoofApp() {
    // 1. Создаем состояние для списка
    val listState = rememberLazyListState()

    // Scaffold - это каркас экрана, куда мы вставляем TopAppBar
    Scaffold(
        topBar = {
            WoofTopAppBar()
        }
    ) { it ->
        // Список персонажей
        LazyColumn(
            state = listState, // 2. Привязываем состояние к списку
            contentPadding = it
        ) {
            // 3. Используем itemsIndexed, чтобы получить index каждого элемента
            itemsIndexed(characters) { index, character ->
                CharacterItem(
                    character = character,
                    index = index,          // Передаем индекс
                    listState = listState,  // Передаем состояние списка
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}


@Composable
fun CharacterItem(
    character: Character,
    index: Int,
    listState: LazyListState,
    modifier: Modifier = Modifier
)
    {
        // Состояние: открыта карточка или нет
        var expanded by remember { mutableStateOf(false) }

        // Создаем scope для запуска анимации
        val scope = rememberCoroutineScope()

        // Анимация изменения цвета фона при раскрытии
        val bgColor by animateColorAsState(
            targetValue = if (expanded) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.primaryContainer,
            label = "bgColor"
        )

        // Анимация цвета текста (чтобы он всегда был контрастным)
        val textColor by animateColorAsState(
            targetValue = if (expanded) MaterialTheme.colorScheme.onSecondaryContainer
            else MaterialTheme.colorScheme.onPrimaryContainer,
            label = "textColor"
        )

        Card(modifier = modifier) {
            Column(
                modifier = Modifier
                    .semantics(mergeDescendants = true) {}
                    // mergeDescendants = true говорит: "Объедини всех потомков в один элемент для TalkBack"
                    .animateContentSize(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    )
                    .background(bgColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CharacterIcon(character.imageResourceId)
                    CharacterInformation(character.name, character.element)
                    Spacer(modifier = Modifier.weight(1f))

                    CharacterItemButton(
                        expanded = expanded,
                        onClick = {
                            expanded = !expanded

                            // ЛОГИКА АВТО-СКРОЛЛА:
                            if (expanded) {
                                scope.launch {
                                    // Ждем 400 миллисекунд, чтобы анимация раскрытия (animateContentSize) полностью завершилась
                                    // Если скроллить раньше, мы замерим старую (маленькую) высоту карточки
                                    delay(250.milliseconds)

                                    // Находим нашу карточку в списке по её индексу
                                    val itemInfo = listState.layoutInfo.visibleItemsInfo.find { it.index == index }

                                    if (itemInfo != null) {
                                        // Считаем, где заканчивается наша карточка и где заканчивается экран
                                        val itemBottom = itemInfo.offset + itemInfo.size
                                        val viewportBottom = listState.layoutInfo.viewportEndOffset

                                        // Если карточка вылезла за нижний край экрана
                                        if (itemBottom > viewportBottom) {
                                            // Узнаем высоту самого экрана
                                            val viewportHeight = listState.layoutInfo.viewportSize.height

                                            if (itemInfo.size > viewportHeight) {
                                                // СЦЕНАРИЙ 1: Карточка огромная (длиннее экрана).
                                                // Скроллим так, чтобы верх карточки прижался к верху экрана.
                                                listState.animateScrollToItem(index)
                                            } else {
                                                // СЦЕНАРИЙ 2: Карточка помещается на экран, но ее низ скрыт.
                                                // Скроллим ровно на ту разницу, чтобы показать низ карточки.
                                                val scrollDelta = (itemBottom - viewportBottom).toFloat()
                                                listState.animateScrollBy(scrollDelta)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    )
                }

                if (expanded) {
                    CharacterAbout(
                        description = character.description,
                        textColor = textColor,
                        modifier = Modifier.padding(
                            start = 16.dp,
                            top = 8.dp,
                            end = 16.dp,
                            bottom = 16.dp
                        )
                    )
                }
            }
        }
    }

@Composable
private fun CharacterItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(
            // Меняем стрелочку вверх/вниз в зависимости от состояния
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,

            // Меняем описание в зависимости от того, открыта карточка или нет
            contentDescription = stringResource(
                if (expanded) R.string.collapse_button else R.string.expand_button
            ),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
private fun CharacterAbout(
    description: String,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "About",
            style = MaterialTheme.typography.labelSmall,
            color = textColor
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge,
            color = textColor,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
@Composable
fun CharacterIcon(
    @DrawableRes characterIcon: Int,
    modifier: Modifier = Modifier
) {
    Image(
        modifier = modifier
            .size(64.dp) // Задаем общий размер
            .clip(CircleShape) // Или MaterialTheme.shapes.small (т.к. мы поменяли его на CircleShape)
            .padding(2.dp), // Отступ делаем ПОСЛЕ обрезки (картинка станет чуть меньше внутри)
        contentScale = ContentScale.Crop,
        painter = painterResource(characterIcon),
        contentDescription = null
    )
}

@Composable
fun CharacterInformation(
    @StringRes characterName: Int,
    @StringRes characterElement: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(characterName),
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(start = 10.dp)
        )
        Text(
            text = stringResource(characterElement),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 10.dp)
        )
    }
}

//@OptIn(ExperimentalMaterial3Api::class)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WoofTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Логотип Genshin
                Image(
                    modifier = Modifier
                        .size(64.dp)
                        .padding(8.dp),
                    painter = painterResource(R.drawable.ic_woof_logo),
                    contentDescription = null
                )
                // Название приложения
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayMedium // Наш кастомный шрифт
                )
            }
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun WoofPreview() {
    WoofTheme(darkTheme = false) {
        WoofApp()
    }
}

@Preview(showBackground = true)
@Composable
fun WoofDarkThemePreview() {
    WoofTheme(darkTheme = true) {
        WoofApp()
    }
}