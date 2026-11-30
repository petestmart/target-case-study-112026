package com.target.targetcasestudy.data

import com.target.targetcasestudy.api.DealApiKtx
import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.data.deal.DealDao
import com.target.targetcasestudy.data.deal.toDeal
import com.target.targetcasestudy.data.deal.toEntity
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class DealRepositoryImpl @Inject constructor(
    private val api: DealApiKtx,
    private val dao: DealDao
) : DealRepository {

    override suspend fun getDeals(): List<Deal> {
        val cached = dao.getAllDeals()
        if (cached.isNotEmpty()) return cached.map { it.toDeal() }
        return api.retrieveDeals().deals.also { deals ->
            dao.insertDeals(deals.map { it.toEntity() })
        }
    }

    override suspend fun getDeal(dealId: Int): Deal {
        // Always fetch fresh from network for detail (description only on detail endpoint)
        return api.retrieveDeal(dealId).also { deal ->
            dao.insertDeal(deal.toEntity())
        }
    }
}