
package com.example.hyrulecompendium.data.remote

import com.example.hyrulecompendium.data.remote.model.CategoryResponseDto
import com.example.hyrulecompendium.data.remote.model.EntryDetailDto
import retrofit2.http.GET
import retrofit2.http.Path

interface HyruleApi {

    @GET("v3/compendium/category/{category}")
    suspend fun getCategory(
        @Path("category") category: String
    ): CategoryResponseDto

    @GET("v3/compendium/entry/{id}")
    suspend fun getEntryDetail(
        @Path("id") id: Int
    ): EntryDetailDto
}
