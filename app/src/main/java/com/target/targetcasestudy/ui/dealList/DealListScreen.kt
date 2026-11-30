package com.target.targetcasestudy.ui.dealList

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.target.targetcasestudy.api.Deal
import com.target.targetcasestudy.ui.components.AppScaffold
import com.target.targetcasestudy.ui.components.ErrorView
import com.target.targetcasestudy.ui.components.ShimmerDealItem

@Composable
fun DealListScreen(
  modifier: Modifier = Modifier,
  onDealClick: (Int) -> Unit = {},
  viewModel: DealListViewModel = hiltViewModel()
) {
  val deals by viewModel.deals.collectAsState()
  val isLoading by viewModel.isLoading.collectAsState()
  val error by viewModel.error.collectAsState()

  AppScaffold(title = "List") {
    LazyColumn(modifier = modifier.fillMaxSize()) {
      when {
        isLoading -> {
          item { repeat(6) {
            ShimmerDealItem()
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          }}
        }
        error != null -> {
          item {
            Box(
              modifier = Modifier.fillParentMaxSize(),
              contentAlignment = Alignment.Center
            ) {
              ErrorView(message = error!!, onRetry = { viewModel.loadDeals() })
            }
          }
        }
        else -> {
          items(items = deals) { deal ->
            DealItem(deal = deal, onClick = { onDealClick(deal.id) })
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun DealItem(deal: Deal, onClick: () -> Unit = {}) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onClick() }
      .padding(12.dp),
    verticalAlignment = Alignment.Top
  ) {
    GlideImage(
      model = deal.imageUrl,
      contentDescription = deal.title,
      modifier = Modifier
        .size(100.dp)
        .clip(RoundedCornerShape(8.dp))
    )
    Column(
      modifier = Modifier
        .padding(start = 12.dp)
        .fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
      // Price row: sale price (or regular price) + "reg. $X" if on sale
      Row(verticalAlignment = Alignment.Bottom) {
        val displayPrice = deal.salePrice ?: deal.regularPrice
        Text(
          text = displayPrice.displayString,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.Bold,
          fontSize = 18.sp
        )
        if (deal.salePrice != null) {
          Text(
            text = " reg. ${deal.regularPrice.displayString}",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp,
          )
        }
      }
      if (deal.fulfillment != null) {
        Text(text = deal.fulfillment, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
      }
      Text(text = deal.title, color = MaterialTheme.colorScheme.onSurface, fontSize = 15.sp)
      Text(
        text = buildAnnotatedString {
          withStyle(SpanStyle(color = MaterialTheme.colorScheme.secondary)) {
            append(deal.availability ?: "In stock")
          }
          withStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurfaceVariant)) {
            append(" in aisle ${deal.aisle}")
          }
        },
        fontSize = 13.sp
      )
    }
  }
}