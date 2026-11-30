package com.target.targetcasestudy.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Deal(
  val id: Int,
  val title: String,
  val aisle: String,
  val description: String,
  @field:Json(name = "regular_price") val regularPrice: Price,
  @field:Json(name = "sale_price") val salePrice: Price? = null,
  @field:Json(name = "image_url") val imageUrl: String? = null,
  val fulfillment: String? = null,
  val availability: String? = null
)
