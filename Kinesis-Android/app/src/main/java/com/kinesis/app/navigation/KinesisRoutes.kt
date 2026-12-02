package com.kinesis.app.navigation

data class ScreenCatalogEntry(
    val code: String,
    val title: String,
    val route: String,
    val group: String
)

object KinesisRoute {
    const val S00_CATALOGO = "00_catalogo"
    const val S01_SPLASH = "01_splash"
    const val S02_BOAS_VINDAS = "02_boas_vindas"
    const val S03_LOGIN = "03_login"
    const val S04_CRIAR_CONTA = "04_criar_conta"
    const val S05_ESQUECI_SENHA = "05_esqueci_senha"
    const val S06_CRIAR_PERFIL = "06_criar_perfil"
    const val S07_QUEM_E_VOCE = "07_quem_e_voce"
    const val S08_PRIMEIROS_COMBINADOS = "08_primeiros_combinados"
    const val S09_ESCOLHER_CAMINHOS = "09_escolher_caminhos"
    const val S10_MINHA_JORNADA = "10_minha_jornada"
    const val S11_TRILHA_ALCOOL = "11_trilha_alcool"
    const val S12_TRILHA_PORNOGRAFIA = "12_trilha_pornografia"
    const val S13_MISSAO_ETAPA = "13_missao_etapa"
    const val S14_A_COMO_ESTA_AGORA = "14_a_como_esta_agora"
    const val S15_B_MOTIVO_SENTIMENTO = "15_b_motivo_sentimento"
    const val S16_C_SENTIMENTO_ATUALIZADO = "16_c_sentimento_atualizado"
    const val S17_D_COMPARTILHAR_COMUNIDADE = "17_d_compartilhar_comunidade"
    const val S18_E_COMUNIDADE_FEED = "18_e_comunidade_feed"
    const val S18_COMUNIDADE_FEED = S18_E_COMUNIDADE_FEED
    const val S19_F_AVISAR_FAMILIAR = "19_f_avisar_familiar"
    const val S20_G_AVISO_ENVIADO = "20_g_aviso_enviado"
    const val S21_H_LIGAR_INSTITUICAO = "21_h_ligar_instituicao"
    const val S22_I_LIGANDO = "22_i_ligando"
    const val S23_J_REGISTRADO_DIARIO = "23_j_registrado_diario"
    const val S24_K1_HISTORICO_DIARIO = "24_k1_historico_diario"
    const val S24_HISTORICO_DIARIO = S24_K1_HISTORICO_DIARIO
    const val S25_K2_VER_REGISTRO = "25_k2_ver_registro"
    const val S26_L_PRECISO_DE_VOCE = "26_l_preciso_de_voce"
    const val S27_M_DEPOIS_DO_APOIO = "27_m_depois_do_apoio"
    const val S28_N1_CONTATOS_CONFIANCA = "28_n1_contatos_confianca"
    const val S29_N2_ADICIONAR_CONTATO = "29_n2_adicionar_contato"
    const val S30_O_RESPIRACAO_GUIADA = "30_o_respiracao_guiada"
    const val S31_CORAGEM_RECOMECAR = "31_coragem_recomecar"
    const val S32_PERFIL_FAMILIA = "32_perfil_familia"

