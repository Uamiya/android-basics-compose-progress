package com.example.lunchtray

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import java.text.NumberFormat

// 1. Маршруты (наши экраны)
enum class LunchScreen(val title: String) {
    Start("Lunch Tray"),
    Entree("Choose Entree"),
    SideDish("Choose Side Dish"),
    Accompaniment("Choose Accompaniment"),
    Checkout("Order Checkout")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { // Используем стандартную тему, чтобы не заморачиваться
                LunchTrayApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LunchTrayApp(
    viewModel: LunchViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = LunchScreen.valueOf(
        backStackEntry?.destination?.route ?: LunchScreen.Start.name
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(currentScreen.title) },
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = LunchScreen.Start.name,
            modifier = Modifier.padding(padding)
        ) {
            // ЭКРАН 1: Старт
            composable(LunchScreen.Start.name) {
                StartScreen(onStartOrder = { navController.navigate(LunchScreen.Entree.name) })
            }

            // ЭКРАН 2: Основное блюдо
            composable(LunchScreen.Entree.name) {
                SelectionScreen(
                    options = MenuData.entrees,
                    selectedItem = viewModel.entree,
                    onSelect = { viewModel.entree = it },
                    onNext = { navController.navigate(LunchScreen.SideDish.name) },
                    onCancel = { cancelOrder(viewModel, navController) }
                )
            }

            // ЭКРАН 3: Гарнир
            composable(LunchScreen.SideDish.name) {
                SelectionScreen(
                    options = MenuData.sideDishes,
                    selectedItem = viewModel.sideDish,
                    onSelect = { viewModel.sideDish = it },
                    onNext = { navController.navigate(LunchScreen.Accompaniment.name) },
                    onCancel = { cancelOrder(viewModel, navController) }
                )
            }

            // ЭКРАН 4: Напиток/Дополнение
            composable(LunchScreen.Accompaniment.name) {
                SelectionScreen(
                    options = MenuData.accompaniments,
                    selectedItem = viewModel.accompaniment,
                    onSelect = { viewModel.accompaniment = it },
                    onNext = { navController.navigate(LunchScreen.Checkout.name) },
                    onCancel = { cancelOrder(viewModel, navController) }
                )
            }

            // ЭКРАН 5: Чек
            composable(LunchScreen.Checkout.name) {
                CheckoutScreen(
                    viewModel = viewModel,
                    onSubmit = {
                        cancelOrder(viewModel, navController) // Сбрасываем заказ и идем в начало
                    },
                    onCancel = { cancelOrder(viewModel, navController) }
                )
            }
        }
    }
}

// Функция отмены (сбрасывает заказ и выкидывает на главный экран)
fun cancelOrder(viewModel: LunchViewModel, navController: NavHostController) {
    viewModel.resetOrder()
    navController.popBackStack(LunchScreen.Start.name, inclusive = false)
}

// --- КОМПОНЕНТЫ ЭКРАНОВ ---

@Composable
fun StartScreen(onStartOrder: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to Lunch Tray!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onStartOrder, modifier = Modifier.fillMaxWidth().height(56.dp)) {
            Text("Start Order", fontSize = 18.sp)
        }
    }
}

@Composable
fun SelectionScreen(
    options: List<MenuItem>,
    selectedItem: MenuItem?,
    onSelect: (MenuItem) -> Unit,
    onNext: () -> Unit,
    onCancel: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Список блюд (скроллится)
        Column(
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())
        ) {
            options.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = (item == selectedItem),
                            onClick = { onSelect(item) }
                        )
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = (item == selectedItem), onClick = null)
                    Column(modifier = Modifier.padding(start = 16.dp)) {
                        Text(item.name, fontSize = 20.sp, fontWeight = FontWeight.Medium)
                        Text(item.description, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("$${item.price}", fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                }
                HorizontalDivider()
            }
        }
        // Кнопки внизу
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                Text("Cancel")
            }
            Button(
                onClick = onNext,
                enabled = selectedItem != null,
                modifier = Modifier.weight(1f)
            ) {
                Text("Next")
            }
        }
    }
}

@Composable
fun CheckoutScreen(viewModel: LunchViewModel, onSubmit: () -> Unit, onCancel: () -> Unit) {
    val format = NumberFormat.getCurrencyInstance()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Order Summary", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            HorizontalDivider()

            viewModel.entree?.let { Text("${it.name}: ${format.format(it.price)}") }
            viewModel.sideDish?.let { Text("${it.name}: ${format.format(it.price)}") }
            viewModel.accompaniment?.let { Text("${it.name}: ${format.format(it.price)}") }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Subtotal: ${format.format(viewModel.getSubtotal())}", modifier = Modifier.align(Alignment.End))
            Text("Tax: ${format.format(viewModel.getTax())}", modifier = Modifier.align(Alignment.End))
            Text(
                "Total: ${format.format(viewModel.getTotal())}",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.End)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                Text("Cancel")
            }
            Button(onClick = onSubmit, modifier = Modifier.weight(1f)) {
                Text("Submit")
            }
        }
    }
}