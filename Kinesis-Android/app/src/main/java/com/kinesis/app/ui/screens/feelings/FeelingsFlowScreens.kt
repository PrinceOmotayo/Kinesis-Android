import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinesis.app.model.BirdState
import com.kinesis.app.model.KinesisViewModel
import com.kinesis.app.navigation.KinesisRoute
import com.kinesis.app.ui.components.*
import com.kinesis.app.ui.theme.KinesisTheme

@Composable
fun Screen14ComoEstaAgora(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val moods = listOf(
        "Difícil" to "Estou enfrentando um momento pesado, angústia ou vontade forte.",
        "Baixo" to "Sem energia, desanimado ou mais sensível hoje.",
        "Neutro" to "Seguindo o dia com equilíbrio e atenção.",
        "Bem" to "Leve, confiante e em paz com meus passos."
    )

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
                title = "Como você está agora?",
                subtitle = "Não existe resposta certa ou errada. Escolha o que mais se aproxima do seu momento.",
                onBack = onBack
            )
            moods.forEach { (mood, desc) ->
                val selected = vm.currentMood == mood
                KinesisCard(
                    borderColor = if (selected) c.ctaPrimary else c.border,
                    onClick = {
                        vm.selectMood(mood)
                        onNavigate(KinesisRoute.S15_B_MOTIVO_SENTIMENTO)
                    }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(mood, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = c.textPrimary)
                        Text("›", fontSize = 22.sp, color = c.ctaPrimary, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(desc, style = KinesisTheme.body, color = c.textSecondary)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Screen15MotivoSentimento(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val chips = listOf(
        "Pensamentos", "Situação em casa", "Solidão",
        "Gatilho", "Cansaço", "Vontade de recair", "Outro"
    )

    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            KinesisHeader(
                title = "O que fez você se sentir assim?",
                subtitle = "Sentimento escolhido: ${vm.currentMood}",
                onBack = onBack
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                chips.forEach { chip ->
                    val isSel = vm.selectedChips.contains(chip)
                    KinesisChip(label = chip, selected = isSel) {
                        if (isSel) vm.selectedChips.remove(chip) else vm.selectedChips.add(chip)
                    }
                }
            }

            OutlinedTextField(
                value = vm.currentReason,
                onValueChange = { vm.currentReason = it },
                label = { Text("O motivo (opcional)") },
                placeholder = { Text("Escreva livremente o que ocupa seu coração...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                shape = RoundedCornerShape(16.dp)
            )

            KinesisCard(containerColor = c.infoSoft) {
                Text(
                    "✦  Seu desabafo é 100% privativo.",
                    fontWeight = FontWeight.Bold,
                    color = c.teal
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    "Nada será compartilhado sem a sua escolha explícita na próxima tela.",
                    style = KinesisTheme.body,
                    color = c.textPrimary
                )
            }

            Spacer(Modifier.height(8.dp))
            KinesisPrimaryButton(
                text = "Continuar",
                onClick = { onNavigate(KinesisRoute.S16_C_SENTIMENTO_ATUALIZADO) }
            )
        }
    }
}

@Composable
fun Screen16SentimentoAtualizado(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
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
                title = "Sentimento atualizado",
                subtitle = "Obrigado por se escutar. Quer compartilhar isso com alguém?",
                onBack = onBack
            )

            KinesisCard(onClick = { onNavigate(KinesisRoute.S17_D_COMPARTILHAR_COMUNIDADE) }) {
                Text("1. Compartilhar com a comunidade", style = KinesisTheme.cardTitle, color = c.textPrimary)
                Spacer(Modifier.height(4.dp))
                Text("Publicar com seu apelido (${vm.userAlias}) e receber apoio de outros Elos.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard(onClick = { onNavigate(KinesisRoute.S19_F_AVISAR_FAMILIAR) }) {
                Text("2. Avisar um familiar da minha rede", style = KinesisTheme.cardTitle, color = c.textPrimary)
                Spacer(Modifier.height(4.dp))
                Text("Enviar um aviso acolhedor para seus contatos de confiança cadastrados.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard(onClick = { onNavigate(KinesisRoute.S21_H_LIGAR_INSTITUICAO) }) {
                Text("3. Ligar para uma instituição de apoio", style = KinesisTheme.cardTitle, color = c.textPrimary)
                Spacer(Modifier.height(4.dp))
                Text("Falar agora com CVV 188, CAPS, UBS ou emergência.", style = KinesisTheme.body, color = c.textSecondary)
            }

            KinesisCard(
                containerColor = c.infoSoft,
                borderColor = c.teal,
                onClick = {
                    vm.saveDiaryEntry("Guardado apenas no diário")
                    onNavigate(KinesisRoute.S23_J_REGISTRADO_DIARIO)
                }
            ) {
                Text("4. Só guardar no meu diário", style = KinesisTheme.cardTitle, color = c.teal)
                Spacer(Modifier.height(4.dp))
                Text("Manter este registro guardado apenas para você.", style = KinesisTheme.body, color = c.textPrimary)
            }
        }
    }
}

@Composable
fun Screen17CompartilharComunidade(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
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
                    title = "Compartilhar com a comunidade",
                    subtitle = "Você aparecerá apenas como ${vm.userAlias}.",
                    onBack = onBack
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    KinesisChip(
                        label = "Só o sentimento",
                        selected = !vm.shareWithReason
                    ) { vm.shareWithReason = false }
                    KinesisChip(
                        label = "Sentimento + motivo",
                        selected = vm.shareWithReason
                    ) { vm.shareWithReason = true }
                }

                KinesisCard {
                    Text("Prévia da publicação", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = c.teal)
                    Spacer(Modifier.height(8.dp))
                    Text("${vm.userAlias} • Agora", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    val previewText = if (vm.shareWithReason && vm.currentReason.isNotBlank()) {
                        "Hoje estou me sentindo ${vm.currentMood} (${vm.currentReason}), mas sigo firme."
                    } else {
                        "Hoje estou me sentindo ${vm.currentMood}. Seguindo um passo de cada vez com apoio."
                    }
                    Text(previewText, style = KinesisTheme.body, color = c.textSecondary)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisPrimaryButton(
                    text = "Compartilhar",
                    onClick = {
                        vm.publishToCommunity()
                        onNavigate(KinesisRoute.S18_E_COMUNIDADE_FEED)
                    }
                )
                KinesisSecondaryButton(text = "Voltar", onClick = onBack)
            }
        }
    }
}

