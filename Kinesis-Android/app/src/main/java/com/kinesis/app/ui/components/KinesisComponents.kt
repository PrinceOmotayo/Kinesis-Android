package com.kinesis.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.AltRoute
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinesis.app.model.BirdState
import com.kinesis.app.navigation.KinesisRoute
import com.kinesis.app.ui.theme.*

@Composable
fun KinesisOrigamiBird(
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
    state: BirdState = BirdState.POUSADO_CALMO
) {
    val infiniteTransition = rememberInfiniteTransition(label = "birdAnim")

    val flapAngle by infiniteTransition.animateFloat(
        initialValue = if (state == BirdState.VOANDO) -14f else -3f,
        targetValue = if (state == BirdState.VOANDO) 12f else 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (state) {
                    BirdState.VOANDO -> 420
                    BirdState.GUIA_RESPIRACAO -> 4000
                    else -> 2200
                },
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wingFlap"
    )

    val breathScale by infiniteTransition.animateFloat(
        initialValue = if (state == BirdState.GUIA_RESPIRACAO) 0.88f else 0.98f,
        targetValue = if (state == BirdState.GUIA_RESPIRACAO) 1.14f else 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (state == BirdState.GUIA_RESPIRACAO) 4000 else 2400,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathScale"
    )

    val floatOffsetY by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    Canvas(modifier = modifier.size(size)) {
        val sx = this.size.width / 240f
        val sy = this.size.height / 210f
        val s = minOf(sx, sy)

        scale(scaleX = s * breathScale, scaleY = s * breathScale, pivot = center) {
            val yShift = if (state == BirdState.VOANDO || state == BirdState.POUSADO_CALMO) floatOffsetY else 0f

            if (state == BirdState.DESCANSO_CHUVA) {
                drawCircle(
                    color = Color(0xFF94A3B8).copy(alpha = 0.28f),
                    radius = 34f,
                    center = Offset(105f, 36f)
                )
                drawCircle(
                    color = Color(0xFF94A3B8).copy(alpha = 0.28f),
                    radius = 26f,
                    center = Offset(138f, 40f)
                )
                listOf(Offset(76f, 75f), Offset(164f, 82f), Offset(92f, 152f)).forEach { drop ->
                    drawLine(
                        color = Color(0xFF38BDF8).copy(alpha = 0.55f),
                        start = drop,
                        end = Offset(drop.x - 4f, drop.y + 12f),
                        strokeWidth = 2.5f
                    )
                }
            }

            rotate(degrees = flapAngle, pivot = Offset(118f, 62f + yShift)) {
                drawOrigamiPoly(
                    listOf(
                        Offset(82f, 22f + yShift),
                        Offset(146f, 56f + yShift),
                        Offset(118f, 62f + yShift)
                    ),
                    BrandIntenseOrange
                )
                drawOrigamiPoly(
                    listOf(
                        Offset(48f, 38f + yShift),
                        Offset(118f, 62f + yShift),
                        Offset(118f, 118f + yShift),
                        Offset(76f, 94f + yShift)
                    ),
                    BrandWarmOrange
                )
            }

            drawOrigamiPoly(
                listOf(
                    Offset(146f, 56f + yShift),
                    Offset(164f, 96f + yShift),
                    Offset(118f, 118f + yShift),
                    Offset(118f, 62f + yShift)
                ),
                BrandIntenseOrange
            )

            drawOrigamiPoly(
                listOf(
                    Offset(118f, 62f + yShift),
                    Offset(118f, 118f + yShift),
                    Offset(86f, 112f + yShift),
                    Offset(76f, 94f + yShift)
                ),
                BrandPetrolBlue
            )

            drawOrigamiPoly(
                listOf(
                    Offset(146f, 56f + yShift),
                    Offset(196f, 52f + yShift),
                    Offset(176f, 104f + yShift),
                    Offset(164f, 96f + yShift)
                ),
                BrandWarmOrange
            )

            drawOrigamiPoly(
                listOf(
                    Offset(196f, 52f + yShift),
                    Offset(218f, 64f + yShift),
                    Offset(192f, 72f + yShift)
                ),
                BrandTerracotta
            )

            drawOrigamiPoly(
                listOf(
                    Offset(118f, 118f + yShift),
                    Offset(176f, 104f + yShift),
                    Offset(114f, 144f + yShift)
                ),
                BrandTeal
            )

            drawOrigamiPoly(
                listOf(
                    Offset(118f, 118f + yShift),
                    Offset(114f, 144f + yShift),
                    Offset(68f, 184f + yShift),
                    Offset(96f, 138f + yShift)
                ),
                BrandPetrolBlue
            )

            drawOrigamiPoly(
                listOf(
                    Offset(114f, 144f + yShift),
                    Offset(106f, 168f + yShift),
                    Offset(82f, 174f + yShift)
                ),
                BrandTerracotta
            )
        }
    }
}

