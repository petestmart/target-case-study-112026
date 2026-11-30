package com.target.targetcasestudy.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerDealDetail() {
    val widthPx = with(LocalDensity.current) {
        LocalConfiguration.current.screenWidthDp.dp.toPx()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val xPosition by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = widthPx,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1300, delayMillis = 300, easing = LinearEasing)
        ),
        label = "shimmerX"
    )

    val shimmerColors = listOf(
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
    )
    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(xPosition - widthPx * 0.3f, 0f),
        end = Offset(xPosition, 0f)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // Image placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(brush = brush)
        )
        HorizontalDivider()
        // Price + fulfillment section
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            // Title
            Box(modifier = Modifier.fillMaxWidth().height(20.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
            Box(modifier = Modifier.fillMaxWidth(0.6f).height(20.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
            Spacer(modifier = Modifier.height(4.dp))
            // Price
            Box(modifier = Modifier.width(100.dp).height(22.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
            // Fulfillment
            Box(modifier = Modifier.width(60.dp).height(14.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
        }
        HorizontalDivider()
        // Product details section
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            // "Product details" heading
            Box(modifier = Modifier.width(130.dp).height(18.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
            Spacer(modifier = Modifier.height(4.dp))
            // Description lines
            repeat(5) {
                Box(modifier = Modifier.fillMaxWidth().height(14.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
            }
            Box(modifier = Modifier.fillMaxWidth(0.5f).height(14.dp).background(brush = brush, shape = RoundedCornerShape(4.dp)))
        }
    }
}