package com.example.reply



//import androidx.compose.material3.NavigationBarItem
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val windowSize = calculateWindowSizeClass(this)
                    ReplyApp(windowSize = windowSize.widthSizeClass)
                }
            }
        }
    }
}

@Composable
fun ReplyApp(
    windowSize: WindowWidthSizeClass,
    viewModel: ReplyViewModel = viewModel()
) {
    val uiState = viewModel.uiState

    // Определяем тип навигации по ширине экрана
    val navigationType = when (windowSize) {
        WindowWidthSizeClass.Compact -> ReplyNavigationType.BOTTOM_NAVIGATION
        WindowWidthSizeClass.Medium -> ReplyNavigationType.NAVIGATION_RAIL
        WindowWidthSizeClass.Expanded -> ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        else -> ReplyNavigationType.BOTTOM_NAVIGATION
    }

    ReplyHomeScreen(
        navigationType = navigationType,
        replyUiState = uiState,
        onTabPressed = { viewModel.updateCurrentMailbox(it) },
        onEmailCardPressed = { viewModel.updateDetailsScreenStates(it) },
        onDetailScreenBackPressed = { viewModel.resetHomeScreenStates() }
    )
}

@Composable
fun ReplyHomeScreen(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit
) {
    // Если открыт экран деталей (письма), показываем его
    if (!replyUiState.isShowingHomepage) {
        ReplyDetailsScreen(
            replyUiState = replyUiState,
            onBackPressed = onDetailScreenBackPressed
        )
        return
    }

    // Иначе показываем главный экран с адаптивным меню
    when (navigationType) {
        ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER -> {
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet(modifier = Modifier.width(240.dp)) {
                        DrawerContent(replyUiState.currentMailbox, onTabPressed)
                    }
                }
            ) {
                HomeContent(replyUiState, onEmailCardPressed)
            }
        }
        ReplyNavigationType.NAVIGATION_RAIL -> {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail {
                    RailContent(replyUiState.currentMailbox, onTabPressed)
                }
                HomeContent(replyUiState, onEmailCardPressed, Modifier.weight(1f))
            }
        }
        else -> {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        NavBarContent(replyUiState.currentMailbox, onTabPressed)
                    }
                }
            ) { padding ->
                HomeContent(replyUiState, onEmailCardPressed, Modifier.padding(padding))
            }
        }
    }
}

// --- КОМПОНЕНТЫ МЕНЮ ---

@Composable
fun DrawerContent(currentMailbox: MailboxType, onTabPressed: (MailboxType) -> Unit) {
    MailboxType.entries.forEach { mailbox ->
        NavigationDrawerItem(
            label = { Text(mailbox.title) },
            selected = (mailbox == currentMailbox),
            onClick = { onTabPressed(mailbox) },
            icon = { Icon(getIcon(mailbox), contentDescription = null) }
        )
    }
}

@Composable
fun RailContent(currentMailbox: MailboxType, onTabPressed: (MailboxType) -> Unit) {
    MailboxType.entries.forEach { mailbox ->
        NavigationRailItem(
            selected = (mailbox == currentMailbox),
            onClick = { onTabPressed(mailbox) },
            icon = { Icon(getIcon(mailbox), contentDescription = null) },
            label = { Text(mailbox.title) }
        )
    }
}


@Composable
fun RowScope.NavBarContent(currentMailbox: MailboxType, onTabPressed: (MailboxType) -> Unit) {
    MailboxType.entries.forEach { mailbox ->
        NavigationBarItem(
            selected = (mailbox == currentMailbox),
            onClick = { onTabPressed(mailbox) },
            icon = { Icon(getIcon(mailbox), contentDescription = null) },
            label = { Text(mailbox.title) }
        )
    }
}

//@Composable
//fun NavigationBarItem(selected: Boolean, onClick: () -> Unit, icon: @Composable () -> Unit, label: @Composable () -> Unit) {
//    TODO("Not yet implemented")
//}

fun getIcon(mailbox: MailboxType): ImageVector = when (mailbox) {
    MailboxType.Inbox -> Icons.Default.Email
    MailboxType.Sent -> Icons.AutoMirrored.Filled.Send
    MailboxType.Draft -> Icons.Default.Edit
    MailboxType.Spam -> Icons.Default.Warning
}

// --- КОНТЕНТ ГЛАВНОГО ЭКРАНА ---

@Composable
fun HomeContent(
    replyUiState: ReplyUiState,
    onEmailCardPressed: (Email) -> Unit,
    modifier: Modifier = Modifier
) {
    val emails = replyUiState.mailboxes[replyUiState.currentMailbox] ?: emptyList()

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = replyUiState.currentMailbox.title,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(emails) { email ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEmailCardPressed(email) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(email.sender, fontWeight = FontWeight.Bold)
                        Text(email.subject, fontSize = 16.sp)
                        Text(email.body, maxLines = 1, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

// --- ЭКРАН ДЕТАЛЕЙ ПИСЬМА ---

@Composable
fun ReplyDetailsScreen(
    replyUiState: ReplyUiState,
    onBackPressed: () -> Unit
) {
    // Кастомная обработка системной кнопки "Назад"
    BackHandler {
        onBackPressed()
    }

    val email = replyUiState.currentSelectedEmail ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBackPressed) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text("Back to ${replyUiState.currentMailbox.title}", fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(email.subject, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text("From: ${email.sender}", fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(email.body, fontSize = 18.sp)
    }
}