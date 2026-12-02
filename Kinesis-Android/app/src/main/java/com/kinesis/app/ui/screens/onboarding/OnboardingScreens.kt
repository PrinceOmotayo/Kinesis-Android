package com.kinesis.app.ui.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinesis.app.model.BirdState
import com.kinesis.app.model.JourneyTrack
import com.kinesis.app.model.KinesisViewModel
import com.kinesis.app.navigation.KinesisRoute
import com.kinesis.app.ui.components.*
import com.kinesis.app.ui.theme.BrandCream
import com.kinesis.app.ui.theme.BrandTypographyBlue
import com.kinesis.app.ui.theme.KinesisAppTheme
import com.kinesis.app.ui.theme.KinesisTheme

@Composable
fun Screen00Catalog(vm: KinesisViewModel, onNavigate: (String) -> Unit) {
    val c = KinesisTheme.colors
    Scaffold(containerColor = c.bgScreen) { pad ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            item {
                KinesisHeader(
                    title = "Mapa de Telas",
                    subtitle = "Todas as 33 telas (00 a 32) do KÍNESIS prontas e conectadas."
                )
                KinesisCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Aparência do App", style = KinesisTheme.cardTitle, color = c.textPrimary)
                            Text(
                                if (vm.isDarkMode) "Tema Escuro ativo (#102833)" else "Tema Claro ativo (#F3EFE3)",
                                style = KinesisTheme.subtitle,
                                color = c.textSecondary
                            )
                        }
                        Switch(
                            checked = vm.isDarkMode,
                            onCheckedChange = { vm.isDarkMode = it }
                        )
                    }
                }
            }
            items(KinesisRoute.allScreens) { item ->
                KinesisCard(onClick = { onNavigate(item.route) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${if (vm.isDarkMode) "ESCURO | " else ""}${item.code} • ${item.group}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = c.teal
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.title,
                                style = KinesisTheme.cardTitle,
                                color = c.textPrimary
                            )
                        }
                        Text("›", fontSize = 22.sp, color = c.ctaPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun Screen01Splash(vm: KinesisViewModel, onNavigate: (String) -> Unit) {
    val c = KinesisTheme.colors
    val bgBrush = if (c.isDark) {
        Brush.verticalGradient(listOf(Color(0xFF0B1E28), Color(0xFF102833)))
    } else {
        Brush.verticalGradient(listOf(BrandCream, Color(0xFFF7EFE0)))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgBrush)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = { onNavigate(KinesisRoute.S00_CATALOGO) }) {
                Text("Telas 00–32", color = c.teal, fontWeight = FontWeight.Bold)
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(210.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE18D3B).copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                KinesisOrigamiBird(size = 156.dp, state = BirdState.VOANDO)
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "K Í N E S I S",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 8.sp,
                color = if (c.isDark) c.textPrimary else BrandTypographyBlue
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "APOIO PARA SEGUIR E CORAGEM PRA RECOMEÇAR",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.3.sp,
                textAlign = TextAlign.Center,
                color = if (c.isDark) c.textSecondary else BrandTypographyBlue
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            KinesisPrimaryButton(
                text = "Começar minha jornada",
                onClick = { onNavigate(KinesisRoute.S02_BOAS_VINDAS) }
            )
            KinesisSecondaryButton(
                text = "Já tenho conta",
                onClick = { onNavigate(KinesisRoute.S03_LOGIN) }
            )
        }
    }
}

@Composable
fun Screen02BoasVindas(onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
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
                    title = "Boas-vindas",
                    subtitle = "Um espaço acolhedor para seguir no seu ritmo, sem julgamento e sem culpa.",
                    onBack = onBack
                )
                KinesisCard {
                    Text("♡  Acolhimento Humanizado", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text("Cada dobra do pássaro representa um passo real. Recomeçar faz parte do caminho.", style = KinesisTheme.body, color = c.textSecondary)
                }
                KinesisCard {
                    Text("✧  Apoio em Rede", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text("Conecte-se com outros Elos ou acione pessoas de confiança com um toque.", style = KinesisTheme.body, color = c.textSecondary)
                }
                KinesisCard(containerColor = c.infoSoft) {
                    Text("✦  Privacidade em Primeiro Lugar", style = KinesisTheme.cardTitle, color = c.teal)
                    Spacer(Modifier.height(4.dp))
                    Text("Participe com apelido anônimo. Seus registros no diário são 100% privativos.", style = KinesisTheme.body, color = c.textPrimary)
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisPrimaryButton("Criar minha conta", onClick = { onNavigate(KinesisRoute.S04_CRIAR_CONTA) })
                KinesisSecondaryButton("Entrar na minha conta", onClick = { onNavigate(KinesisRoute.S03_LOGIN) })
            }
        }
    }
}

