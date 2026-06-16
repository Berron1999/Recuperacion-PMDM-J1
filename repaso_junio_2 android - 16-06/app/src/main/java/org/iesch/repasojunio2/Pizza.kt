package org.iesch.repasojunio2

import com.google.gson.annotations.SerializedName

data class Pizza(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("description") val description: String = "",
    @SerializedName("image") val image: String = ""
)
