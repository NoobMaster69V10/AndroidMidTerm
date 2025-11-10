package com.example.midterm.view.models

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CartViewModel : ViewModel() {

    private val _productPrice = MutableLiveData(0)
    val productPrice: LiveData<Int> = _productPrice

    private val _productQuantity = MutableLiveData(2) // Initial quantity is 2 (from Figma screen)
    val productQuantity: LiveData<Int> = _productQuantity

    private val _totalPrice = MutableLiveData(0)
    val totalPrice: LiveData<Int> = _totalPrice


    fun setProductPrice(price: Int) {
        _productPrice.value = price
        calculateTotal()
    }

    fun increaseQuantity() {
        val currentQuantity = _productQuantity.value ?: 0
        _productQuantity.value = currentQuantity + 1
        calculateTotal()
    }

    fun decreaseQuantity() {
        val currentQuantity = _productQuantity.value ?: 0
        if (currentQuantity > 1) { // Crucial check: quantity must not drop below 1
            _productQuantity.value = currentQuantity - 1
            calculateTotal()
        }
    }

    private fun calculateTotal() {
        val price = _productPrice.value ?: 0
        val quantity = _productQuantity.value ?: 0
        _totalPrice.value = price * quantity
    }
}