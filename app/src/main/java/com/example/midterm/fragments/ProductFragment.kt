package com.example.midterm.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.text.HtmlCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.midterm.R

class ProductFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val addToCartButton: View = view.findViewById(R.id.addToCartButton)
        val productPrice = 120

        val originalPriceTextView = view.findViewById<TextView>(R.id.decorated_price)
        originalPriceTextView.text = HtmlCompat.fromHtml(
            getString(R.string._149),
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        addToCartButton.setOnClickListener {
            val action = ProductFragmentDirections
                .actionProductFragmentToMyCartFragment(productPrice)
            findNavController().navigate(action)
        }
    }
}