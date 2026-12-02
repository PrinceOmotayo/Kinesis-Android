package com.kinesis.app.ui.screens.support

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinesis.app.model.BirdState
import com.kinesis.app.model.KinesisViewModel
import com.kinesis.app.model.TrustedContact
import com.kinesis.app.navigation.KinesisRoute
import com.kinesis.app.ui.components.*
import com.kinesis.app.ui.theme.KinesisTheme

@Composable
fun Screen24HistoricoDiario(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = { KinesisBottomNav(currentRoute = KinesisRoute.S24_HISTORICO_DIARIO, onNavigate = onNavigate) }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KinesisHeader(
                title = "Meu diário",
                subtitle = "Um espaço só seu, para se escutar.",
                onBack = onBack
            )

            KinesisPrimaryButton(
                text = "+ Novo registro de sentimento",
                onClick = { onNavigate(KinesisRoute.S14_A_COMO_ESTA_AGORA) }
            )

            vm.diaryEntries.forEach { entry ->
                KinesisCard(onClick = {
                    vm.selectedDiaryEntry = entry
                    onNavigate(KinesisRoute.S25_K2_VER_REGISTRO)
                }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(entry.dateLabel, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = c.teal)
                        Text(entry.mood, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = c.ctaPrimary)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(entry.reason, style = KinesisTheme.body, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(entry.actionTaken, fontSize = 12.sp, color = c.textSecondary)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun Screen25VerRegistro(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val entry = vm.selectedDiaryEntry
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
                    title = "Registro privado",
                    subtitle = entry.dateLabel,
                    onBack = onBack
                )
                KinesisCard {
                    Text("Como eu estava: ${entry.mood}", style = KinesisTheme.cardTitle, color = c.ctaPrimary)
                    Spacer(Modifier.height(10.dp))
                    Text(entry.reason, style = KinesisTheme.body, color = c.textPrimary)
                    Spacer(Modifier.height(12.dp))
                    Text("Ação realizada: ${entry.actionTaken}", fontSize = 12.5.sp, color = c.teal, fontWeight = FontWeight.SemiBold)
                }
            }
            KinesisSecondaryButton("Voltar ao diário", onClick = { onNavigate(KinesisRoute.S24_HISTORICO_DIARIO) })
        }
    }
}

@Composable
fun Screen26PrecisoDeVoce(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    // Launcher de permissão de chamada
    val callPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        val intent = if (isGranted) {
            Intent(Intent.ACTION_CALL, Uri.parse("tel:192"))
        } else {
            Intent(Intent.ACTION_DIAL, Uri.parse("tel:192"))
        }
        context.startActivity(intent)
    }

    // Animação infinita de pulsação de sirene vermelha
    val infiniteTransition = rememberInfiniteTransition(label = "sirenPulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 16f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseRadius"
    )

    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = { KinesisBottomNav(currentRoute = KinesisRoute.S26_L_PRECISO_DE_VOCE, onNavigate = onNavigate, userRole = vm.userRole) }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            KinesisHeader(
                title = "Aqui Comigo",
                subtitle = "Apoio Imediato e Prevenção de Crise",
                onBack = onBack
            )

            // REQUISITO 6: Botão de Emergência (SAMU 192) em Estilo Sirene / Pânico
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = "Botão de emergência, ligar para o SAMU 192" }
                    .border(
                        width = 3.dp,
                        color = Color(0xFFDC2626).copy(alpha = 0.8f),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        vm.activeCallInstitution = "SAMU • 192"
                        vm.activeCallSubtitle = "Emergência médica de urgência 24h"
                        vm.saveDiaryEntry("Acionou emergência SAMU 192")
                        callPermissionLauncher.launch(android.Manifest.permission.CALL_PHONE)
                    },
                color = Color(0xFFDC2626),
                shape = RoundedCornerShape(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(64.dp),
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.20f),
                            border = BorderStroke(pulseRadius.dp, Color.White.copy(alpha = 0.60f))
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Emergency,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                        Text(
                            text = "EMERGÊNCIA • SAMU 192",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "Toque para ligar imediatamente ao socorro médico do SUS",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.90f)
                        )
                    }
                }
            }

            Text("Outras Opções de Suporte e Acolhimento:", style = KinesisTheme.cardTitle, fontSize = 13.sp, color = c.textSecondary)

            KinesisCard(onClick = { onNavigate(KinesisRoute.S19_F_AVISAR_FAMILIAR) }) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.Favorite, contentDescription = null, tint = c.teal, modifier = Modifier.size(22.dp))
                    Text("Acionar minha rede de apoio", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(4.dp))
                Text("Avisar um familiar ou amigo de confiança cadastrado.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard(onClick = { onNavigate(KinesisRoute.S17_D_COMPARTILHAR_COMUNIDADE) }) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.Group, contentDescription = null, tint = c.teal, modifier = Modifier.size(22.dp))
                    Text("Falar com a comunidade", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(4.dp))
                Text("Compartilhar como está se sentindo com seu apelido anônimo.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard(onClick = { onNavigate(KinesisRoute.S21_H_LIGAR_INSTITUICAO) }) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.PhoneInTalk, contentDescription = null, tint = c.teal, modifier = Modifier.size(22.dp))
                    Text("Falar com o CVV • 188 / CAPS AD", style = KinesisTheme.cardTitle, color = c.textPrimary)
                }
                Spacer(Modifier.height(4.dp))
                Text("Apoio emocional gratuito 24h, CAPS e guias de acolhimento.", style = KinesisTheme.body, color = c.textSecondary)
            }
        }
    }
}