private fun DrawScope.drawOrigamiPoly(points: List<Offset>, fillColor: Color) {
    if (points.size < 3) return
    val path = Path().apply {
        moveTo(points[0].x, points[0].y)
        for (i in 1 until points.size) {
            lineTo(points[i].x, points[i].y)
        }
        close()
    }
    drawPath(path = path, color = fillColor)
    drawPath(
        path = path,
        color = BrandCream,
        style = Stroke(width = 2.2f, join = StrokeJoin.Round)
    )
}

@Composable
fun KinesisHeader(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    trailingBadge: (@Composable () -> Unit)? = null
) {
    val c = KinesisTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = if (onBack != null) Modifier.clickable { onBack() } else Modifier
            ) {
                if (onBack != null) {
                    Text(
                        text = "‹  ",
                        color = c.teal,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "K Í N E S I S",
                    color = c.teal,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.4.sp
                )
            }
            if (trailingBadge != null) {
                trailingBadge()
            } else {
                KinesisOrigamiBird(size = 34.dp)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        val formattedTitle = if (title.endsWith(".") || title.endsWith("?")) title else "$title."
        Text(
            text = formattedTitle,
            style = KinesisTheme.titleLarge,
            color = c.textPrimary
        )
        if (subtitle != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = KinesisTheme.subtitle,
                color = c.textSecondary
            )
        }
    }
}

@Composable
fun KinesisCard(
    modifier: Modifier = Modifier,
    containerColor: Color? = null,
    borderColor: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = KinesisTheme.colors
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        shape = RoundedCornerShape(16.dp),
        color = containerColor ?: c.card,
        border = BorderStroke(1.dp, borderColor ?: c.border)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun KinesisPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color? = null
) {
    val c = KinesisTheme.colors
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(13.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor ?: c.ctaPrimary,
            contentColor = Color.White
        )
    ) {
        Text(
            text = text,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun KinesisSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = KinesisTheme.colors
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(13.dp),
        border = BorderStroke(1.5.dp, c.teal),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = c.card.copy(alpha = 0.92f),
            contentColor = c.teal
        )
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun KinesisChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val c = KinesisTheme.colors
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) c.teal else c.card)
            .border(1.dp, if (selected) c.teal else c.border, RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            color = if (selected) (if (c.isDark) Color(0xFF102833) else Color.White) else c.textPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

data class NavTabItem(val icon: ImageVector, val label: String, val route: String)

@Composable
fun KinesisBottomNav(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    userRole: String = "Elo"
) {
    val c = KinesisTheme.colors
    val tabs = if (userRole == "Familiar") {
        listOf(
            NavTabItem(Icons.Rounded.Home, "Início", KinesisRoute.S10_MINHA_JORNADA),
            NavTabItem(Icons.Rounded.Phone, "Emergência", KinesisRoute.S21_H_LIGAR_INSTITUICAO),
            NavTabItem(Icons.Rounded.Favorite, "Comunidade", KinesisRoute.S18_E_COMUNIDADE_FEED),
            NavTabItem(Icons.Rounded.Person, "Perfil", KinesisRoute.S32_PERFIL_FAMILIA)
        )
    } else {
        listOf(
            NavTabItem(Icons.Rounded.Home, "Início", KinesisRoute.S10_MINHA_JORNADA),
            NavTabItem(Icons.AutoMirrored.Rounded.AltRoute, "Jornada", KinesisRoute.S11_TRILHA_ALCOOL),
            NavTabItem(Icons.AutoMirrored.Rounded.MenuBook, "Diário", KinesisRoute.S24_K1_HISTORICO_DIARIO),
            NavTabItem(Icons.Rounded.Favorite, "Comunidade", KinesisRoute.S18_E_COMUNIDADE_FEED),
            NavTabItem(Icons.Rounded.Person, "Perfil", KinesisRoute.S32_PERFIL_FAMILIA)
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .shadow(8.dp, RoundedCornerShape(32.dp)),
        shape = RoundedCornerShape(32.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEach { tab ->
                val active = currentRoute == tab.route
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onNavigate(tab.route) }
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.label,
                        tint = if (active) Color(0xFF1D6368) else Color(0xFF64748B),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = tab.label,
                        fontSize = 11.sp,
                        color = if (active) Color(0xFF1D6368) else Color(0xFF64748B),
                        fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
