package com.target.targetcasestudy

import app.cash.turbine.test
import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.api.Price
import com.target.targetcasestudy.data.DealRepository
import com.target.targetcasestudy.ui.dealList.DealListViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DealListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: DealRepository
    private lateinit var viewModel: DealListViewModel

    private val fakePrice = Price(
        amountInCents = 31999,
        currencySymbol = "$",
        displayString = "$319.99"
    )

    private val fakeDeals = listOf(
        Deal(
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
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is loading`() = runTest {
        coEvery { repository.getDeals() } returns fakeDeals
        viewModel = DealListViewModel(repository)

        assertTrue(viewModel.isLoading.value)
        assertNull(viewModel.error.value)
        assertTrue(viewModel.deals.value.isEmpty())
    }

    @Test
    fun `loads deals successfully`() = runTest {
        coEvery { repository.getDeals() } returns fakeDeals
        viewModel = DealListViewModel(repository)

        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(fakeDeals, viewModel.deals.value)
        assertTrue(!viewModel.isLoading.value)
        assertNull(viewModel.error.value)
    }

    @Test
    fun `sets error state on failure`() = runTest {
        coEvery { repository.getDeals() } throws RuntimeException("Network error")
        viewModel = DealListViewModel(repository)

        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(!viewModel.isLoading.value)
        assertEquals("Something went wrong. Please try again.", viewModel.error.value)
        assertTrue(viewModel.deals.value.isEmpty())
    }

    @Test
    fun `retry clears error and reloads`() = runTest {
        coEvery { repository.getDeals() } throws RuntimeException("fail") andThen fakeDeals
        viewModel = DealListViewModel(repository)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Something went wrong. Please try again.", viewModel.error.value)

        viewModel.loadDeals()
        testDispatcher.scheduler.advanceUntilIdle()

        assertNull(viewModel.error.value)
        assertEquals(fakeDeals, viewModel.deals.value)
    }
}