package com.kinesis.app.ui.screens.journey

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinesis.app.model.BirdState
import com.kinesis.app.model.JourneyTrack
import com.kinesis.app.model.KinesisViewModel
import com.kinesis.app.navigation.KinesisRoute
import com.kinesis.app.ui.components.*
import com.kinesis.app.ui.theme.*

@Composable
fun Screen10MinhaJornada(vm: KinesisViewModel, onNavigate: (String) -> Unit) {
    val c = KinesisTheme.colors
    val steps = if (vm.selectedTrack == JourneyTrack.PORNOGRAFIA) vm.pornSteps else vm.alcoholSteps

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            val skyBrush = if (c.isDark) {
                Brush.verticalGradient(
                    listOf(Color(0xFF091922), Color(0xFF102833), Color(0xFF18454E), Color(0xFF1E5B5E))
                )
            } else {
                Brush.verticalGradient(
                    listOf(Color(0xFFFFF8ED), Color(0xFFFDE6C2), Color(0xFFE3F2EA), Color(0xFFC5E5D9))
                )
            }
            drawRect(brush = skyBrush)

            val sunCenter = Offset(w * 0.78f, h * 0.20f)
            drawCircle(
                color = if (c.isDark) Color(0xFF9CD7C7).copy(alpha = 0.12f) else BrandWarmOrange.copy(alpha = 0.18f),
                radius = w * 0.24f,
                center = sunCenter
            )
            drawCircle(
                color = if (c.isDark) Color(0xFFF1F6F3).copy(alpha = 0.22f) else BrandWarmOrange.copy(alpha = 0.30f),
                radius = w * 0.13f,
                center = sunCenter
            )

            val cloudColor = if (c.isDark) Color.White.copy(alpha = 0.07f) else Color.White.copy(alpha = 0.72f)
            drawCircle(cloudColor, radius = 38f, center = Offset(w * 0.22f, h * 0.24f))
            drawCircle(cloudColor, radius = 28f, center = Offset(w * 0.30f, h * 0.245f))
            drawCircle(cloudColor, radius = 32f, center = Offset(w * 0.62f, h * 0.31f))

            val mountainPath = Path().apply {
                moveTo(0f, h * 0.50f)
                lineTo(w * 0.28f, h * 0.36f)
                lineTo(w * 0.54f, h * 0.48f)
                lineTo(w * 0.82f, h * 0.34f)
                lineTo(w, h * 0.46f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(
                mountainPath,
                color = if (c.isDark) Color(0xFF153B46) else Color(0xFFA7D1C2).copy(alpha = 0.65f)
            )

            drawLine(
                color = if (c.isDark) Color(0xFF9CD7C7).copy(alpha = 0.35f) else Color.White.copy(alpha = 0.78f),
                start = Offset(w * 0.28f, h * 0.38f),
                end = Offset(w * 0.29f, h * 0.54f),
                strokeWidth = 10f,
                cap = StrokeCap.Round
            )

            val hillBack = Path().apply {
                moveTo(0f, h * 0.56f)
                quadraticTo(w * 0.35f, h * 0.48f, w * 0.68f, h * 0.57f)
                quadraticTo(w * 0.85f, h * 0.61f, w, h * 0.54f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(
                hillBack,
                color = if (c.isDark) Color(0xFF1A4E55) else BrandTeal.copy(alpha = 0.22f)
            )

            val hillFront = Path().apply {
                moveTo(0f, h * 0.68f)
                quadraticTo(w * 0.42f, h * 0.60f, w * 0.76f, h * 0.69f)
                quadraticTo(w * 0.90f, h * 0.72f, w, h * 0.66f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(
                hillFront,
                color = if (c.isDark) Color(0xFF1E6168).copy(alpha = 0.65f) else BrandTeal.copy(alpha = 0.32f)
            )

            val trailPath = Path().apply {
                moveTo(w * 0.44f, h * 0.79f)
                cubicTo(w * 0.26f, h * 0.70f, w * 0.72f, h * 0.63f, w * 0.56f, h * 0.54f)
                cubicTo(w * 0.38f, h * 0.46f, w * 0.62f, h * 0.39f, w * 0.48f, h * 0.32f)
            }
            drawPath(
                path = trailPath,
                color = if (c.isDark) Color(0xFF9CD7C7) else BrandTeal,
                style = Stroke(
                    width = 7f,
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(16f, 12f), 0f)
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                KinesisHeader(
                    title = "Minha jornada",
                    subtitle = "${vm.selectedTrack.title} • Fase 1: O Despertar",
                    onBack = { onNavigate(KinesisRoute.S00_CATALOGO) },
                    trailingBadge = {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = c.card.copy(alpha = 0.94f),
                            border = BorderStroke(1.dp, c.border)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("✧ ${vm.resilienceXp} XP", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, color = c.teal)
                            }
                        }
                    }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onNavigate(KinesisRoute.S14_A_COMO_ESTA_AGORA) },
                        shape = RoundedCornerShape(13.dp),
                        color = c.card.copy(alpha = 0.95f),
                        border = BorderStroke(1.dp, c.border)
                    ) {
                        Text(
                            text = "♡ Atualizar sentimento",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = c.textPrimary
                        )
                    }
                    Surface(
                        modifier = Modifier.clickable {
                            vm.birdState = BirdState.DESCANSO_CHUVA
                            onNavigate(KinesisRoute.S31_CORAGEM_RECOMECAR)
                        },
                        shape = RoundedCornerShape(13.dp),
                        color = c.card.copy(alpha = 0.95f),
                        border = BorderStroke(1.dp, c.border)
                    ) {
                        Text(
                            text = "Recomeçar",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = c.teal
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                JourneyPlatformNode(
                    stepNumber = 3,
                    label = steps[2].title,
                    completed = vm.currentStepIndex >= 3,
                    active = vm.currentStepIndex == 2,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 28.dp, end = 52.dp),
                    onClick = {
                        vm.activeMissionStep = steps[2]
                        onNavigate(KinesisRoute.S13_MISSAO_ETAPA)
                    }
                )

                KinesisOrigamiBird(
                    size = 94.dp,
                    state = vm.birdState,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 18.dp, bottom = 28.dp)
                )

                JourneyPlatformNode(
                    stepNumber = 2,
                    label = steps[1].title,
                    completed = vm.currentStepIndex >= 2,
                    active = vm.currentStepIndex == 1,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 36.dp),
                    onClick = {
                        vm.activeMissionStep = steps[1]
                        onNavigate(KinesisRoute.S13_MISSAO_ETAPA)
                    }
                )

                JourneyPlatformNode(
                    stepNumber = 1,
                    label = steps[0].title,
                    completed = true,
                    active = false,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 18.dp, end = 48.dp),
                    onClick = {
                        vm.activeMissionStep = steps[0]
                        onNavigate(KinesisRoute.S13_MISSAO_ETAPA)
                    }
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                KinesisPrimaryButton(
                    text = "♡  Preciso de Você",
                    onClick = { onNavigate(KinesisRoute.S26_L_PRECISO_DE_VOCE) },
                    containerColor = c.ctaPrimary
                )
                KinesisBottomNav(
                    currentRoute = KinesisRoute.S10_MINHA_JORNADA,
                    onNavigate = onNavigate
                )
            }
        }
    }
}

