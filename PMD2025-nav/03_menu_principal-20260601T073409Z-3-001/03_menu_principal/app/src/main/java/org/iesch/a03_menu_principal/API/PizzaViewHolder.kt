package org.iesch.a03_menu_principal.API

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.iesch.a03_menu_principal.R

class PizzaViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    var imagepizza: ImageView = view.findViewById(R.id.pizzaview)
    val nameText: TextView = view.findViewById(R.id.pizzaName)
    val descText: TextView = view.findViewById(R.id.pizzaDescription)


}