@Composable
fun Screen18ComunidadeFeed(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var commentDraft by remember { mutableStateOf("") }
    var commentingPostId by remember { mutableStateOf<Int?>(null) }

    Scaffold(
        containerColor = c.bgScreen,
        bottomBar = { KinesisBottomNav(currentRoute = KinesisRoute.S18_COMUNIDADE_FEED, onNavigate = onNavigate) }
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
                title = "Comunidade",
                subtitle = "Conquistas e partilhas no seu ritmo.",
                onBack = onBack
            )

            KinesisCard(containerColor = c.infoSoft) {
                Text("Conquistas compartilhadas", style = KinesisTheme.cardTitle, color = c.teal)
                Text("Histórias reais para lembrar que você não caminha sozinho.", style = KinesisTheme.body, color = c.textPrimary)
            }

            vm.communityPosts.forEachIndexed { idx, post ->
                KinesisCard {
                    Text("${post.alias} • ${post.timeLabel}", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(6.dp))
                    Text(post.text, style = KinesisTheme.body, color = c.textSecondary)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        KinesisChip(
                            label = "♡ Apoiar (${post.supports})",
                            selected = post.supportedByMe
                        ) {
                            val toggled = !post.supportedByMe
                            vm.communityPosts[idx] = post.copy(
                                supportedByMe = toggled,
                                supports = if (toggled) post.supports + 1 else post.supports - 1
                            )
                        }
                        KinesisChip(
                            label = "Comentar (${post.comments.size})",
                            selected = commentingPostId == post.id
                        ) {
                            commentingPostId = if (commentingPostId == post.id) null else post.id
                        }
                    }
                    post.comments.forEach { comment ->
                        Spacer(Modifier.height(6.dp))
                        Text(comment, fontSize = 12.5.sp, color = c.teal)
                    }
                    if (commentingPostId == post.id) {
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = commentDraft,
                            onValueChange = { commentDraft = it },
                            label = { Text("Enviar palavra de apoio") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.height(6.dp))
                        KinesisPrimaryButton(
                            text = "Publicar comentário",
                            onClick = {
                                if (commentDraft.isNotBlank()) {
                                    vm.communityPosts[idx] = post.copy(
                                        comments = post.comments + "${vm.userAlias}: ${commentDraft.trim()}"
                                    )
                                    commentDraft = ""
                                    commentingPostId = null
                                }
                            },
                            containerColor = c.teal
                        )
                    }
                }
            }

            KinesisPrimaryButton(
                text = "+ Compartilhar meu momento",
                onClick = { onNavigate(KinesisRoute.S17_D_COMPARTILHAR_COMUNIDADE) },
                containerColor = c.teal
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun Screen19AvisarFamiliar(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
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
                title = "Avisar familiar",
                subtitle = "Escolha um ou mais contatos de confiança cadastrados.",
                onBack = onBack
            )

            vm.trustedContacts.forEach { contact ->
                val checked = vm.selectedContactIds.contains(contact.id)
                KinesisCard(
                    borderColor = if (checked) c.teal else c.border,
                    onClick = {
                        if (checked) vm.selectedContactIds.remove(contact.id)
                        else vm.selectedContactIds.add(contact.id)
                    }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = checked, onCheckedChange = null)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text("${contact.name} (${contact.relation})", style = KinesisTheme.cardTitle, color = c.textPrimary)
                            Text(contact.phone, style = KinesisTheme.subtitle, color = c.textSecondary)
                        }
                    }
                }
            }

            TextButton(onClick = { onNavigate(KinesisRoute.S29_N2_ADICIONAR_CONTATO) }) {
                Text("+ Gerenciar ou adicionar contato de confiança", color = c.teal, fontWeight = FontWeight.Bold)
            }

            OutlinedTextField(
                value = vm.customFamilyMessage,
                onValueChange = { vm.customFamilyMessage = it },
                label = { Text("Mensagem pronta (editável)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp)
            )

            KinesisPrimaryButton(
                text = "Enviar aviso",
                onClick = {
                    vm.saveDiaryEntry("Aviso enviado para familiar da rede")
                    onNavigate(KinesisRoute.S20_G_AVISO_ENVIADO)
                }
            )
        }
    }
}