@Composable
private fun JourneyPlatformNode(
    stepNumber: Int,
    label: String,
    completed: Boolean,
    active: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val c = KinesisTheme.colors
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.clickable { onClick() }
    ) {
        Surface(
            modifier = Modifier.size(if (active) 68.dp else 58.dp),
            shape = CircleShape,
            color = when {
                completed -> c.teal
                active -> c.card
                else -> c.card.copy(alpha = 0.78f)
            },
            border = BorderStroke(
                width = if (active) 4.dp else 2.dp,
                color = if (active) c.ctaPrimary else c.border
            )
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = if (completed) "✓" else "$stepNumber",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (completed) (if (c.isDark) Color(0xFF102833) else Color.White) else c.textPrimary
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = c.card.copy(alpha = 0.92f),
            border = BorderStroke(1.dp, c.border)
        ) {
            Text(
                text = label,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = c.textPrimary
            )
        }
    }
}

@Composable
fun Screen11TrilhaAlcool(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    TrackDetailTemplate(
        title = "Trilha Álcool",
        subtitle = "Etapas 1 a 3 + Conquista Desbloqueada • com atualização de sentimento",
        steps = vm.alcoholSteps,
        vm = vm,
        currentRoute = KinesisRoute.S11_TRILHA_ALCOOL,
        onSwitchTrack = {
            vm.selectedTrack = JourneyTrack.PORNOGRAFIA
            onNavigate(KinesisRoute.S12_TRILHA_PORNOGRAFIA)
        },
        switchLabel = "Alternar para Trilha Pornografia",
        onNavigate = onNavigate,
        onBack = onBack
    )
}

