package com.target.targetcasestudy

import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.api.Price
import com.target.targetcasestudy.data.DealRepository
import javax.inject.Inject

class MockDealRepository @Inject constructor() : DealRepository {

    val mockDeals = listOf(
        Deal(
            id = 1,
            title = "Test TV",
            aisle = "A1",
            description = "A great TV for testing",
            regularPrice = Price(
                amountInCents = 29999,
                currencySymbol = "$",
                displayString = "$299.99"
            ),
            salePrice = Price(
                amountInCents = 19999,
                currencySymbol = "$",
                displayString = "$199.99"
            ),
            imageUrl = null,
            fulfillment = "Online",
            availability = "In stock"
        )
    )

    override suspend fun getDeals(): List<Deal> = mockDeals

    override suspend fun getDeal(id: Int): Deal = mockDeals.first { it.id == id }
}