@Composable
fun Screen20AvisoEnviado(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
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
                    title = "Aviso enviado",
                    subtitle = "Sua rede de apoio recebeu seu pedido de proximidade.",
                    onBack = onBack
                )
                KinesisCard(containerColor = c.infoSoft) {
                    Text("✓ Mensagem enviada com carinho", style = KinesisTheme.cardTitle, color = c.teal)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "\"${vm.customFamilyMessage}\"",
                        style = KinesisTheme.body,
                        color = c.textPrimary
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisPrimaryButton(
                    text = "Ligar agora",
                    onClick = {
                        vm.activeCallInstitution = vm.trustedContacts.firstOrNull()?.name ?: "Contato de Confiança"
                        vm.activeCallSubtitle = "Chamada direta com sua rede de apoio"
                        onNavigate(KinesisRoute.S22_I_LIGANDO)
                    }
                )
                KinesisSecondaryButton(
                    text = "Respiração guiada de 1 minuto",
                    onClick = {
                        vm.birdState = BirdState.GUIA_RESPIRACAO
                        onNavigate(KinesisRoute.S30_O_RESPIRACAO_GUIADA)
                    }
                )
                TextButton(
                    onClick = { onNavigate(KinesisRoute.S10_MINHA_JORNADA) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Voltar para minha jornada", color = c.teal)
                }
            }
        }
    }
}