@Composable
fun Screen03Login(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var password by remember { mutableStateOf("••••••••") }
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
                    title = "Entrar",
                    subtitle = "Que bom ter você de volta. Continue de onde parou.",
                    onBack = onBack
                )
                OutlinedTextField(
                    value = vm.userEmail,
                    onValueChange = { vm.userEmail = it },
                    label = { Text("E-mail ou apelido") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Senha") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                Text(
                    text = "Esqueci minha senha",
                    color = c.teal,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigate(KinesisRoute.S05_ESQUECI_SENHA) }
                )
            }
            KinesisPrimaryButton("Entrar", onClick = { onNavigate(KinesisRoute.S10_MINHA_JORNADA) })
        }
    }
}

@Composable
fun Screen04CriarConta(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var password by remember { mutableStateOf("") }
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
                    title = "Criar conta",
                    subtitle = "Seu recomeço começa em um ambiente protegido e discreto.",
                    onBack = onBack
                )
                OutlinedTextField(
                    value = vm.userEmail,
                    onValueChange = { vm.userEmail = it },
                    label = { Text("Seu e-mail") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Crie uma senha segura") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                KinesisCard(containerColor = c.infoSoft) {
                    Text(
                        "Nunca enviamos notificações que exponham o conteúdo do aplicativo na tela bloqueada.",
                        style = KinesisTheme.body,
                        color = c.textPrimary
                    )
                }
            }
            KinesisPrimaryButton("Continuar", onClick = { onNavigate(KinesisRoute.S06_CRIAR_PERFIL) })
        }
    }
}

@Composable
fun Screen05EsqueciSenha(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var sent by remember { mutableStateOf(false) }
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
                    title = "Esqueci minha senha",
                    subtitle = "Informe seu e-mail para receber um link seguro de redefinição.",
                    onBack = onBack
                )
                OutlinedTextField(
                    value = vm.userEmail,
                    onValueChange = { vm.userEmail = it },
                    label = { Text("E-mail cadastrado") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                if (sent) {
                    KinesisCard(containerColor = c.infoSoft) {
                        Text("✓ Link enviado com sucesso para ${vm.userEmail}.", fontWeight = FontWeight.Bold, color = c.teal)
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KinesisPrimaryButton("Enviar link de recuperação", onClick = { sent = true })
                KinesisSecondaryButton("Voltar ao login", onClick = { onNavigate(KinesisRoute.S03_LOGIN) })
            }
        }
    }
}

@Composable
fun Screen06CriarPerfil(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    val avatars = listOf("Origami", "Horizonte", "Iniciais")
    val suggestions = listOf("@RecomeçoLivre", "@NovoHorizonte", "@VooSereno", "@PassoFirme")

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
                    title = "Seu apelido",
                    subtitle = "Escolha como quer ser chamado. Sua privacidade é prioridade.",
                    onBack = onBack
                )
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(92.dp)
                            .clip(CircleShape)
                            .background(c.infoSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        if (vm.selectedAvatar == "Origami") {
                            KinesisOrigamiBird(size = 64.dp)
                        } else {
                            Text(
                                text = if (vm.selectedAvatar == "Horizonte") "✧" else "RL",
                                fontSize = 26.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = c.teal
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                ) {
                    avatars.forEach { av ->
                        KinesisChip(label = av, selected = vm.selectedAvatar == av) {
                            vm.selectedAvatar = av
                        }
                    }
                }
                OutlinedTextField(
                    value = vm.userAlias,
                    onValueChange = { vm.userAlias = it },
                    label = { Text("Apelido anônimo") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(13.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    suggestions.take(2).forEach { sug ->
                        KinesisChip(label = sug, selected = vm.userAlias == sug) {
                            vm.userAlias = sug
                        }
                    }
                }
            }
            KinesisPrimaryButton("Salvar apelido e seguir", onClick = { onNavigate(KinesisRoute.S07_QUEM_E_VOCE) })
        }
    }
}

