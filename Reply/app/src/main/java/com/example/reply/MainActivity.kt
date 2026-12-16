package com.example.reply



//import androidx.compose.material3.NavigationBarItem
import android.widget.Toast
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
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
import androidx.compose.foundation.layout.RowScope
import androidx.compose.ui.tooling.preview.Preview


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

    val navigationType: ReplyNavigationType
    val contentType: ReplyContentType

    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            navigationType = ReplyNavigationType.BOTTOM_NAVIGATION
            contentType = ReplyContentType.LIST_ONLY
        }
        WindowWidthSizeClass.Medium -> {
            navigationType = ReplyNavigationType.NAVIGATION_RAIL
            contentType = ReplyContentType.LIST_ONLY
        }
        WindowWidthSizeClass.Expanded -> {
            navigationType = ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
            contentType = ReplyContentType.LIST_AND_DETAIL
        }
        else -> {
            navigationType = ReplyNavigationType.BOTTOM_NAVIGATION
            contentType = ReplyContentType.LIST_ONLY
        }
    }

    ReplyHomeScreen(
        navigationType = navigationType,
        contentType = contentType,
        replyUiState = uiState,
        onTabPressed = { viewModel.updateCurrentMailbox(it) },
        onEmailCardPressed = { viewModel.updateDetailsScreenStates(it) },
        onDetailScreenBackPressed = { viewModel.resetHomeScreenStates() },
        onSendReply = { email, replyAll, body ->
            viewModel.sendReply(email, replyAll, body)
        }
    )
}
@SuppressLint("ContextCastToActivity")
@Composable
fun ReplyHomeScreen(
    navigationType: ReplyNavigationType,
    contentType: ReplyContentType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    onSendReply: (Email, Boolean, String) -> Unit
) {
    // Если экран широкий (Expanded) — показываем Drawer + Список + Детали одновременно
    if (contentType == ReplyContentType.LIST_AND_DETAIL) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(modifier = Modifier.width(240.dp)) {
                    DrawerContent(replyUiState.currentMailbox, onTabPressed)
                }
            },
            modifier = Modifier.testTag(stringResource(R.string.navigation_drawer))
        ) {
            Row(modifier = Modifier.fillMaxSize()) {
                HomeContent(
                    replyUiState = replyUiState,
                    onEmailCardPressed = onEmailCardPressed,
                    modifier = Modifier.weight(1f)
                )
                val activity = LocalContext.current as Activity
                ReplyDetailsScreen(
                    replyUiState = replyUiState,
                    onBackPressed = { activity.finish() },
                    modifier = Modifier.weight(1f),
                    isFullScreen = false,
                    onSendReply = onSendReply
                )
            }
        }
        return
    }

    // Для компактных и средних экранов (LIST_ONLY)
    if (!replyUiState.isShowingHomepage) {
        ReplyDetailsScreen(
            replyUiState = replyUiState,
            onBackPressed = onDetailScreenBackPressed,
            isFullScreen = true,
            onSendReply = onSendReply
        )
        return
    }

    when (navigationType) {
        ReplyNavigationType.NAVIGATION_RAIL -> {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    modifier = Modifier.testTag(stringResource(R.string.navigation_rail))
                ) {
                    RailContent(replyUiState.currentMailbox, onTabPressed)
                }
                HomeContent(replyUiState, onEmailCardPressed, Modifier.weight(1f))
            }
        }
        else -> {
            Scaffold(
                bottomBar = {
                    NavigationBar(
                        modifier = Modifier.testTag(stringResource(R.string.navigation_bottom))
                    ) {
                        NavBarContent(replyUiState.currentMailbox, onTabPressed)
                    }
                }
            ) { padding ->
                HomeContent(replyUiState, onEmailCardPressed, Modifier.padding(padding))
            }
        }
    }
}
//@Composable
//fun ReplyApp(
//    windowSize: WindowWidthSizeClass,
//    viewModel: ReplyViewModel = viewModel()
//) {
//    val uiState = viewModel.uiState
//
//    // Определяем тип навигации по ширине экрана
//    val navigationType = when (windowSize) {
//        WindowWidthSizeClass.Compact -> ReplyNavigationType.BOTTOM_NAVIGATION
//        WindowWidthSizeClass.Medium -> ReplyNavigationType.NAVIGATION_RAIL
//        WindowWidthSizeClass.Expanded -> ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
//        else -> ReplyNavigationType.BOTTOM_NAVIGATION
//    }
//
//    ReplyHomeScreen(
//        navigationType = navigationType,
//        replyUiState = uiState,
//        onTabPressed = { viewModel.updateCurrentMailbox(it) },
//        onEmailCardPressed = { viewModel.updateDetailsScreenStates(it) },
//        onDetailScreenBackPressed = { viewModel.resetHomeScreenStates() }
//    )
//}

