package com.example.midterm.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.midterm.R
import com.example.midterm.view.models.CartViewModel

class MyCartFragment : Fragment() {

    private val cartViewModel: CartViewModel by activityViewModels()

    // Retrieve arguments passed via Navigation Component
    private val args: MyCartFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_my_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val placeOrderButton: View = view.findViewById(R.id.placeOrderButton)
        val backArrowIcon: View = view.findViewById(R.id.backArrowIcon)
        val minusButton: View = view.findViewById(R.id.minusButton)
        val plusButton: View = view.findViewById(R.id.plusButton)
        val unitPriceTextView: TextView = view.findViewById(R.id.unitPriceTextView)
        val quantityTextView: TextView = view.findViewById(R.id.quantityTextView)
        val totalTextView: TextView = view.findViewById(R.id.totalTextView)

        // A) Data Passing: Retrieve and set initial price
        val receivedPrice = args.productPrice
        cartViewModel.setProductPrice(receivedPrice)

        // Observe LiveData from ViewModel to update UI
        cartViewModel.productPrice.observe(viewLifecycleOwner) { price ->
            unitPriceTextView.text = "$price$" // Display unit price
        }

        cartViewModel.productQuantity.observe(viewLifecycleOwner) { quantity ->
            quantityTextView.text = quantity.toString() // 1. Update quantity display
        }

        cartViewModel.totalPrice.observe(viewLifecycleOwner) { total ->
            totalTextView.text = "$total $" // 2. Update Total price calculation
        }

        // B) Quantity Change and Total Price Calculation: Listeners
        plusButton.setOnClickListener {
            cartViewModel.increaseQuantity()
        }

        minusButton.setOnClickListener {
            cartViewModel.decreaseQuantity() // Logic ensures quantity doesn't drop below 1
        }

        // Navigation Actions
        placeOrderButton.setOnClickListener {
            // Forward Navigation
            findNavController().navigate(R.id.action_myCartFragment_to_successFragment)
        }

        backArrowIcon.setOnClickListener {
            // Back Navigation (finish() equivalent in Fragments)
            findNavController().popBackStack()
        }
    }
}