@Composable
fun Screen07QuemEVoce(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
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
                    title = "Quem é você?",
                    subtitle = "Adaptamos a experiência ao seu momento na rede de apoio.",
                    onBack = onBack
                )
                KinesisCard(
                    borderColor = if (vm.userRole == "Elo") c.ctaPrimary else c.border,
                    onClick = { vm.userRole = "Elo" }
                ) {
                    Text("✧  Sou um Elo", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Estou na minha jornada de transformação e recuperação, buscando apoio diário e autoconhecimento.",
                        style = KinesisTheme.body,
                        color = c.textSecondary
                    )
                }
                KinesisCard(
                    borderColor = if (vm.userRole == "Familia") c.ctaPrimary else c.border,
                    onClick = { vm.userRole = "Familia" }
                ) {
                    Text("♡  Sou família ou amigo", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Quero apoiar alguém querido com acolhimento, limites saudáveis e sem julgamentos.",
                        style = KinesisTheme.body,
                        color = c.textSecondary
                    )
                }
            }
            KinesisPrimaryButton("Continuar", onClick = { onNavigate(KinesisRoute.S08_PRIMEIROS_COMBINADOS) })
        }
    }
}

@Composable
fun Screen08PrimeirosCombinados(onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
    var agreed by remember { mutableStateOf(true) }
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
                    title = "Primeiros combinados",
                    subtitle = "Nosso acordo de cuidado mútuo, privacidade e respeito.",
                    onBack = onBack
                )
                KinesisCard {
                    Text("1. Sem julgamento ou culpa", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text("Cada pessoa vive seu próprio tempo. Aqui acolhemos recomeços com gentileza.", style = KinesisTheme.body, color = c.textSecondary)
                }
                KinesisCard {
                    Text("2. Privacidade e sigilo", style = KinesisTheme.cardTitle, color = c.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text("O que é compartilhado na comunidade permanece aqui. Nunca expomos dados reais.", style = KinesisTheme.body, color = c.textSecondary)
                }
                KinesisCard(containerColor = c.infoSoft, onClick = { agreed = !agreed }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = agreed, onCheckedChange = { agreed = it })
                        Spacer(Modifier.width(8.dp))
                        Text("Concordo com os combinados de acolhimento e privacidade.", style = KinesisTheme.body, color = c.textPrimary)
                    }
                }
            }
            KinesisPrimaryButton("Aceitar e escolher caminho", onClick = { onNavigate(KinesisRoute.S09_ESCOLHER_CAMINHOS) })
        }
    }
}

@Composable
fun Screen09EscolherCaminhos(vm: KinesisViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val c = KinesisTheme.colors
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
                    title = "Escolher caminhos",
                    subtitle = "Qual vento estamos enfrentando hoje? Você pode ajustar depois.",
                    onBack = onBack
                )
                JourneyTrack.entries.forEach { track ->
                    val selected = vm.selectedTrack == track
                    KinesisCard(
                        borderColor = if (selected) c.ctaPrimary else c.border,
                        onClick = { vm.selectedTrack = track }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, style = KinesisTheme.cardTitle, color = c.textPrimary)
                                Spacer(Modifier.height(4.dp))
                                Text(track.subtitle, style = KinesisTheme.body, color = c.textSecondary)
                            }
                            if (selected) {
                                Text("✓", color = c.ctaPrimary, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }
                }
            }
            KinesisPrimaryButton("Iniciar voo na trilha", onClick = { onNavigate(KinesisRoute.S10_MINHA_JORNADA) })
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 892)
@Composable
fun Preview01Splash() {
    KinesisAppTheme(darkTheme = false) {
        Screen01Splash(vm = KinesisViewModel(), onNavigate = {})
    }
}
