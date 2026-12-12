package com.example.genshinchs // <--- Проверь, чтобы совпадало с именем твоего пакета!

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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.genshinchs.data.Character
import com.example.genshinchs.data.characters
import com.example.genshinchs.ui.theme.GenshinChsTheme // <--- Проверь название темы!
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GenshinChsTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    WoofApp()
                }
            }
        }
    }
}

@Composable
fun WoofApp() {
    val listState = rememberLazyListState()

    Scaffold(
        topBar = { WoofTopAppBar() }
    ) { it ->
        LazyColumn(
            state = listState,
            contentPadding = it,
            modifier = Modifier.padding(horizontal = 16.dp) // Отступы по бокам списка
        ) {
            itemsIndexed(characters) { index, character ->
                CharacterItem(
                    character = character,
                    index = index,
                    listState = listState,
                    modifier = Modifier.padding(vertical = 8.dp) // Отступ между карточками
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
) {
    var expanded by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val bgColor by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.secondaryContainer
        else MaterialTheme.colorScheme.primaryContainer,
        label = "bgColor"
    )
    val textColor by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.onSecondaryContainer
        else MaterialTheme.colorScheme.onPrimaryContainer,
        label = "textColor"
    )

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp), // Из задания: elevation 2dp
        shape = RoundedCornerShape(16.dp) // Из задания: Clip radius 16dp
    ) {
        Column(
            modifier = Modifier
                .semantics(mergeDescendants = true) {}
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
                    .padding(16.dp), // Из задания: 16dp padding
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Картинка теперь 72dp
                CharacterIcon(character.imageResourceId)

                // Отступ между картинкой и текстом 16dp
                Spacer(modifier = Modifier.width(16.dp))

                CharacterInformation(character.name, character.element, textColor)
                Spacer(modifier = Modifier.weight(1f))

                CharacterItemButton(
                    expanded = expanded,
                    onClick = {
                        expanded = !expanded
                        if (expanded) {
                            scope.launch {
                                delay(250.milliseconds)
                                val itemInfo = listState.layoutInfo.visibleItemsInfo.find { it.index == index }
                                if (itemInfo != null) {
                                    val itemBottom = itemInfo.offset + itemInfo.size
                                    val viewportBottom = listState.layoutInfo.viewportEndOffset
                                    if (itemBottom > viewportBottom) {
                                        val viewportHeight = listState.layoutInfo.viewportSize.height
                                        if (itemInfo.size > viewportHeight) {
                                            listState.animateScrollToItem(index)
                                        } else {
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
                        top = 0.dp, // Верхний отступ уже есть в Row
                        end = 16.dp,
                        bottom = 16.dp
                    )
                )
            }
        }
    }
}

@Composable
fun CharacterIcon(
    @DrawableRes characterIcon: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(72.dp) // Из задания: image size 72dp
            .clip(RoundedCornerShape(8.dp)) // Из задания: Clip radius 8dp
    ) {
        Image(
            contentScale = ContentScale.Crop,
            painter = painterResource(characterIcon),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun CharacterInformation(
    @StringRes characterName: Int,
    @StringRes characterElement: Int,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(characterName),
            style = MaterialTheme.typography.displaySmall, // Из задания: DisplaySmall
            color = textColor
        )
        Text(
            text = stringResource(characterElement),
            style = MaterialTheme.typography.bodyLarge, // Из задания: BodyLarge
            color = textColor
        )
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
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WoofTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    modifier = Modifier
                        .size(64.dp)
                        .padding(8.dp),
                    painter = painterResource(R.drawable.ic_woof_logo),
                    contentDescription = null
                )
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge // Из задания: DisplayLarge
                )
            }
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun WoofPreview() {
    GenshinChsTheme(darkTheme = false) {
        WoofApp()
    }
}