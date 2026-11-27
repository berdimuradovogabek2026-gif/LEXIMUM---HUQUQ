package uz.leximum.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF142B4A)
private val Blue = Color(0xFF24558A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LeximumApp() }
    }
}

private enum class Page(val title: String) {
    HOME("Bosh sahifa"), TESTS("Testlar"), STUDY("Ta’lim"), LIBRARY("Kutubxona"),
    LESSONS("Darslar"), AI("AI yordamchi"), TASKS("Kunlik vazifa"),
    COMPETITION("Musobaqalar"), PROFILE("Profil")
}

@Composable
private fun LeximumApp() {
    var darkMode by remember { mutableStateOf(false) }
    var page by remember { mutableStateOf(Page.HOME) }
    val colors = if (darkMode) darkColorScheme(
        primary = Color(0xFF9CC7F0), secondary = Color(0xFFB8CDE2),
        background = Color(0xFF101820), surface = Color(0xFF182533)
    ) else lightColorScheme(
        primary = Navy, secondary = Blue,
        background = Color(0xFFF6F8FB), surface = Color.White
    )

    MaterialTheme(colorScheme = colors) {
        Scaffold(
            topBar = {
                TopAppBarLeximum(
                    title = page.title,
                    darkMode = darkMode,
                    onTheme = { darkMode = !darkMode },
                    onHome = { page = Page.HOME }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = page == Page.HOME,
                        onClick = { page = Page.HOME },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Bosh sahifa") }
                    )
                    NavigationBarItem(
                        selected = page == Page.TESTS,
                        onClick = { page = Page.TESTS },
                        icon = { Icon(Icons.Default.Quiz, null) },
                        label = { Text("Testlar") }
                    )
                    NavigationBarItem(
                        selected = page == Page.STUDY,
                        onClick = { page = Page.STUDY },
                        icon = { Icon(Icons.Default.School, null) },
                        label = { Text("Ta’lim") }
                    )
                    NavigationBarItem(
                        selected = page == Page.PROFILE,
                        onClick = { page = Page.PROFILE },
                        icon = { Icon(Icons.Default.Person, null) },
                        label = { Text("Profil") }
                    )
                }
            }
        ) { padding ->
            when (page) {
                Page.HOME -> HomeScreen(padding, onNavigate = { page = it })
                Page.TESTS -> TestsScreen(padding)
                Page.STUDY -> StudyScreen(padding, onNavigate = { page = it })
                Page.LIBRARY -> SimpleScreen(padding, "Huquqiy kutubxona",
                    "Qonunlar, kodekslar va PDF materiallar shu bo‘limda jamlanadi.")
                Page.LESSONS -> SimpleScreen(padding, "Video va audio darslar",
                    "Dars materiallari joylashtirish uchun tayyor bo‘lim.")
                Page.AI -> SimpleScreen(padding, "LEXIMUM AI",
                    "AI yordamchisi uchun server/API ulanishi talab qilinadi. Hozircha demo bo‘lim.")
                Page.TASKS -> SimpleScreen(padding, "Kunlik vazifa",
                    "Bugungi vazifa: 10 ta huquqiy atamani takrorlang va 1 ta mavzu bo‘yicha test ishlang.")
                Page.COMPETITION -> SimpleScreen(padding, "Musobaqalar",
                    "Bilimlar bellashuvi va reytinglar uchun bo‘lim.")
                Page.PROFILE -> ProfileScreen(padding, darkMode, onTheme = { darkMode = !darkMode })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopAppBarLeximum(title: String, darkMode: Boolean, onTheme: () -> Unit, onHome: () -> Unit) {
    CenterAlignedTopAppBar(
        title = { Text(title, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onHome) { Icon(Icons.Default.Gavel, contentDescription = "LEXIMUM") }
        },
        actions = {
            IconButton(onClick = onTheme) {
                Icon(if (darkMode) Icons.Default.LightMode else Icons.Default.DarkMode, "Rejim")
            }
        }
    )
}

@Composable
private fun HomeScreen(padding: PaddingValues, onNavigate: (Page) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Text("LEXIMUM", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(6.dp))
                    Text("Yuridik tafakkurni shakllantirish yo‘lidagi shaxsiy ta’lim maydoni.",
                        color = Color.White.copy(alpha = .92f))
                    Spacer(Modifier.height(16.dp))
                    Text("Bilim. Tartib. Izchillik.", color = Color(0xFFD5E6F8), fontWeight = FontWeight.SemiBold)
                }
            }
        }
        item { Text("O‘quv maydoni", fontSize = 19.sp, fontWeight = FontWeight.Bold) }
        items(listOf(
            Triple("Testlar", "Bilimingizni sinab ko‘ring", Page.TESTS),
            Triple("Ta’lim", "Huquqiy bilim va yo‘nalishlar", Page.STUDY),
            Triple("Kutubxona", "Qonunlar va o‘quv materiallari", Page.LIBRARY),
            Triple("Video va audio darslar", "Mavzularni darslar orqali o‘rganing", Page.LESSONS),
            Triple("LEXIMUM AI", "Huquqiy savollarga yordamchi", Page.AI),
            Triple("Kunlik vazifa", "Har kungi bilim mashqi", Page.TASKS),
            Triple("Musobaqalar", "Bilimlar bellashuvi", Page.COMPETITION)
        )) { item ->
            MenuCard(item.first, item.second) { onNavigate(item.third) }
        }
    }
}

