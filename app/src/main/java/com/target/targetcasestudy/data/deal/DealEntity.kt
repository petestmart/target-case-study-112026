package com.target.targetcasestudy.data.deal

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.api.Price

@Entity(tableName = "deals")
data class DealEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val aisle: String,
    val description: String,
    val regularPriceAmountInCents: Int,
    val regularPriceCurrencySymbol: String,
    val regularPriceDisplayString: String,
    val salePriceAmountInCents: Int?,
    val salePriceCurrencySymbol: String?,
    val salePriceDisplayString: String?,
    val imageUrl: String?,
    val fulfillment: String?,
    val availability: String?
)

fun DealEntity.toDeal() = Deal(
    id = id,
    title = title,
    aisle = aisle,
    description = description,
    regularPrice = Price(regularPriceAmountInCents, regularPriceCurrencySymbol, regularPriceDisplayString),
    salePrice = if (salePriceAmountInCents != null && salePriceCurrencySymbol != null && salePriceDisplayString != null)
        Price(salePriceAmountInCents, salePriceCurrencySymbol, salePriceDisplayString) else null,
    imageUrl = imageUrl,
    fulfillment = fulfillment,
    availability = availability
)

fun Deal.toEntity() = DealEntity(
    id = id,
    title = title,
    aisle = aisle,
    description = description,
    regularPriceAmountInCents = regularPrice.amountInCents,
    regularPriceCurrencySymbol = regularPrice.currencySymbol,
    regularPriceDisplayString = regularPrice.displayString,
    salePriceAmountInCents = salePrice?.amountInCents,
    salePriceCurrencySymbol = salePrice?.currencySymbol,
    salePriceDisplayString = salePrice?.displayString,
    imageUrl = imageUrl,
    fulfillment = fulfillment,
    availability = availability
)