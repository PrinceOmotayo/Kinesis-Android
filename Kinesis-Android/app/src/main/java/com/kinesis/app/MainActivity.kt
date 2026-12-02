package com.kinesis.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kinesis.app.model.KinesisViewModel
import com.kinesis.app.navigation.KinesisRoute
import com.kinesis.app.ui.screens.feelings.*
import com.kinesis.app.ui.screens.journey.*
import com.kinesis.app.ui.screens.onboarding.*
import com.kinesis.app.ui.screens.support.*
import com.kinesis.app.ui.theme.KinesisAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: KinesisViewModel = viewModel()
            val navController = rememberNavController()
            val go: (String) -> Unit = { route ->
                navController.navigate(route) {
                    launchSingleTop = true
                }
            }
            val back: () -> Unit = {
                if (!navController.popBackStack()) {
                    navController.navigate(KinesisRoute.S00_CATALOGO)
                }
            }

            KinesisAppTheme(darkTheme = vm.isDarkMode) {
                NavHost(
                    navController = navController,
                    startDestination = KinesisRoute.S01_SPLASH
                ) {
                    composable(KinesisRoute.S00_CATALOGO) { Screen00Catalog(vm, go) }
                    composable(KinesisRoute.S01_SPLASH) { Screen01Splash(vm, go) }
                    composable(KinesisRoute.S02_BOAS_VINDAS) { Screen02BoasVindas(go, back) }
                    composable(KinesisRoute.S03_LOGIN) { Screen03Login(vm, go, back) }
                    composable(KinesisRoute.S04_CRIAR_CONTA) { Screen04CriarConta(vm, go, back) }
                    composable(KinesisRoute.S05_ESQUECI_SENHA) { Screen05EsqueciSenha(vm, go, back) }
                    composable(KinesisRoute.S06_CRIAR_PERFIL) { Screen06CriarPerfil(vm, go, back) }
                    composable(KinesisRoute.S07_QUEM_E_VOCE) { Screen07QuemEVoce(vm, go, back) }
                    composable(KinesisRoute.S08_PRIMEIROS_COMBINADOS) { Screen08PrimeirosCombinados(go, back) }
                    composable(KinesisRoute.S09_ESCOLHER_CAMINHOS) { Screen09EscolherCaminhos(vm, go, back) }
                    composable(KinesisRoute.S10_MINHA_JORNADA) { Screen10MinhaJornada(vm, go) }
                    composable(KinesisRoute.S11_TRILHA_ALCOOL) { Screen11TrilhaAlcool(vm, go, back) }
                    composable(KinesisRoute.S12_TRILHA_PORNOGRAFIA) { Screen12TrilhaPornografia(vm, go, back) }
                    composable(KinesisRoute.S13_MISSAO_ETAPA) { Screen13MissaoEtapa(vm, go, back) }
                    composable(KinesisRoute.S14_A_COMO_ESTA_AGORA) { Screen14ComoEstaAgora(vm, go, back) }
                    composable(KinesisRoute.S15_B_MOTIVO_SENTIMENTO) { Screen15MotivoSentimento(vm, go, back) }
                    composable(KinesisRoute.S16_C_SENTIMENTO_ATUALIZADO) { Screen16SentimentoAtualizado(vm, go, back) }
                    composable(KinesisRoute.S17_D_COMPARTILHAR_COMUNIDADE) { Screen17CompartilharComunidade(vm, go, back) }
                    composable(KinesisRoute.S18_E_COMUNIDADE_FEED) { Screen18ComunidadeFeed(vm, go, back) }
                    composable(KinesisRoute.S19_F_AVISAR_FAMILIAR) { Screen19AvisarFamiliar(vm, go, back) }
                    composable(KinesisRoute.S20_G_AVISO_ENVIADO) { Screen20AvisoEnviado(vm, go, back) }
                    composable(KinesisRoute.S21_H_LIGAR_INSTITUICAO) { Screen21LigarInstituicao(vm, go, back) }
                    composable(KinesisRoute.S22_I_LIGANDO) { Screen22Ligando(vm, go) }
                    composable(KinesisRoute.S23_J_REGISTRADO_DIARIO) { Screen23RegistradoDiario(vm, go) }
                    composable(KinesisRoute.S24_K1_HISTORICO_DIARIO) { Screen24HistoricoDiario(vm, go, back) }
                    composable(KinesisRoute.S25_K2_VER_REGISTRO) { Screen25VerRegistro(vm, go, back) }
                    composable(KinesisRoute.S26_L_PRECISO_DE_VOCE) { Screen26PrecisoDeVoce(vm, go, back) }
                    composable(KinesisRoute.S27_M_DEPOIS_DO_APOIO) { Screen27DepoisDoApoio(vm, go, back) }
                    composable(KinesisRoute.S28_N1_CONTATOS_CONFIANCA) { Screen28ContatosConfianca(vm, go, back) }
                    composable(KinesisRoute.S29_N2_ADICIONAR_CONTATO) { Screen29AdicionarContato(vm, go, back) }
                    composable(KinesisRoute.S30_O_RESPIRACAO_GUIADA) { Screen30RespiracaoGuiada(vm, go, back) }
                    composable(KinesisRoute.S31_CORAGEM_RECOMECAR) { Screen31CoragemRecomecar(vm, go, back) }
                    composable(KinesisRoute.S32_PERFIL_FAMILIA) { Screen32PerfilFamilia(vm, go, back) }
                }
            }
        }
    }
}
