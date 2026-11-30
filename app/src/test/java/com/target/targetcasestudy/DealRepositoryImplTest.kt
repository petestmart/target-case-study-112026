package com.target.targetcasestudy

import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.api.DealApiKtx
import com.target.targetcasestudy.api.DealResponse
import com.target.targetcasestudy.api.Price
import com.target.targetcasestudy.data.DealRepositoryImpl
import com.target.targetcasestudy.data.deal.DealDao
import com.target.targetcasestudy.data.deal.toEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class DealRepositoryImplTest {

    private lateinit var api: DealApiKtx
    private lateinit var dao: DealDao
    private lateinit var repository: DealRepositoryImpl

    private val fakePrice = Price(
        amountInCents = 31999,
        currencySymbol = "$",
        displayString = "$319.99"
    )

    private val fakeDeal = Deal(
        id = 1,
        title = "Fake TV",
        aisle = "a1",
        description = "A great TV",
        regularPrice = fakePrice,
        salePrice = null,
        imageUrl = null,
        fulfillment = "Online",
        availability = "In stock"
    )

    @Before
    fun setUp() {
        api = mockk()
        dao = mockk(relaxed = true)
        repository = DealRepositoryImpl(api, dao)
    }

    // --- getDeals ---

    @Test
    fun `getDeals returns cached data when cache is not empty`() = runTest {
        coEvery { dao.getAllDeals() } returns listOf(fakeDeal.toEntity())

        val result = repository.getDeals()

        assertEquals(listOf(fakeDeal), result)
        coVerify(exactly = 0) { api.retrieveDeals() }
    }

    @Test
    fun `getDeals fetches from network when cache is empty`() = runTest {
        coEvery { dao.getAllDeals() } returns emptyList()
        coEvery { api.retrieveDeals() } returns DealResponse(deals = listOf(fakeDeal))

        val result = repository.getDeals()

        assertEquals(listOf(fakeDeal), result)
        coVerify(exactly = 1) { api.retrieveDeals() }
    }

    @Test
    fun `getDeals stores network result in cache`() = runTest {
        coEvery { dao.getAllDeals() } returns emptyList()
        coEvery { api.retrieveDeals() } returns DealResponse(deals = listOf(fakeDeal))

        repository.getDeals()

        coVerify { dao.insertDeals(listOf(fakeDeal.toEntity())) }
    }

    // --- getDeal ---

    @Test
    fun `getDeal always fetches from network`() = runTest {
        coEvery { api.retrieveDeal(1) } returns fakeDeal

        val result = repository.getDeal(1)

        assertEquals(fakeDeal, result)
        coVerify(exactly = 1) { api.retrieveDeal(1) }
        coVerify(exactly = 0) { dao.getDealById(any()) }
    }

    @Test
    fun `getDeal stores result in cache`() = runTest {
        coEvery { api.retrieveDeal(1) } returns fakeDeal

        repository.getDeal(1)

        coVerify { dao.insertDeal(fakeDeal.toEntity()) }
    }
}