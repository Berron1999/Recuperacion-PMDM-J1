package com.example.prepexam

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import org.iesch.a03_menu_principal.API.PizzaViewHolder
import org.iesch.a03_menu_principal.R




// Adapter to bind pizza data to RecyclerView
class PizzaAdapter(private var pizzas: List<Pizza>) :
    RecyclerView.Adapter<PizzaViewHolder>() {

    // ViewHolder holds references to item views


    // Create new ViewHolder when needed
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PizzaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pizza, parent, false)
        return PizzaViewHolder(view)
    }

    // Bind data to ViewHolder at specific position
    override fun onBindViewHolder(holder: PizzaViewHolder, position: Int) {
        val pizza = pizzas[position]
        holder.render(pizza.image)
        holder.nameText.text = pizza.name


        // Display toppings as comma-separated list or category
        holder.descText.text =  pizza.description

    }

    // Return total number of items
    override fun getItemCount() = pizzas.size

    // Update adapter data and refresh view
    fun updateData(newPizzas: List<Pizza>) {
        pizzas = newPizzas
        notifyDataSetChanged()
    }
}

private fun PizzaViewHolder.render(image: String) {
    Picasso.get().load(image).into(imagepizza)
}


private fun View.bind(view: View) {

}





