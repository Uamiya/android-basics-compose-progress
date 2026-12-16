package com.example.reply

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class MailboxType(val title: String) {
    Inbox("Inbox"), Sent("Sent"), Draft("Draft"), Spam("Spam")
}

data class Email(
    val id: Int,
    val sender: String,
    val subject: String,
    val body: String,
    val mailbox: MailboxType
)

data class ReplyUiState(
    val mailboxes: Map<MailboxType, List<Email>> = emptyMap(),
    val currentMailbox: MailboxType = MailboxType.Inbox,
    val currentSelectedEmail: Email? = null,
    val isShowingHomepage: Boolean = true
)

enum class ReplyNavigationType {
    BOTTOM_NAVIGATION, NAVIGATION_RAIL, PERMANENT_NAVIGATION_DRAWER
}

enum class ReplyContentType {
    LIST_ONLY, LIST_AND_DETAIL
}

// Демо-данные (наша "база" писем)
object LocalEmailsDataProvider {
    val allEmails = listOf(
        Email(1, "Google", "Welcome to Reply", "This is a new email app. Enjoy!", MailboxType.Inbox),
        Email(2, "Android Team", "Compose is awesome", "Adaptive layouts make apps great on tablets.", MailboxType.Inbox),
        Email(3, "Me", "Re: Meeting", "Sure, let's meet tomorrow at 10.", MailboxType.Inbox),
        Email(4, "Me", "Draft idea", "Remember to buy milk...", MailboxType.Draft),
        Email(5, "Spammer", "You won $1,000,000!", "Click here to claim your prize.", MailboxType.Spam)
    )
}

class ReplyViewModel : ViewModel() {
    var uiState by mutableStateOf(ReplyUiState())
        private set

    private var nextId = 100 // для уникальных ID новых писем

    init {
        initializeUIState()
    }

    private fun initializeUIState() {
        val grouped = LocalEmailsDataProvider.allEmails.groupBy { it.mailbox }
        uiState = uiState.copy(
            mailboxes = grouped,
            currentSelectedEmail = grouped[MailboxType.Inbox]?.firstOrNull()
        )
    }

    fun updateCurrentMailbox(mailboxType: MailboxType) {
        uiState = uiState.copy(
            currentMailbox = mailboxType,
            currentSelectedEmail = uiState.mailboxes[mailboxType]?.firstOrNull()
        )
    }

    fun updateDetailsScreenStates(email: Email) {
        uiState = uiState.copy(
            currentSelectedEmail = email,
            isShowingHomepage = false // Переключаем на экран деталей
        )
    }

    fun resetHomeScreenStates() {
        uiState = uiState.copy(isShowingHomepage = true) // Возвращаемся на главную
    }

    fun sendReply(originalEmail: Email, replyAll: Boolean, replyBody: String) {
        val prefix = if (replyAll) "Re: [All] " else "Re: "
        val subject = if (originalEmail.subject.startsWith("Re:", ignoreCase = true)) {
            originalEmail.subject
        } else {
            prefix + originalEmail.subject
        }
        val recipients = if (replyAll) "${originalEmail.sender}, team@reply.app" else originalEmail.sender

        val newEmail = Email(
            id = nextId++,
            sender = "Me",
            subject = subject,
            body = "To: $recipients\n\n$replyBody\n\n--- Original message from ${originalEmail.sender} ---\n${originalEmail.body}",
            mailbox = MailboxType.Sent
        )

        val updatedMailboxes = uiState.mailboxes.toMutableMap()
        val sentList = updatedMailboxes[MailboxType.Sent].orEmpty().toMutableList()
        sentList.add(0, newEmail) // новое письмо сверху
        updatedMailboxes[MailboxType.Sent] = sentList

        uiState = uiState.copy(mailboxes = updatedMailboxes)
    }
}