//@Composable
//fun ReplyHomeScreen(
//    navigationType: ReplyNavigationType,
//    replyUiState: ReplyUiState,
//    onTabPressed: (MailboxType) -> Unit,
//    onEmailCardPressed: (Email) -> Unit,
//    onDetailScreenBackPressed: () -> Unit
//) {
//    // Если открыт экран деталей (письма), показываем его
//    if (!replyUiState.isShowingHomepage) {
//        ReplyDetailsScreen(
//            replyUiState = replyUiState,
//            onBackPressed = onDetailScreenBackPressed
//        )
//        return
//    }
//
//    // Иначе показываем главный экран с адаптивным меню
//    when (navigationType) {
//        ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER -> {
//            PermanentNavigationDrawer(
//                drawerContent = {
//                    PermanentDrawerSheet(modifier = Modifier.width(240.dp)) {
//                        DrawerContent(replyUiState.currentMailbox, onTabPressed)
//                    }
//                }
//            ) {
//                HomeContent(replyUiState, onEmailCardPressed)
//            }
//        }
//        ReplyNavigationType.NAVIGATION_RAIL -> {
//            Row(modifier = Modifier.fillMaxSize()) {
//                NavigationRail {
//                    RailContent(replyUiState.currentMailbox, onTabPressed)
//                }
//                HomeContent(replyUiState, onEmailCardPressed, Modifier.weight(1f))
//            }
//        }
//        else -> {
//            Scaffold(
//                bottomBar = {
//                    NavigationBar {
//                        NavBarContent(replyUiState.currentMailbox, onTabPressed)
//                    }
//                }
//            ) { padding ->
//                HomeContent(replyUiState, onEmailCardPressed, Modifier.padding(padding))
//            }
//        }
//    }
//}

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
@Composable
fun ReplyDetailsScreen(
    replyUiState: ReplyUiState,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
    isFullScreen: Boolean = false,
    onSendReply: (Email, Boolean, String) -> Unit = { _, _, _ -> }
) {
    BackHandler { onBackPressed() }

    val email = replyUiState.currentSelectedEmail ?: return
    val context = LocalContext.current

    var showDialog by remember { mutableStateOf(false) }
    var isReplyAll by remember { mutableStateOf(false) }
    var replyText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
            .testTag(stringResource(R.string.details_screen))
    ) {
        if (isFullScreen) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBackPressed) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.navigation_back)
                    )
                }
                Text("Back to ${replyUiState.currentMailbox.title}", fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(email.subject, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text("From: ${email.sender}", fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(email.body, fontSize = 18.sp)

        Spacer(modifier = Modifier.height(24.dp))

        // Кнопки ответа
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    isReplyAll = false
                    replyText = ""
                    showDialog = true
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reply")
            }
            OutlinedButton(
                onClick = {
                    isReplyAll = true
                    replyText = ""
                    showDialog = true
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reply All")
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(if (isReplyAll) "Reply All" else "Reply") },
            text = {
                Column {
                    Text("To: ${email.sender}${if (isReplyAll) ", team@reply.app" else ""}")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = replyText,
                        onValueChange = { replyText = it },
                        label = { Text("Your message") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (replyText.isNotBlank()) {
                            onSendReply(email, isReplyAll, replyText)
                            Toast.makeText(context, "Reply sent to Sent folder", Toast.LENGTH_SHORT).show()
                            showDialog = false
                            replyText = ""
                        }
                    }
                ) { Text("Send") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Preview(showBackground = true, widthDp = 350)
@Composable
fun ReplyAppCompactPreview() {
    MaterialTheme { ReplyApp(windowSize = WindowWidthSizeClass.Compact) }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Preview(showBackground = true, widthDp = 700)
@Composable
fun ReplyAppMediumPreview() {
    MaterialTheme { ReplyApp(windowSize = WindowWidthSizeClass.Medium) }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Preview(showBackground = true, widthDp = 1000)
@Composable
fun ReplyAppExpandedPreview() {
    MaterialTheme { ReplyApp(windowSize = WindowWidthSizeClass.Expanded) }
}
// --- ЭКРАН ДЕТАЛЕЙ ПИСЬМА ---

//@Composable
//fun ReplyDetailsScreen(
//    replyUiState: ReplyUiState,
//    onBackPressed: () -> Unit
//) {
//    // Кастомная обработка системной кнопки "Назад"
//    BackHandler {
//        onBackPressed()
//    }
//
//    val email = replyUiState.currentSelectedEmail ?: return
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//            .verticalScroll(rememberScrollState())
//    ) {
//        Row(verticalAlignment = Alignment.CenterVertically) {
//            IconButton(onClick = onBackPressed) {
//                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
//            }
//            Text("Back to ${replyUiState.currentMailbox.title}", fontSize = 16.sp)
//        }
//        Spacer(modifier = Modifier.height(16.dp))
//        Text(email.subject, fontSize = 24.sp, fontWeight = FontWeight.Bold)
//        Spacer(modifier = Modifier.height(8.dp))
//        Text("From: ${email.sender}", fontWeight = FontWeight.Medium)
//        Spacer(modifier = Modifier.height(16.dp))
//        Text(email.body, fontSize = 18.sp)
//    }
//}