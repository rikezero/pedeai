package com.rikezero.pedeai.presentation.neworder

import com.rikezero.pedeai.domain.usecase.SaveOrderUseCase
import com.rikezero.pedeai.testing.FakeOrderRepository
import com.rikezero.pedeai.testing.MainDispatcherRule
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.math.BigDecimal

class NewOrderViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeOrderRepository()
    private val viewModel = NewOrderViewModel(SaveOrderUseCase(repository))

    private fun fillValidItem(name: String = "Caneta", quantity: String = "3", priceDigits: String = "250") {
        viewModel.onProductNameChange(name)
        viewModel.onQuantityChange(quantity)
        viewModel.onUnitPriceChange(priceDigits)
    }

    @Test
    fun `initial state is empty and cannot add or save`() {
        val state = viewModel.uiState.value

        assertEquals("", state.customerName)
        assertTrue(state.addedItems.isEmpty())
        assertFalse(state.itemForm.canAddItem)
        assertFalse(state.canSave)
        assertFalse(state.orderSaved)
    }

    @Test
    fun `customer name change updates state`() {
        viewModel.onCustomerNameChange("Maria")

        assertEquals("Maria", viewModel.uiState.value.customerName)
    }

    @Test
    fun `quantity input keeps only digits`() {
        viewModel.onQuantityChange("1a2.-b3")

        assertEquals("123", viewModel.uiState.value.itemForm.quantity)
    }

    @Test
    fun `unit price input keeps only digits and exposes the masked amount`() {
        viewModel.onUnitPriceChange("R$ 39,90")

        val form = viewModel.uiState.value.itemForm
        assertEquals("3990", form.unitPriceDigits)
        assertEquals(BigDecimal("39.90"), form.unitPriceAmount)
    }

    @Test
    fun `item total multiplies quantity by masked unit price`() {
        fillValidItem(quantity = "3", priceDigits = "250")

        assertEquals(BigDecimal("7.50"), viewModel.uiState.value.itemForm.itemTotalPrice)
    }

    @Test
    fun `item total is zero while quantity is missing`() {
        viewModel.onProductNameChange("Caneta")
        viewModel.onUnitPriceChange("250")

        assertEquals(BigDecimal("0.00"), viewModel.uiState.value.itemForm.itemTotalPrice)
    }

    @Test
    fun `canAddItem requires product name quantity and price`() {
        assertFalse(viewModel.uiState.value.itemForm.canAddItem)

        viewModel.onProductNameChange("Caneta")
        assertFalse(viewModel.uiState.value.itemForm.canAddItem)

        viewModel.onQuantityChange("2")
        assertFalse(viewModel.uiState.value.itemForm.canAddItem)

        viewModel.onUnitPriceChange("250")
        assertTrue(viewModel.uiState.value.itemForm.canAddItem)
    }

    @Test
    fun `quantity zero is flagged invalid and blocks adding`() {
        fillValidItem(quantity = "0")

        val form = viewModel.uiState.value.itemForm
        assertTrue(form.quantityIsInvalid)
        assertFalse(form.canAddItem)
    }

    @Test
    fun `unit price zero is flagged invalid and blocks adding`() {
        fillValidItem(priceDigits = "0")

        val form = viewModel.uiState.value.itemForm
        assertTrue(form.unitPriceIsInvalid)
        assertFalse(form.canAddItem)
    }

    @Test
    fun `empty fields are not flagged as invalid`() {
        val form = viewModel.uiState.value.itemForm

        assertFalse(form.quantityIsInvalid)
        assertFalse(form.unitPriceIsInvalid)
    }

    @Test
    fun `addItem appends the item and resets the item form`() {
        fillValidItem()

        viewModel.addItem()

        val state = viewModel.uiState.value
        assertEquals(1, state.addedItems.size)
        assertEquals("Caneta", state.addedItems.first().productName)
        assertEquals("", state.itemForm.productName)
        assertEquals("", state.itemForm.quantity)
        assertEquals("", state.itemForm.unitPriceDigits)
    }

    @Test
    fun `addItem trims whitespace around the product name`() {
        fillValidItem(name = "  Caderno  ")

        viewModel.addItem()

        assertEquals("Caderno", viewModel.uiState.value.addedItems.first().productName)
    }

    @Test
    fun `addItem is ignored when the form is invalid`() {
        viewModel.onProductNameChange("Caneta")

        viewModel.addItem()

        assertTrue(viewModel.uiState.value.addedItems.isEmpty())
    }

    @Test
    fun `totals accumulate across added items`() {
        fillValidItem(name = "Caneta", quantity = "3", priceDigits = "250")
        viewModel.addItem()
        fillValidItem(name = "Caderno", quantity = "2", priceDigits = "1000")
        viewModel.addItem()

        val state = viewModel.uiState.value
        assertEquals(5, state.totalQuantity)
        assertEquals(BigDecimal("27.50"), state.totalPrice)
    }

    @Test
    fun `canSave requires customer name and at least one item`() {
        assertFalse(viewModel.uiState.value.canSave)

        viewModel.onCustomerNameChange("Maria")
        assertFalse(viewModel.uiState.value.canSave)

        fillValidItem()
        viewModel.addItem()
        assertTrue(viewModel.uiState.value.canSave)
    }

    @Test
    fun `saveOrder persists the order and flags it as saved`() = runTest {
        viewModel.onCustomerNameChange("  Maria  ")
        fillValidItem()
        viewModel.addItem()

        viewModel.saveOrder()

        assertEquals(1, repository.savedOrders.size)
        assertEquals("Maria", repository.savedOrders.first().customerName)
        assertTrue(viewModel.uiState.value.orderSaved)
    }

    @Test
    fun `saveOrder does nothing when the order is not complete`() = runTest {
        fillValidItem()
        viewModel.addItem()

        viewModel.saveOrder()

        assertTrue(repository.savedOrders.isEmpty())
        assertFalse(viewModel.uiState.value.orderSaved)
    }
}