    val allScreens = listOf(
        ScreenCatalogEntry("00", "Índice Geral & Tema (Claro/Escuro)", S00_CATALOGO, "Sistema"),
        ScreenCatalogEntry("01", "Splash Screen Oficial", S01_SPLASH, "Entrada & Conta"),
        ScreenCatalogEntry("02", "Boas-vindas", S02_BOAS_VINDAS, "Entrada & Conta"),
        ScreenCatalogEntry("03", "Fazer Login", S03_LOGIN, "Entrada & Conta"),
        ScreenCatalogEntry("04", "Criar Conta", S04_CRIAR_CONTA, "Entrada & Conta"),
        ScreenCatalogEntry("05", "Esqueci minha senha", S05_ESQUECI_SENHA, "Entrada & Conta"),
        ScreenCatalogEntry("06", "Criar Perfil (Apelido & Avatar)", S06_CRIAR_PERFIL, "Entrada & Conta"),
        ScreenCatalogEntry("07", "Quem é você? (Elo / Família)", S07_QUEM_E_VOCE, "Entrada & Conta"),
        ScreenCatalogEntry("08", "Primeiros combinados", S08_PRIMEIROS_COMBINADOS, "Entrada & Conta"),
        ScreenCatalogEntry("09", "Escolher Caminhos", S09_ESCOLHER_CAMINHOS, "Entrada & Conta"),
        ScreenCatalogEntry("10", "Minha jornada (Paraíso Full-Screen)", S10_MINHA_JORNADA, "Trilhas Gamificadas"),
        ScreenCatalogEntry("11", "Trilha Álcool • com atualização de sentimento", S11_TRILHA_ALCOOL, "Trilhas Gamificadas"),
        ScreenCatalogEntry("12", "Trilha Pornografia • com atualização de sentimento", S12_TRILHA_PORNOGRAFIA, "Trilhas Gamificadas"),
        ScreenCatalogEntry("13", "Missão da Etapa (Checklist 60s)", S13_MISSAO_ETAPA, "Trilhas Gamificadas"),
        ScreenCatalogEntry("14", "A. Como você está agora?", S14_A_COMO_ESTA_AGORA, "Fluxo Sentimentos"),
        ScreenCatalogEntry("15", "B. O que fez você se sentir assim?", S15_B_MOTIVO_SENTIMENTO, "Fluxo Sentimentos"),
        ScreenCatalogEntry("16", "C. Sentimento atualizado", S16_C_SENTIMENTO_ATUALIZADO, "Fluxo Sentimentos"),
        ScreenCatalogEntry("17", "D. Compartilhar com a comunidade", S17_D_COMPARTILHAR_COMUNIDADE, "Fluxo Sentimentos"),
        ScreenCatalogEntry("18", "E. Comunidade: sentimento compartilhado", S18_E_COMUNIDADE_FEED, "Fluxo Sentimentos"),
        ScreenCatalogEntry("19", "F. Avisar familiar", S19_F_AVISAR_FAMILIAR, "Fluxo Sentimentos"),
        ScreenCatalogEntry("20", "G. Aviso enviado ao familiar", S20_G_AVISO_ENVIADO, "Fluxo Sentimentos"),
        ScreenCatalogEntry("21", "H. Ligar para uma instituição", S21_H_LIGAR_INSTITUICAO, "Fluxo Sentimentos"),
        ScreenCatalogEntry("22", "I. Ligando (Chamada ilustrativa)", S22_I_LIGANDO, "Fluxo Sentimentos"),
        ScreenCatalogEntry("23", "J. Registrado no diário", S23_J_REGISTRADO_DIARIO, "Fluxo Sentimentos"),
        ScreenCatalogEntry("24", "K1. Histórico do diário", S24_K1_HISTORICO_DIARIO, "Apoio & Crise"),
        ScreenCatalogEntry("25", "K2. Ver registro", S25_K2_VER_REGISTRO, "Apoio & Crise"),
        ScreenCatalogEntry("26", "L. Aqui Comigo", S26_L_PRECISO_DE_VOCE, "Apoio & Crise"),
        ScreenCatalogEntry("27", "M. Depois do apoio", S27_M_DEPOIS_DO_APOIO, "Apoio & Crise"),
        ScreenCatalogEntry("28", "N1. Contatos de confiança", S28_N1_CONTATOS_CONFIANCA, "Apoio & Crise"),
        ScreenCatalogEntry("29", "N2. Adicionar contato de confiança", S29_N2_ADICIONAR_CONTATO, "Apoio & Crise"),
        ScreenCatalogEntry("30", "O. Respiração guiada de 1 minuto", S30_O_RESPIRACAO_GUIADA, "Apoio & Crise"),
        ScreenCatalogEntry("31", "Coragem pra recomeçar (Pós-recaída)", S31_CORAGEM_RECOMECAR, "Apoio & Crise"),
        ScreenCatalogEntry("32", "Perfil, Privacidade, Família & Kinesis Plus", S32_PERFIL_FAMILIA, "Perfil & Rede")
    )
}