@Composable
fun Screen21LigarInstituicao(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var showCapsGuide by remember { mutableStateOf(false) }

    val institutions = listOf(
        Triple("CVV • 188", "Centro de Valorização da Vida • Atendimento gratuito, sigiloso e 24h.", "Ligar 188"),
        Triple("CAPS / CAPS AD (SUS)", "Centro de Atenção Psicossocial • Procure a unidade pública mais próxima.", "Localizar unidade"),
        Triple("UBS", "Unidade Básica de Saúde mais próxima • Primeiro acolhimento gratuito.", "Localizar unidade"),
        Triple("SAMU • 192", "Serviço de Atendimento Móvel de Urgência • Emergência médica 24h.", "Ligar 192")
    )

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
                title = "Instituições de apoio",
                subtitle = "Acolhimento gratuito, humano e confidencial.",
                onBack = onBack
            )

            KinesisCard(containerColor = c.peachAlertBg, borderColor = c.ctaPrimary) {
                Text(
                    "Se estiver em perigo imediato ou emergência médica, acione o SAMU 192.",
                    fontWeight = FontWeight.Bold,
                    color = c.peachAlertText
                )
            }

            institutions.forEach { (name, desc, btnLabel) ->
                KinesisCard {
                    Text(name, style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(desc, style = KinesisTheme.body, color = c.textSecondary)
                    Spacer(Modifier.height(10.dp))

                    if (name.contains("CAPS")) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showCapsGuide = !showCapsGuide },
                            shape = RoundedCornerShape(10.dp),
                            color = c.infoSoft,
                            border = BorderStroke(1.dp, c.teal)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Rounded.HelpOutline, contentDescription = null, tint = c.teal, modifier = Modifier.size(20.dp))
                                    Text("Como acionar e conversar com o CAPS", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = c.teal)
                                }
                                Icon(
                                    imageVector = if (showCapsGuide) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = null,
                                    tint = c.teal
                                )
                            }
                        }

                        if (showCapsGuide) {
                            Spacer(Modifier.height(8.dp))
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(c.card, RoundedCornerShape(10.dp))
                                    .border(1.dp, c.border, RoundedCornerShape(10.dp))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text("💡 Guia Prático do CAPS AD (SUS):", style = KinesisTheme.cardTitle, fontSize = 13.sp, color = c.teal)
                                Text("• O que é o CAPS AD: Atendimento público e gratuito do SUS especializado em acolhimento para dependência de álcool, outras drogas e saúde mental.", style = KinesisTheme.body, fontSize = 12.sp, color = c.textPrimary)
                                Text("• Como encontrar a unidade: Procure a UBS (posto de saúde) mais próximo, consulte a Secretaria Municipal de Saúde ou ligue Disque Saúde 136.", style = KinesisTheme.body, fontSize = 12.sp, color = c.textPrimary)
                                Text("• Não precisa de encaminhamento médico: Você pode ir direto em horário comercial pedir acolhimento humanizado.", style = KinesisTheme.body, fontSize = 12.sp, color = c.textPrimary)
                                Text("• O que levar: Documento com foto, cartão do SUS (se tiver) e lista de remédios em uso.", style = KinesisTheme.body, fontSize = 12.sp, color = c.textPrimary)
                                Text("• Frases simples para falar na chegada: 'Estou com dificuldades e preciso conversar com a equipe de acolhimento', ou 'Quero ajuda para meu familiar com álcool/compulsão'.", style = KinesisTheme.body, fontSize = 12.sp, color = c.textPrimary)
                                Text("• O que esperar: Acolhimento inicial sem julgamentos, escuta com psicólogo/médico, projeto terapêutico individual e grupos de apoio. A família também pode pedir orientação.", style = KinesisTheme.body, fontSize = 12.sp, color = c.textPrimary)
                                Text("🚨 Em risco de vida ou crise médica grave, ligue imediatamente SAMU 192.", style = KinesisTheme.body, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = c.ctaPrimary)
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                    }

                    KinesisPrimaryButton(
                        text = btnLabel,
                        onClick = {
                            vm.activeCallInstitution = name
                            vm.activeCallSubtitle = desc
                            vm.saveDiaryEntry("Contato com $name")
                            onNavigate(KinesisRoute.S22_I_LIGANDO)
                        },
                        containerColor = if (name.contains("192")) c.ctaPrimary else c.teal
                    )
                }
            }
        }
    }
}

@Composable
fun Screen22Ligando(vm: KinesisViewModel, onNavigate: (String) -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(containerColor = c.bgScreen) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("CHAMADA ILUSTRATIVA", fontSize = 11.sp, letterSpacing = 2.sp, color = c.teal, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(24.dp))
                KinesisOrigamiBird(size = 124.dp, state = BirdState.POUSADO_CALMO)
                Spacer(Modifier.height(20.dp))
                Text(vm.activeCallInstitution, style = KinesisTheme.titleLarge, color = c.textPrimary)
                Spacer(Modifier.height(6.dp))
                Text(vm.activeCallSubtitle, style = KinesisTheme.subtitle, color = c.textSecondary)
                Spacer(Modifier.height(16.dp))
                Text("00:48 • Você não está sozinho", fontWeight = FontWeight.Bold, color = c.teal)
            }

            KinesisPrimaryButton(
                text = "Encerrar chamada",
                onClick = { onNavigate(KinesisRoute.S27_M_DEPOIS_DO_APOIO) },
                containerColor = Color(0xFFB91C1C)
            )
        }
    }
}

@Composable
fun Screen23RegistradoDiario(vm: KinesisViewModel, onNavigate: (String) -> Unit) {
    val c = KinesisTheme.colors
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
                    title = "Registrado no diário",
                    subtitle = "Seu sentimento e motivo foram guardados com segurança."
                )
                KinesisCard(containerColor = c.infoSoft) {
                    Text("Humor: ${vm.currentMood}", style = KinesisTheme.cardTitle, color = c.teal)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        vm.diaryEntries.firstOrNull()?.reason ?: "Registro salvo no seu espaço privado.",
                        style = KinesisTheme.body,
                        color = c.textPrimary
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisPrimaryButton(
                    text = "Ver meu diário",
                    onClick = { onNavigate(KinesisRoute.S24_HISTORICO_DIARIO) }
                )
                KinesisSecondaryButton(
                    text = "Voltar para minha jornada",
                    onClick = { onNavigate(KinesisRoute.S10_MINHA_JORNADA) }
                )
            }
        }
    }
}
