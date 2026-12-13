package com.example.genshinwish.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.genshinwish.R
import com.example.genshinwish.data.OrderUiState
import com.example.genshinwish.ui.components.FormattedPriceLabel
import com.example.genshinwish.ui.theme.GenshinWishTheme

@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onCancelButtonClicked: () -> Unit,
    onSendButtonClicked: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Убрали R.plurals, теперь просто формируем строку
    val numberOfWishes = "${orderUiState.quantity} wishes"

    val newOrder = stringResource(R.string.new_wish_order)

    val orderSummary = stringResource(
        R.string.order_details,
        orderUiState.quantity,
        orderUiState.flavor,
        orderUiState.date,
        orderUiState.price
    )

    val items = listOf(
        Pair(stringResource(R.string.quantity), numberOfWishes),
        Pair(stringResource(R.string.flavor), orderUiState.flavor),
        Pair(stringResource(R.string.pickup_date), orderUiState.date)
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            items.forEach { item ->
                Text(item.first.uppercase(), fontSize = 30.sp)
                Text(text = item.second,fontSize = 30.sp, fontWeight = FontWeight.Bold)
                HorizontalDivider(
                    Modifier,
                    thickness = dimensionResource(R.dimen.thickness_divider),
                    color = DividerDefaults.color
                )
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))
            FormattedPriceLabel(
                subtotal = "${orderUiState.price} ", // Добавили значок примогема
                modifier = Modifier.align(Alignment.End)
            )
        }
        Row(
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
            ) {
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    onClick = {onSendButtonClicked(newOrder, orderSummary)}
                ) {
                    Text(stringResource(R.string.send),
                        fontSize = 30.sp)
                }
                OutlinedButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    onClick = onCancelButtonClicked
                ) {
                    Text(text = stringResource(R.string.cancel),
                        fontSize = 30.sp)
                }
            }
        }
    }
}

@Preview
@Composable
fun OrderSummaryPreview() {
    GenshinWishTheme {
        OrderSummaryScreen(
            // Поставили 10 вместо 0, чтобы превью не крашилось
            orderUiState = OrderUiState(quantity = 10, flavor = "Character Banner", date = "Morning", price = "1600"),
            onCancelButtonClicked = {},
            onSendButtonClicked = { _: String, _: String -> },
            modifier = Modifier.fillMaxHeight()
        )
    }
}