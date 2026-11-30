package com.target.targetcasestudy.data

import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.api.DealApiKtx
import javax.inject.Inject
import javax.inject.Singleton

interface DealRepository {
    suspend fun getDeals(): List<Deal>
    suspend fun getDeal(dealId: Int): Deal
}