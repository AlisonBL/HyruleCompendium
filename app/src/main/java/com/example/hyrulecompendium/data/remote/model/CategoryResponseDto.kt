
package com.example.hyrulecompendium.data.remote.model

import com.google.gson.annotations.SerializedName

data class CategoryResponseDto(

    @SerializedName("data")
    val data: List<EntryDto>
)

data class EntryDto(

    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("category")
    val category: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("common_locations")
    val commonLocations: List<String>?
)