@Composable
fun Screen27DepoisDoApoio(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val options = listOf("Bem", "Neutro", "Baixo", "Difícil")
    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                KinesisHeader(
                    title = "Como você está agora?",
                    subtitle = "Depois do apoio, observe seu corpo com gentileza.",
                    onBack = onBack
                )
                options.forEach { mood ->
                    KinesisCard(
                        borderColor = if (vm.currentMood == mood) c.teal else c.border,
                        onClick = {
                            vm.selectMood(mood)
                            vm.saveDiaryEntry("Check-in após apoio")
                            onNavigate(KinesisRoute.S24_HISTORICO_DIARIO)
                        }
                    ) {
                        Text(mood, style = KinesisTheme.cardTitle, color = c.textPrimary)
                    }
                }
            }
            KinesisSecondaryButton(
                text = "Voltar ao diário",
                onClick = { onNavigate(KinesisRoute.S24_HISTORICO_DIARIO) }
            )
        }
    }
}

@Composable
fun Screen28ContatosConfianca(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KinesisHeader(
                title = "Contatos de confiança",
                subtitle = "Pessoas escolhidas por você para estarem por perto.",
                onBack = onBack
            )

            vm.trustedContacts.forEach { contact ->
                KinesisCard {
                    Text("${contact.name} • ${contact.relation}", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(contact.phone, style = KinesisTheme.body, color = c.teal, fontWeight = FontWeight.Bold)
                    Text("Quando avisar: ${contact.whenNotify}", fontSize = 12.sp, color = c.textSecondary)
                }
            }

            KinesisPrimaryButton(
                text = "+ Adicionar contato de confiança",
                onClick = { onNavigate(KinesisRoute.S29_N2_ADICIONAR_CONTATO) }
            )
        }
    }
}

@Composable
fun Screen29AdicionarContato(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var name by remember { mutableStateOf("") }
    var relation by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var whenNotify by remember { mutableStateOf("Quando eu estiver Difícil") }

    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                KinesisHeader(
                    title = "Adicionar contato",
                    subtitle = "Cadastre alguém de confiança na sua rede.",
                    onBack = onBack
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nome") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                OutlinedTextField(
                    value = relation,
                    onValueChange = { relation = it },
                    label = { Text("Parentesco ou vínculo") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Telefone") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                OutlinedTextField(
                    value = whenNotify,
                    onValueChange = { whenNotify = it },
                    label = { Text("Quando avisar") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
            }

            KinesisPrimaryButton(
                text = "Salvar contato",
                onClick = {
                    if (name.isNotBlank()) {
                        val newId = vm.trustedContacts.size + 1
                        vm.trustedContacts.add(
                            TrustedContact(
                                id = newId,
                                name = name.trim(),
                                relation = relation.ifBlank { "Apoio" },
                                phone = phone.ifBlank { "(11) 97777-0000" },
                                whenNotify = whenNotify
                            )
                        )
                        vm.selectedContactIds.add(newId)
                    }
                    onNavigate(KinesisRoute.S28_N1_CONTATOS_CONFIANCA)
                }
            )
        }
    }
}

@Composable
fun Screen30RespiracaoGuiada(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            KinesisHeader(
                title = "Respiração guiada",
                subtitle = "Acompanhe as asas do Kínesis por 1 minuto (4s inspire • 4s segure • 6s solte).",
                onBack = onBack
            )

            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(240.dp)) {
                Surface(
                    modifier = Modifier.size(210.dp),
                    shape = RoundedCornerShape(105.dp),
                    color = c.infoSoft
                ) {}
                KinesisOrigamiBird(size = 148.dp, state = BirdState.GUIA_RESPIRACAO)
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisCard(containerColor = c.infoSoft) {
                    Text(
                        "A onda sempre passa. Você não precisa lutar contra o pensamento — apenas respire.",
                        style = KinesisTheme.body,
                        color = c.textPrimary
                    )
                }
                KinesisPrimaryButton(
                    text = "Concluir respiração (+20 XP)",
                    onClick = {
                        vm.resilienceXp += 20
                        vm.birdState = BirdState.POUSADO_CALMO
                        onNavigate(KinesisRoute.S27_M_DEPOIS_DO_APOIO)
                    },
                    containerColor = c.teal
                )
            }
        }
    }
}

