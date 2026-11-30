package com.target.targetcasestudy.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerDealItem() {
    val widthPx = with(LocalDensity.current) {
        LocalConfiguration.current.screenWidthDp.dp.toPx()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val xPosition = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = widthPx,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1300, delayMillis = 300, easing = LinearEasing)
        ),
        label = "shimmerX"
    )

    val shimmerColors = listOf(
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.18f),
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
    )
    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(xPosition.value - widthPx * 0.3f, 0f),
        end = Offset(xPosition.value, 0f)
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
    ) {
        // Thumbnail placeholder
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(brush = brush, shape = RoundedCornerShape(4.dp))
        )
        Column(
            modifier = Modifier
                .padding(start = 12.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Price line
            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(18.dp)
                    .background(brush = brush, shape = RoundedCornerShape(4.dp))
            )
            // Fulfillment line
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(12.dp)
                    .background(brush = brush, shape = RoundedCornerShape(4.dp))
            )
            // Title line 1
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(15.dp)
                    .background(brush = brush, shape = RoundedCornerShape(4.dp))
            )
            // Title line 2
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(15.dp)
                    .background(brush = brush, shape = RoundedCornerShape(4.dp))
            )
            // Availability line
            Box(
                modifier = Modifier
                    .width(120.dp)
                    .height(13.dp)
                    .background(brush = brush, shape = RoundedCornerShape(4.dp))
            )
        }
    }
}