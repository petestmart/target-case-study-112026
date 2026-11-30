package com.target.targetcasestudy

import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.api.Price
import com.target.targetcasestudy.data.DealRepository
import com.target.targetcasestudy.ui.dealDetail.DealDetailViewModel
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
class DealDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: DealRepository
    private lateinit var viewModel: DealDetailViewModel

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
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loads deal successfully`() = runTest {
        coEvery { repository.getDeal(1) } returns fakeDeal
        viewModel = DealDetailViewModel(repository)

        viewModel.loadDeal(1)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(fakeDeal, viewModel.deal.value)
        assertTrue(!viewModel.isLoading.value)
        assertNull(viewModel.error.value)
    }

    @Test
    fun `sets error state on failure`() = runTest {
        coEvery { repository.getDeal(1) } throws RuntimeException("Network error")
        viewModel = DealDetailViewModel(repository)

        viewModel.loadDeal(1)
        testDispatcher.scheduler.advanceUntilIdle()

        assertNull(viewModel.deal.value)
        assertTrue(!viewModel.isLoading.value)
        assertEquals("Something went wrong. Please try again.", viewModel.error.value)
    }

    @Test
    fun `retry clears error and loads deal`() = runTest {
        coEvery { repository.getDeal(1) } throws RuntimeException("fail") andThen fakeDeal
        viewModel = DealDetailViewModel(repository)

        viewModel.loadDeal(1)
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals("Something went wrong. Please try again.", viewModel.error.value)

        viewModel.loadDeal(1)
        testDispatcher.scheduler.advanceUntilIdle()
        assertNull(viewModel.error.value)
        assertEquals(fakeDeal, viewModel.deal.value)
    }
}