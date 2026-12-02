package com.kinesis.app.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class BirdState {
    POUSADO_CALMO,
    VOANDO,
    GUIA_RESPIRACAO,
    DESCANSO_CHUVA
}

enum class JourneyTrack(val title: String, val subtitle: String) {
    ALCOOL("Trilha Álcool", "Controle de consumo, eventos sociais e rotina."),
    PORNOGRAFIA("Trilha Pornografia", "Higiene digital, foco e quebra de impulsos."),
    AMBOS("Ambos os Caminhos", "Reconstrução completa de hábitos e dopamina.")
}

data class DiaryEntry(
    val id: Int,
    val dateLabel: String,
    val mood: String,
    val reason: String,
    val actionTaken: String
)

data class TrustedContact(
    val id: Int,
    val name: String,
    val relation: String,
    val phone: String,
    val whenNotify: String
)

data class CommunityPost(
    val id: Int,
    val alias: String,
    val timeLabel: String,
    val text: String,
    val supports: Int,
    val supportedByMe: Boolean = false,
    val comments: List<String> = emptyList()
)

data class SupporterFeelingEntry(
    val id: Int,
    val dateLabel: String,
    val text: String
)

data class JourneyStep(
    val number: Int,
    val title: String,
    val description: String,
    val check1: String,
    val check2: String
)

class KinesisViewModel : ViewModel() {
    var isDarkMode by mutableStateOf(false)

    var userEmail by mutableStateOf("elo@kinesis.app")
    var userAlias by mutableStateOf("@RecomeçoLivre")
    var selectedAvatar by mutableStateOf("Origami")
    var userRole by mutableStateOf("Elo")
    var selectedTrack by mutableStateOf(JourneyTrack.ALCOOL)

    var resilienceXp by mutableIntStateOf(140)
    var currentStepIndex by mutableIntStateOf(1)
    var birdState by mutableStateOf(BirdState.POUSADO_CALMO)
    var activeMissionStep by mutableStateOf<JourneyStep?>(null)

    val alcoholSteps = listOf(
        JourneyStep(
            1,
            "Barreira de Atrito",
            "Reduzir o acesso imediato a bebidas nos horários críticos.",
            "Tirei bebidas alcoólicas do alcance imediato em casa",
            "Deixei uma garrafa de água gelada preparada"
        ),
        JourneyStep(
            2,
            "Simulador Social",
            "Preparar uma resposta tranquila e uma bebida alternativa.",
            "Escolhi minha bebida sem álcool para o próximo encontro",
            "Defini uma frase curta e segura caso me ofereçam"
        ),
        JourneyStep(
            3,
            "Onda da Fissura",
            "Atravessar o pico de vontade observando sem agir no impulso.",
            "Pratiquei 1 minuto de respiração guiada com o Kínesis",
            "Registrei meu gatilho emocional no diário"
        )
    )

    val pornSteps = listOf(
        JourneyStep(
            1,
            "Higiene Digital",
            "Criar barreiras saudáveis no celular e nos horários de isolamento.",
            "Ativei filtro de conteúdo / DNS seguro no aparelho",
            "Defini onde o celular vai dormir fora do quarto"
        ),
        JourneyStep(
            2,
            "A Emoção Oculta",
            "Reconhecer tédio, cansaço ou solidão antes do gatilho.",
            "Identifiquei meu horário mais vulnerável do dia",
            "Escolhi uma atividade física ou leitura rápida para substituir"
        ),
        JourneyStep(
            3,
            "Clareza e Foco",
            "Consolidar 7 dias de presença e autocompaixão.",
            "Fiz meu check-in emocional diário sem julgamento",
            "Compartilhei uma pequena vitória ou reflexão"
        )
    )

    var currentMood by mutableStateOf("Difícil")
    var currentReason by mutableStateOf("")
    var selectedChips = mutableStateListOf("Cansaço")
    var shareWithReason by mutableStateOf(false)
    var customFamilyMessage by mutableStateOf("Hoje estou me sentindo Difícil. Preciso de você por perto.")
    var activeCallInstitution by mutableStateOf("CVV • 188")
    var activeCallSubtitle by mutableStateOf("Centro de Valorização da Vida • 24h gratuito")

