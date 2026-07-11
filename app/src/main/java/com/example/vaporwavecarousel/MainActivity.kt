package com.example.vaporwavecarousel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import kotlin.math.absoluteValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VaporwaveCarouselApp()
        }
    }
}

@Composable
fun VaporwaveCarouselApp() {
    val images = listOf(
        "https://picsum.photos/id/1015/800/600",
        "https://picsum.photos/id/1016/800/600",
        "https://picsum.photos/id/1018/800/600",
        "https://picsum.photos/id/1019/800/600",
        "https://picsum.photos/id/1025/800/600"
    )

    val pageCount = images.size
    val pagerState = rememberPagerState(pageCount = { pageCount })

    // Auto-scroll loop
    LaunchedEffect(key1 = pagerState) {
        while (true) {
            delay(3000)
            if (pageCount > 0) {
                val nextPage = (pagerState.currentPage + 1) % pageCount
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF120D26))
    ) {
        // Vaporwave Grid Background
        VaporwaveGrid(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
                .align(Alignment.BottomCenter)
        )

        // Main content layout
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Retro Vaporwave Title
            Column(
                modifier = Modifier
                    .padding(top = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "V A P O R W A V E",
                    style = TextStyle(
                        color = Color(0xFF00F0FF),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 8.sp
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "C A R O U S E L",
                    style = TextStyle(
                        color = Color(0xFFE040FB),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 6.sp
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(
                    color = Color(0xFFE040FB),
                    thickness = 2.dp,
                    modifier = Modifier.width(120.dp)
                )
            }

            // Carousel Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                HorizontalPager(
                    state = pagerState,
                    contentPadding = PaddingValues(horizontal = 64.dp),
                    modifier = Modifier.fillMaxWidth()
                ) { page ->
                    // Calculate relative page offset
                    val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction)
                    
                    // Transform values (scale and opacity)
                    val scale = 0.8f + (1f - 0.8f) * (1f - pageOffset.absoluteValue.coerceIn(0f, 1f))
                    val alpha = 0.5f + (1f - 0.5f) * (1f - pageOffset.absoluteValue.coerceIn(0f, 1f))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(350.dp)
                            .padding(horizontal = 8.dp)
                            .graphicsLayer {
                                scaleX = scale
                                scaleY = scale
                                this.alpha = alpha
                            }
                            .border(
                                width = 3.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(Color(0xFFE040FB), Color(0xFF00F0FF))
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B1437))
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            AsyncImage(
                                model = images[page],
                                contentDescription = "Vaporwave Carousel Image",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        }
                    }
                }
            }

            // Indicator & Navigation Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Dynamic Dot Indicators
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.height(16.dp)
                ) {
                    for (i in 0 until pageCount) {
                        val isActive = pagerState.currentPage == i
                        val width by animateDpAsState(
                            targetValue = if (isActive) 24.dp else 8.dp,
                            animationSpec = tween(durationMillis = 300),
                            label = "width"
                        )
                        val color by animateColorAsState(
                            targetValue = if (isActive) Color(0xFFE040FB) else Color(0xFF00F0FF).copy(alpha = 0.5f),
                            animationSpec = tween(durationMillis = 300),
                            label = "color"
                        )

                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .height(8.dp)
                                .width(width)
                                .clip(RoundedCornerShape(4.dp))
                                .background(color)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Aesthetic text accent
                Text(
                    text = "ＳＹＮＴＨＷＡＶＥ　ＥＤＩＴＩＯＮ",
                    style = TextStyle(
                        color = Color(0xFF00F0FF).copy(alpha = 0.7f),
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                    )
                )
            }
        }
    }
}

@Composable
fun VaporwaveGrid(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val gridColor = Color(0xFFE040FB).copy(alpha = 0.3f)

        // Draw horizontal lines (with simulated perspective: closer at top)
        val numHorizontalLines = 10
        for (i in 0..numHorizontalLines) {
            val progress = i.toFloat() / numHorizontalLines
            val y = height * (progress * progress)
            drawLine(
                color = gridColor,
                start = Offset(0f, y),
                end = Offset(width, y),
                strokeWidth = 2f
            )
        }

        // Draw vertical lines converging to horizon point (top center)
        val numVerticalLines = 16
        val horizonX = width / 2
        val horizonY = 0f

        for (i in 0..numVerticalLines) {
            val progress = i.toFloat() / numVerticalLines
            val startX = width * progress
            drawLine(
                color = gridColor,
                start = Offset(startX, height),
                end = Offset(horizonX + (startX - horizonX) * 0.1f, horizonY),
                strokeWidth = 2f
            )
        }
    }
}
