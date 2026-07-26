package com.rikezero.pedeai.presentation.neworder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.usecase.SaveOrderUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.BigDecimal

data class ItemFormState(
    val productName: String = "",
    val quantity: String = "",
    val unitPriceDigits: String = ""
) {
    private val validQuantity: Int?
        get() = ItemFormRules.parseQuantity(quantity)

    private val validUnitPrice: BigDecimal?
        get() = ItemFormRules.validUnitPrice(unitPriceDigits)

    val unitPriceAmount: BigDecimal
        get() = ItemFormRules.centsToAmount(unitPriceDigits)

    val itemTotalPrice: BigDecimal
        get() = (validUnitPrice ?: BigDecimal.ZERO).multiply(BigDecimal(validQuantity ?: 0))

    val canAddItem: Boolean
        get() = productName.isNotBlank() && validQuantity != null && validUnitPrice != null

    val quantityIsInvalid: Boolean
        get() = quantity.isNotEmpty() && validQuantity == null

    val unitPriceIsInvalid: Boolean
        get() = unitPriceDigits.isNotEmpty() && validUnitPrice == null

    fun toOrderItem(): OrderItem? {
        val quantityValue = validQuantity ?: return null
        val unitPriceValue = validUnitPrice ?: return null
        if (productName.isBlank()) return null
        return OrderItem(productName = productName.trim(), quantity = quantityValue, unitPrice = unitPriceValue)
    }
}

data class NewOrderUiState(
    val customerName: String = "",
    val itemForm: ItemFormState = ItemFormState(),
    val addedItems: List<OrderItem> = emptyList(),
    val orderSaved: Boolean = false
) {
    val totalQuantity: Int
        get() = addedItems.sumOf { it.quantity }

    val totalPrice: BigDecimal
        get() = addedItems.fold(BigDecimal.ZERO) { acc, item -> acc + item.totalPrice }

    val canSave: Boolean
        get() = customerName.isNotBlank() && addedItems.isNotEmpty()
}

class NewOrderViewModel(
    private val saveOrderUseCase: SaveOrderUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewOrderUiState())
    val uiState: StateFlow<NewOrderUiState> = _uiState.asStateFlow()

    fun onCustomerNameChange(value: String) {
        _uiState.update { it.copy(customerName = value) }
    }

    fun onProductNameChange(value: String) {
        _uiState.update { it.copy(itemForm = it.itemForm.copy(productName = value)) }
    }

    fun onQuantityChange(rawInput: String) {
        val digits = ItemFormRules.extractDigits(rawInput)
        _uiState.update { it.copy(itemForm = it.itemForm.copy(quantity = digits)) }
    }

    fun onUnitPriceChange(rawInput: String) {
        val digits = ItemFormRules.extractDigits(rawInput)
        _uiState.update { it.copy(itemForm = it.itemForm.copy(unitPriceDigits = digits)) }
    }

    fun addItem() {
        val item = _uiState.value.itemForm.toOrderItem() ?: return
        _uiState.update {
            it.copy(
                addedItems = it.addedItems + item,
                itemForm = ItemFormState()
            )
        }
    }

    fun saveOrder() {
        val state = _uiState.value
        if (!state.canSave) return
        viewModelScope.launch {
            saveOrderUseCase(Order(customerName = state.customerName.trim(), items = state.addedItems))
            _uiState.update { it.copy(orderSaved = true) }
        }
    }
}
