
package com.example.hyrulecompendium.data.remote.model

import com.google.gson.annotations.SerializedName

data class EntryDetailDto(

    @SerializedName("data")
    val data: EntryDto
)