@Composable
fun Screen12TrilhaPornografia(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    TrackDetailTemplate(
        title = "Trilha Pornografia",
        subtitle = "Etapas 1 a 3 + Conquista Desbloqueada • com atualização de sentimento",
        steps = vm.pornSteps,
        vm = vm,
        currentRoute = KinesisRoute.S12_TRILHA_PORNOGRAFIA,
        onSwitchTrack = {
            vm.selectedTrack = JourneyTrack.ALCOOL
            onNavigate(KinesisRoute.S11_TRILHA_ALCOOL)
        },
        switchLabel = "Alternar para Trilha Álcool",
        onNavigate = onNavigate,
        onBack = onBack
    )
}

@Composable
private fun TrackDetailTemplate(
    title: String,
    subtitle: String,
    steps: List<com.kinesis.app.model.JourneyStep>,
    vm: KinesisViewModel,
    currentRoute: String,
    onSwitchTrack: () -> Unit,
    switchLabel: String,
    onNavigate: (String) -> Unit,
    onBack: () -> Unit
) {
    val c = KinesisTheme.colors
    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = { KinesisBottomNav(currentRoute = currentRoute, onNavigate = onNavigate) }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KinesisHeader(title = title, subtitle = subtitle, onBack = onBack)

            steps.forEach { step ->
                val done = vm.currentStepIndex >= step.number
                KinesisCard(
                    borderColor = if (done) c.teal else c.border,
                    onClick = {
                        vm.activeMissionStep = step
                        onNavigate(KinesisRoute.S13_MISSAO_ETAPA)
                    }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Etapa ${step.number} • ${step.title}",
                            style = KinesisTheme.cardTitle,
                            color = c.textPrimary
                        )
                        Text(
                            text = if (done) "Concluída ✓" else "Iniciar ›",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (done) c.teal else c.ctaPrimary
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(step.description, style = KinesisTheme.body, color = c.textSecondary)
                }
            }

            KinesisCard(containerColor = c.infoSoft, borderColor = c.teal) {
                Text("✦  Conquista Desbloqueada: Primeiro Voo", style = KinesisTheme.cardTitle, color = c.teal)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Você deu os primeiros passos com coragem e gentileza. Seu pássaro ganhou brilho nas asas.",
                    style = KinesisTheme.body,
                    color = c.textPrimary
                )
            }

            KinesisSecondaryButton(
                text = "Atualizar como estou me sentindo",
                onClick = { onNavigate(KinesisRoute.S14_A_COMO_ESTA_AGORA) }
            )

            TextButton(onClick = onSwitchTrack, modifier = Modifier.fillMaxWidth()) {
                Text(switchLabel, color = c.teal, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun Screen13MissaoEtapa(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val step = vm.activeMissionStep ?: vm.alcoholSteps[1]
    var c1 by remember { mutableStateOf(true) }
    var c2 by remember { mutableStateOf(false) }

    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                KinesisHeader(
                    title = step.title,
                    subtitle = "Missão Diária • Etapa ${step.number} • 45 segundos",
                    onBack = onBack
                )
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    KinesisOrigamiBird(size = 104.dp, state = BirdState.VOANDO)
                }
                Text(step.description, style = KinesisTheme.body, color = c.textPrimary)

                KinesisCard(onClick = { c1 = !c1 }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = c1, onCheckedChange = { c1 = it })
                        Spacer(Modifier.width(8.dp))
                        Text(step.check1, style = KinesisTheme.body, color = c.textPrimary)
                    }
                }
                KinesisCard(onClick = { c2 = !c2 }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = c2, onCheckedChange = { c2 = it })
                        Spacer(Modifier.width(8.dp))
                        Text(step.check2, style = KinesisTheme.body, color = c.textPrimary)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisPrimaryButton(
                    text = "Concluir e Avançar (+50 XP)",
                    onClick = {
                        vm.completeCurrentStep()
                        onNavigate(KinesisRoute.S10_MINHA_JORNADA)
                    }
                )
                KinesisSecondaryButton(
                    text = "Atualizar como estou me sentindo",
                    onClick = { onNavigate(KinesisRoute.S14_A_COMO_ESTA_AGORA) }
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 892)
@Composable
fun Preview10MinhaJornada() {
    KinesisAppTheme(darkTheme = false) {
        Screen10MinhaJornada(vm = KinesisViewModel(), onNavigate = {})
    }
}

