package com.example.laba4.ui.place_list

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController
import com.example.laba4.R
import com.example.laba4.ui.Place

class PlaceListFragment : Fragment(R.layout.fragment_place_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val category = arguments?.getString("categoryId")

        val places = when (category) {
            "coffee" -> listOf(
                Place("Coffee Like", "Популярная кофейня"),
                Place("Traveler's Coffee", "Уютное место"),
                Place("Starbucks", "Кофейня мирового бренда") // Новое место
            )
            "parks" -> listOf(
                Place("Центральный парк", "Главный парк города"),
                Place("Набережная", "Красивое место для прогулок"),
                Place("Городской парк", "Идеальное место для пикников") // Новое место
            )
            "restaurants" -> listOf(
                Place("Pizza House", "Итальянская кухня"),
                Place("Burger Club", "Лучшие бургеры"),
                Place("Sushi Bar", "Японская кухня и суши") // Новое место
            )
            "museums" -> listOf(
                Place("Краеведческий музей", "История города"),
                Place("Музей искусства", "Картины и выставки"),
                Place("Музей науки", "Интерактивный музей науки") // Новое место
            )
            else -> emptyList<Place>()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = PlaceAdapter(places) { place ->
            val bundle = Bundle()
            bundle.putString("name", place.name)
            bundle.putString("description", place.description)
            findNavController().navigate(R.id.placeDetailFragment, bundle)
        }
    }
}