@Composable
private fun MenuCard(title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null)
        }
    }
}

private data class QuizQuestion(val question: String, val options: List<String>, val answer: Int, val explanation: String)

private val demoQuestions = listOf(
    QuizQuestion("O‘zbekiston Respublikasi Konstitutsiyasi qachon yangi tahrirda qabul qilingan?",
        listOf("2021-yil 8-dekabr", "2023-yil 30-aprel", "2022-yil 1-sentabr", "2024-yil 1-yanvar"), 1,
        "Yangi tahrirdagi Konstitutsiya 2023-yil 30-aprel referendumida qabul qilingan."),
    QuizQuestion("Davlat hokimiyati tizimi qaysi prinsipga asoslanadi?",
        listOf("Yakka boshqaruv", "Hokimiyatlar bo‘linishi", "Hududiy ustunlik", "Faqat ijro hokimiyati"), 1,
        "Davlat hokimiyati qonun chiqaruvchi, ijro etuvchi va sud hokimiyatiga bo‘linadi."),
    QuizQuestion("O‘zbekiston Respublikasida davlat hokimiyatining birdan-bir manbai kim?",
        listOf("Oliy Majlis", "Prezident", "Xalq", "Vazirlar Mahkamasi"), 2,
        "Konstitutsiyaga ko‘ra, xalq davlat hokimiyatining birdan-bir manbaidir.")
)

@Composable
private fun TestsScreen(padding: PaddingValues) {
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    val q = demoQuestions[index]
    Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
        Text("Namunaviy huquq testi", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(progress = { (index + 1).toFloat() / demoQuestions.size }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        if (finished) {
            Text("Test yakunlandi", fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Text("Natija: $score / ${demoQuestions.size}")
            Button(onClick = { index = 0; selected = -1; score = 0; finished = false }) { Text("Qayta ishlash") }
        } else {
            Text("${index + 1}-savol / ${demoQuestions.size}", color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(10.dp))
            Text(q.question, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(12.dp))
            q.options.forEachIndexed { i, option ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { if (selected == -1) selected = i },
                    border = BorderStroke(1.dp, if (selected == i) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(option, Modifier.padding(14.dp))
                }
            }
            if (selected != -1) {
                Spacer(Modifier.height(10.dp))
                Text(if (selected == q.answer) "To‘g‘ri!" else "To‘g‘ri javob: ${q.options[q.answer]}",
                    color = if (selected == q.answer) Color(0xFF23834A) else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold)
                Text(q.explanation, fontSize = 13.sp)
                Spacer(Modifier.height(12.dp))
                Button(onClick = {
                    if (selected == q.answer) score++
                    if (index < demoQuestions.lastIndex) { index++; selected = -1 } else finished = true
                }) { Text(if (index < demoQuestions.lastIndex) "Keyingi savol" else "Natijani ko‘rish") }
            }
        }
    }
}

@Composable
private fun StudyScreen(padding: PaddingValues, onNavigate: (Page) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Text("Ta’lim yo‘nalishlari", fontSize = 21.sp, fontWeight = FontWeight.Bold) }
        item { MenuCard("Huquq asoslari", "Asosiy huquqiy tushunchalar") { onNavigate(Page.LIBRARY) } }
        item { MenuCard("Qonunchilik", "Kodekslar va qonunlar") { onNavigate(Page.LIBRARY) } }
        item { MenuCard("Video va audio darslar", "O‘quv mashg‘ulotlari") { onNavigate(Page.LESSONS) } }
        item { MenuCard("Kunlik vazifa", "Mustahkamlash mashqlari") { onNavigate(Page.TASKS) } }
    }
}

@Composable
private fun SimpleScreen(padding: PaddingValues, title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("Ushbu modul keyingi bosqichda ma’lumotlar manbasi va boshqaruv tizimiga ulanadi.", fontSize = 13.sp)
    }
}

@Composable
private fun ProfileScreen(padding: PaddingValues, darkMode: Boolean, onTheme: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Foydalanuvchi profili", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("LEXIMUM foydalanuvchisi", fontWeight = FontWeight.Bold)
                Text("O‘quvchi profili — akkaunt tizimi ulanmaguncha demo rejimida.")
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Tungi rejim", Modifier.weight(1f))
            Switch(checked = darkMode, onCheckedChange = { onTheme() })
        }
        Divider()
        Text("Asoschi: Og'abek Berdimuradov")
        Text("Telegram: @leximumfounder")
        Text("Kanal: @leximum")
        Text("Tartib-intizom va izchillik.")
    }
}