@Composable
private fun FamiliarSupportHomeScreen(vm: KinesisViewModel, onNavigate: (String) -> Unit) {
    val c = KinesisTheme.colors

    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(c.bgScreen)
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Button(
                    onClick = { onNavigate(KinesisRoute.S26_L_PRECISO_DE_VOCE) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF26419),
                        contentColor = Color.White
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("♡ Aqui Comigo", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
                Spacer(Modifier.height(4.dp))
                KinesisBottomNav(currentRoute = KinesisRoute.S10_MINHA_JORNADA, onNavigate = onNavigate, userRole = "Familiar")
            }
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            KinesisHeader(
                title = "Guia do Familiar",
                subtitle = "Acolhimento, orientação prática e espaço de escuta sem julgamentos.",
                trailingBadge = {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = c.card.copy(alpha = 0.94f),
                        border = BorderStroke(1.dp, c.border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Favorite, contentDescription = null, tint = c.teal, modifier = Modifier.size(16.dp))
                            Text("Apoiador", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = c.teal)
                        }
                    }
                }
            )

            // Seção A: Meu Registro de Sentimentos (Familiar)
            KinesisCard(borderColor = c.teal) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.EditNote, contentDescription = null, tint = c.teal, modifier = Modifier.size(22.dp))
                    Text("Como você está se sentindo hoje?", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(4.dp))
                Text("Escreva livremente sobre suas preocupações, raiva, cansaço, medo ou culpa. Este espaço é só seu:", style = KinesisTheme.body, color = c.textSecondary)
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = vm.supporterInputText,
                    onValueChange = { vm.supporterInputText = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Ex.: Senti angústia com o comportamento de hoje, mas tentei manter a calma...") },
                    maxLines = 3,
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.height(8.dp))
                KinesisPrimaryButton(
                    text = "Registrar meu sentimento",
                    onClick = { vm.saveSupporterFeeling() },
                    containerColor = c.teal
                )

                if (vm.supporterFeelingEntries.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Text("Seus registros recentes:", style = KinesisTheme.cardTitle, fontSize = 12.5.sp, color = c.textSecondary)
                    Spacer(Modifier.height(6.dp))
                    vm.supporterFeelingEntries.take(3).forEach { entry ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            shape = RoundedCornerShape(10.dp),
                            color = c.infoSoft,
                            border = BorderStroke(1.dp, c.border)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(entry.dateLabel, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = c.teal)
                                Spacer(Modifier.height(2.dp))
                                Text(entry.text, style = KinesisTheme.body, fontSize = 12.5.sp, color = c.textPrimary)
                            }
                        }
                    }
                }
            }

            // Seção B: Instruções Práticas em Cards
            Text("Guia Prático de Convivência e Suporte:", style = KinesisTheme.cardTitle, fontSize = 14.sp, color = c.textPrimary)

            KinesisCard {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Forum, contentDescription = null, tint = c.teal, modifier = Modifier.size(20.dp))
                    Text("1. Como Conversar com Respeito", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(6.dp))
                Text("• Ouça com atenção sem julgar, acusar, irromper com ironias ou fazer ameaças.", style = KinesisTheme.body, color = c.textSecondary)
                Text("• Escolha momentos tranquilos e sóbrios para conversar.", style = KinesisTheme.body, color = c.textSecondary)
                Text("• Use frases acolhedoras na primeira pessoa: 'Estou aqui por você', 'Como posso te apoiar hoje?' em vez de apontar erros.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Handshake, contentDescription = null, tint = c.teal, modifier = Modifier.size(20.dp))
                    Text("2. Atitudes e Postura no Dia a Dia", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(6.dp))
                Text("• Não jogue fora bebidas/telas à força nem monitore de forma invasiva — a mudança precisa vir de dentro.", style = KinesisTheme.body, color = c.textSecondary)
                Text("• Não ceda a chantagens emocionais nem cubra consequências financeiras do uso.", style = KinesisTheme.body, color = c.textSecondary)
                Text("• Estabeleça limites gentis, firmes e combinados transparentes sobre o convívio em casa.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, tint = c.teal, modifier = Modifier.size(20.dp))
                    Text("3. Como Lidar com Recaídas", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(6.dp))
                Text("• Entenda a recaída como um sintoma do processo de recuperação, e não um fracasso pessoal seu ou dele.", style = KinesisTheme.body, color = c.textSecondary)
                Text("• Não puna, expulse ou humilhe. Aguarde a sobriedade, acolha e ajude a retomar o plano de cuidado.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.HealthAndSafety, contentDescription = null, tint = c.teal, modifier = Modifier.size(20.dp))
                    Text("4. Cuidados Específicos por Compulsão", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(6.dp))
                Text("• Dependência de Álcool: Atenção aos riscos médicos da síndrome de abstinência (tremores, alucinações). Procure suporte médico/UBS se necessário.", style = KinesisTheme.body, color = c.textSecondary)
                Text("• Compulsão por Pornografia: Trate o assunto com total discrição e respeito, evitando deboche ou constrangimento público.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard(containerColor = c.peachAlertBg, borderColor = c.ctaPrimary) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.SelfImprovement, contentDescription = null, tint = c.peachAlertText, modifier = Modifier.size(20.dp))
                    Text("5. Seu Autocuidado como Apoiador", style = KinesisTheme.cardTitle, color = c.peachAlertText)
                }
                Spacer(Modifier.height(6.dp))
                Text("Você não conseguirá ajudar ninguém se estiver física e emocionalmente esgotado(a). Reserve momentos do seu dia para seu descanso, lazer e silêncio. Lembre-se: o familiar também pode e deve procurar apoio no CAPS e em grupos de escuta.", style = KinesisTheme.body, color = c.textPrimary)
            }

            // Seção C: Atalho para Instituições de Apoio
            KinesisPrimaryButton(
                text = "Ver Instituições de Apoio (CAPS, UBS, CVV, SAMU)",
                onClick = { onNavigate(KinesisRoute.S21_H_LIGAR_INSTITUICAO) }
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}