@Composable
fun Screen31CoragemRecomecar(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val triggers = listOf("Estresse", "Solidão", "Ambiente", "Cansaço")
    var selectedTrigger by remember { mutableStateOf("Estresse") }

    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                KinesisHeader(
                    title = "Coragem pra recomeçar",
                    subtitle = "Todo voo tem dias de tempestade. Uma queda não apaga a distância que você já voou.",
                    onBack = onBack
                )
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    KinesisOrigamiBird(size = 128.dp, state = BirdState.DESCANSO_CHUVA)
                }
                Text("O que pesou ontem? (Sem julgamento)", style = KinesisTheme.cardTitle, color = c.textPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    triggers.forEach { t ->
                        KinesisChip(label = t, selected = selectedTrigger == t) { selectedTrigger = t }
                    }
                }
            }

            KinesisPrimaryButton(
                text = "Registrar e Retomar Voo",
                onClick = {
                    vm.currentMood = "Recomeçando"
                    vm.currentReason = "Gatilho identificado: $selectedTrigger"
                    vm.saveDiaryEntry("Recomeço acolhido sem culpa")
                    vm.birdState = BirdState.POUSADO_CALMO
                    onNavigate(KinesisRoute.S10_MINHA_JORNADA)
                }
            )
        }
    }
}

@Composable
fun Screen32PerfilFamilia(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = { KinesisBottomNav(currentRoute = KinesisRoute.S32_PERFIL_FAMILIA, onNavigate = onNavigate) }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KinesisHeader(
                title = "Perfil e Rede",
                subtitle = "${vm.userAlias} • Papel: ${vm.userRole}",
                onBack = onBack
            )

            KinesisCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Modo Escuro", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Switch(checked = vm.isDarkMode, onCheckedChange = { vm.isDarkMode = it })
                }
            }

            KinesisCard {
                Text("Preferências e privacidade", style = KinesisTheme.cardTitle, color = c.textPrimary)
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Exibir apenas apelido na comunidade", style = KinesisTheme.body, color = c.textSecondary)
                    Switch(checked = vm.prefShowAliasOnly, onCheckedChange = { vm.prefShowAliasOnly = it })
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Permitir avisos para rede familiar", style = KinesisTheme.body, color = c.textSecondary)
                    Switch(checked = vm.prefAllowFamilyAlerts, onCheckedChange = { vm.prefAllowFamilyAlerts = it })
                }
                Spacer(Modifier.height(6.dp))
                KinesisSecondaryButton(
                    text = "Gerenciar contatos de confiança (${vm.trustedContacts.size})",
                    onClick = { onNavigate(KinesisRoute.S28_N1_CONTATOS_CONFIANCA) }
                )
            }

            KinesisCard(containerColor = c.infoSoft) {
                Text("♡  Rede de apoio da família", style = KinesisTheme.cardTitle, color = c.teal)
                Spacer(Modifier.height(6.dp))
                Text("• Guias práticos para familiares e amigos", style = KinesisTheme.body, color = c.textPrimary)
                Text("• Conversa acolhedora sem cobrança", style = KinesisTheme.body, color = c.textPrimary)
                Text("• Limites saudáveis e autocuidado", style = KinesisTheme.body, color = c.textPrimary)
                Text("• Meu check-in emocional como apoiador", style = KinesisTheme.body, color = c.textPrimary)
            }

            KinesisCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Kinesis Plus", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = c.peachAlertBg
                    ) {
                        Text(
                            "Serviços ilustrativos",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = c.peachAlertText
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    "Relatórios aprofundados de gatilhos, trilhas temáticas extras e grupos mediados de apoio familiar (serviços ilustrativos).",
                    style = KinesisTheme.body,
                    color = c.textSecondary
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun Screen33KinesisPlus(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = { KinesisBottomNav(currentRoute = KinesisRoute.S32_PERFIL_FAMILIA, onNavigate = onNavigate, userRole = vm.userRole) }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            KinesisHeader(
                title = "Kinesis Plus",
                subtitle = "Acompanhamento direcionado exclusivo com profissionais da saúde.",
                onBack = onBack
            )
            KinesisCard(borderColor = c.teal) {
                Text("🏥 Triagem & Encaminhamento Direcionado", style = KinesisTheme.cardTitle, color = c.textPrimary)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Acompanhamento e suporte profissional especializado em saúde mental, psicoterapia e prevenção de recaídas.",
                    style = KinesisTheme.body,
                    color = c.textSecondary
                )
            }
        }
    }
}