    val diaryEntries = mutableStateListOf(
        DiaryEntry(
            1,
            "Hoje • 14:20",
            "Difícil",
            "Cansaço e gatilho após o expediente, mas pedi apoio antes de agir.",
            "Avisou familiar da rede"
        ),
        DiaryEntry(
            2,
            "Ontem • 21:10",
            "Bem",
            "Concluí a etapa Barreira de Atrito e me senti mais leve.",
            "Guardado no diário"
        ),
        DiaryEntry(
            3,
            "Há 2 dias • 19:45",
            "Neutro",
            "Dia estável, mantive minha rotina de água e caminhada.",
            "Guardado no diário"
        )
    )
    var selectedDiaryEntry by mutableStateOf(diaryEntries.first())

    val trustedContacts = mutableStateListOf(
        TrustedContact(1, "Rosangela", "Mãe", "(11) 99999-0001", "Quando estiver Difícil ou em crise"),
        TrustedContact(2, "Lucas", "Irmão", "(11) 98888-0002", "Sempre que eu pedir ajuda")
    )
    val selectedContactIds = mutableStateListOf(1)

    val communityPosts = mutableStateListOf(
        CommunityPost(
            1,
            "@RecomeçoLivre",
            "Hoje • Agora",
            "Hoje consegui conversar com alguém de confiança sobre o que vivi. Percebi que pedir apoio também é uma conquista.",
            14,
            true,
            listOf("@PassoFirme: Estamos juntos nessa caminhada!")
        ),
        CommunityPost(
            2,
            "@NovoCapitulo",
            "Ontem",
            "Voltei a estudar e concluí minha primeira atividade. Não preciso fazer tudo de uma vez — só seguir com gentileza.",
            23,
            false
        ),
        CommunityPost(
            3,
            "@PassoFirme",
            "Há 2 dias",
            "Usei o botão Preciso de Você ontem à noite. A onda passou e hoje acordei em paz.",
            31,
            false
        )
    )

    var prefShowAliasOnly by mutableStateOf(true)
    var prefAllowFamilyAlerts by mutableStateOf(true)
    var prefHideDiaryDetails by mutableStateOf(true)

    fun selectMood(mood: String) {
        currentMood = mood
        customFamilyMessage = "Hoje estou me sentindo $mood. Preciso de você por perto."
    }

    fun saveDiaryEntry(actionLabel: String) {
        val reasonText = buildString {
            if (selectedChips.isNotEmpty()) append(selectedChips.joinToString(", "))
            if (currentReason.isNotBlank()) {
                if (isNotEmpty()) append(" — ")
                append(currentReason.trim())
            }
            if (isEmpty()) append("Registro rápido de check-in emocional.")
        }
        val newEntry = DiaryEntry(
            id = diaryEntries.size + 1,
            dateLabel = "Agora • Hoje",
            mood = currentMood,
            reason = reasonText,
            actionTaken = actionLabel
        )
        diaryEntries.add(0, newEntry)
        selectedDiaryEntry = newEntry
        resilienceXp += 25
    }

    fun publishToCommunity() {
        val content = if (shareWithReason && currentReason.isNotBlank()) {
            "Hoje estou me sentindo $currentMood (${currentReason.trim()}), mas sigo firme."
        } else {
            "Hoje estou me sentindo $currentMood. Seguindo um passo de cada vez com apoio."
        }
        communityPosts.add(
            0,
            CommunityPost(
                id = communityPosts.size + 1,
                alias = userAlias.ifBlank { "@EloKinesis" },
                timeLabel = "Agora",
                text = content,
                supports = 1,
                supportedByMe = true
            )
        )
        saveDiaryEntry("Compartilhado com a comunidade")
    }

    var supporterInputText by mutableStateOf("")
    val supporterFeelingEntries = mutableStateListOf(
        SupporterFeelingEntry(1, "Hoje • 10:15", "Senti um nó no peito de tanta preocupação, mas tirei um momento de respiração."),
        SupporterFeelingEntry(2, "Ontem • 18:40", "Consegui conversar com calma sem acusações durante o jantar.")
    )

    fun saveSupporterFeeling() {
        if (supporterInputText.isNotBlank()) {
            supporterFeelingEntries.add(
                0,
                SupporterFeelingEntry(
                    id = supporterFeelingEntries.size + 1,
                    dateLabel = "Hoje • Agora",
                    text = supporterInputText.trim()
                )
            )
            supporterInputText = ""
        }
    }

    fun completeCurrentStep() {
        if (currentStepIndex < 3) {
            currentStepIndex += 1
        }
        resilienceXp += 50
        birdState = BirdState.VOANDO
        activeMissionStep = null
    }
}
