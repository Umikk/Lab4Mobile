package com.example.laba4.ui.category

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.laba4.R

class CategoryFragment : Fragment(R.layout.fragment_category) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val coffeeBtn = view.findViewById<Button>(R.id.btnCoffee)
        val parksBtn = view.findViewById<Button>(R.id.btnParks)
        val restaurantsBtn = view.findViewById<Button>(R.id.btnRestaurants)
        val museumsBtn = view.findViewById<Button>(R.id.btnMuseums)

        coffeeBtn.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("categoryId", "coffee")
            findNavController().navigate(R.id.placeListFragment, bundle)
        }

        parksBtn.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("categoryId", "parks")
            findNavController().navigate(R.id.placeListFragment, bundle)
        }

        restaurantsBtn.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("categoryId", "restaurants")
            findNavController().navigate(R.id.placeListFragment, bundle)
        }

        museumsBtn.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("categoryId", "museums")
            findNavController().navigate(R.id.placeListFragment, bundle)
        }
    }
}