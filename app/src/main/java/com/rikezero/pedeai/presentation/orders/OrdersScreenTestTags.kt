package com.rikezero.pedeai.presentation.orders

/** Semantic test tags exposed by [OrdersScreen] — applied in production, read by UI tests. */
object OrdersScreenTestTags {
    const val EMPTY_STATE = "orders_empty_state"
    const val NEW_SALE_BUTTON = "orders_new_sale_button"
    const val THEME_TOGGLE_BUTTON = "orders_theme_toggle_button"

    fun orderCard(orderId: Long) = "order_card_$orderId"
}
