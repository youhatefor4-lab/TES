package com.example.englishskilllab

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.englishskilllab.data.QuestionBank
import com.example.englishskilllab.model.Question
import com.example.englishskilllab.model.QuestionCategory
import com.example.englishskilllab.model.TestRecord
import com.example.englishskilllab.model.UserProfile
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EnglishSkillLabTheme {
                App(applicationContext) { finish() }
            }
        }
    }
}

private val Purple = Color(0xFF6750A4)
private val PurpleDark = Color(0xFF4A2D78)
private val Orange = Color(0xFFFFB74D)
private val Background = Color(0xFFF7F5FB)

@Composable
fun EnglishSkillLabTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Purple,
            secondary = Orange,
            tertiary = PurpleDark,
            background = Background,
            surface = Color(0xFFFFFFFF)
        ),
        content = content
    )
}

class AppStore(context: Context) {
    private val prefs = context.getSharedPreferences("english_skill_lab", Context.MODE_PRIVATE)

    fun profile(): UserProfile = UserProfile(
        name = prefs.getString("name", "") ?: "",
        level = prefs.getString("level", "Intermediate") ?: "Intermediate"
    )

    fun saveProfile(profile: UserProfile) {
        prefs.edit().putString("name", profile.name).putString("level", profile.level).apply()
    }

    fun records(): List<TestRecord> {
        val raw = prefs.getString("records", "") ?: ""
        if (raw.isBlank()) return emptyList()
        return raw.split("§").filter { it.isNotBlank() }.mapNotNull { line ->
            val p = line.split("|")
            if (p.size == 7) TestRecord(p[0].toLongOrNull() ?: 0L, p[1], p[2], p[3].toIntOrNull() ?: 0, p[4].toIntOrNull() ?: 0, p[5].toIntOrNull() ?: 0)
            else null
        }.sortedByDescending { it.id }
    }

    fun saveRecord(record: TestRecord) {
        val line = listOf(record.id, record.date, record.category, record.score, record.total, record.durationSeconds, record.percentage).joinToString("|")
        val all = prefs.getString("records", "") ?: ""
        prefs.edit().putString("records", "$line§$all").apply()
    }
}

@Composable
fun App(context: Context, onExit: () -> Unit) {
    val store = remember { AppStore(context) }
    var profile by remember { mutableStateOf(store.profile()) }
    var records by remember { mutableStateOf(store.records()) }
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(profile, records, navController, onExit) }
        composable("setup") { SetupScreen(navController) }
        composable("history") { HistoryScreen(records) { navController.popBackStack() } }
        composable("profile") { ProfileScreen(profile, { navController.popBackStack() }) {
            profile = it
            store.saveProfile(it)
            navController.popBackStack()
        } }
        composable("references") { ReferencesScreen { navController.popBackStack() } }
        composable("quiz/{category}/{count}") { backStack ->
            val category = backStack.arguments?.getString("category") ?: "All"
            val count = backStack.arguments?.getString("count")?.toIntOrNull() ?: 10
            val pool = when (category) {
                "Syntactic Knowledge" -> QuestionBank.syntaxQuestions()
                "Lexical Knowledge" -> QuestionBank.lexicalQuestions()
                else -> QuestionBank.questions()
            }.shuffled().take(count)
            QuizScreen(pool, category) { record ->
                store.saveRecord(record)
                records = store.records()
            }.also { /* result navigation is handled inside */ }
        }
    }
}

@Composable
fun ScreenScaffold(
    title: String,
    onBack: (() -> Unit)? = null,
    onExit: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        val horizontalPadding = when {
            maxWidth < 360.dp -> 12.dp
            maxWidth >= 840.dp -> 32.dp
            else -> 20.dp
        }
        Column(
            modifier = Modifier
                .widthIn(max = 900.dp)
                .fillMaxWidth()
                .fillMaxHeight()
                .background(Background)
                .statusBarsPadding()
                .padding(horizontal = horizontalPadding)
        ) {
            Row(
                modifier = Modifier.height(56.dp).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (onBack != null) {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back") }
                }
                Spacer(Modifier.width(if (onBack == null) 0.dp else 4.dp))
                Text(title, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                if (onExit != null) {
                    IconButton(onClick = onExit) {
                        Icon(Icons.Default.Close, contentDescription = "Close app")
                    }
                }
            }
            content()
        }
    }
}

@Composable
fun HomeScreen(
    profile: UserProfile,
    records: List<TestRecord>,
    navController: androidx.navigation.NavController,
    onExit: () -> Unit
) {
    var showExitConfirmation by remember { mutableStateOf(false) }
    val average = if (records.isEmpty()) 0 else records.map { it.percentage }.average().toInt()
    ScreenScaffold("English Skill Lab", onExit = { showExitConfirmation = true }) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(Brush.linearGradient(listOf(Purple, PurpleDark)))
                        .padding(20.dp)
                ) {
                    Text(
                        if (profile.name.isBlank()) "Ready to train?" else "Hi, ${profile.name}",
                        color = Color.White.copy(alpha = 0.82f),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Master English, one choice at a time.", color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(18.dp))
                    BoxWithConstraints(Modifier.fillMaxWidth()) {
                        if (maxWidth < 390.dp) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    StatChip("100", "Questions")
                                    StatChip(profile.level, "Level")
                                }
                                StatChip("$average%", "Average")
                            }
                        } else {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                StatChip("100", "Questions")
                                StatChip(profile.level, "Level")
                                StatChip("$average%", "Average")
                            }
                        }
                    }
                }
            }
            item { Text("Choose an activity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
            item {
                BoxWithConstraints(Modifier.fillMaxWidth()) {
                    if (maxWidth < 380.dp) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            ActionCard("Start test", "100-item bank", Icons.Default.PlayArrow, Modifier.fillMaxWidth()) { navController.navigate("setup") }
                            ActionCard("History", "${records.size} attempts", Icons.Default.History, Modifier.fillMaxWidth()) { navController.navigate("history") }
                            ActionCard("References", "Grammar & vocabulary", Icons.Default.MenuBook, Modifier.fillMaxWidth()) { navController.navigate("references") }
                            ActionCard("Profile", "Name & level", Icons.Default.Person, Modifier.fillMaxWidth()) { navController.navigate("profile") }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                ActionCard("Start test", "100-item bank", Icons.Default.PlayArrow, Modifier.weight(1f)) { navController.navigate("setup") }
                                ActionCard("History", "${records.size} attempts", Icons.Default.History, Modifier.weight(1f)) { navController.navigate("history") }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                ActionCard("References", "Grammar & vocabulary", Icons.Default.MenuBook, Modifier.weight(1f)) { navController.navigate("references") }
                                ActionCard("Profile", "Name & level", Icons.Default.Person, Modifier.weight(1f)) { navController.navigate("profile") }
                            }
                        }
                    }
                }
            }
            if (records.isNotEmpty()) {
                item { Text("Latest attempt", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
                item { RecordCard(records.first()) }
            }
        }
        if (showExitConfirmation) {
            AlertDialog(
                onDismissRequest = { showExitConfirmation = false },
                title = { Text("Close English Skill Lab?") },
                text = { Text("Your saved profile and test history will remain on this device.") },
                confirmButton = {
                    TextButton(onClick = onExit) { Text("Close app") }
                },
                dismissButton = {
                    TextButton(onClick = { showExitConfirmation = false }) { Text("Stay") }
                }
            )
        }
    }
}

@Composable
fun StatChip(value: String, label: String) {
    Surface(color = Color.White.copy(alpha = 0.16f), shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(value, color = Color.White, fontWeight = FontWeight.Bold)
            Text(label, color = Color.White.copy(alpha = 0.78f), style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun ActionCard(title: String, subtitle: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(124.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(icon, null, tint = Purple)
            Column {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
            }
        }
    }
}

@Composable
fun SetupScreen(navController: androidx.navigation.NavController) {
    var category by remember { mutableStateOf("All categories") }
    var count by remember { mutableStateOf(10) }
    val counts = if (category == "All categories") listOf(10, 25, 50, 100) else listOf(10, 25, 50)
    LaunchedEffect(category) {
        if (category != "All categories" && count == 100) count = 50
    }
    ScreenScaffold("New test", { navController.popBackStack() }) {
        Text("Test category", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        listOf("All categories", "Syntactic Knowledge", "Lexical Knowledge").forEach { item ->
            val selected = category == item
            Surface(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(16.dp),
                color = if (selected) Purple.copy(alpha = 0.12f) else Color.White,
                onClick = { category = item }
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected, null)
                    Spacer(Modifier.width(10.dp))
                    Text(item, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("Number of questions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            counts.forEach { value ->
                FilterChip(selected = count == value, onClick = { count = value }, label = { Text("$value") })
            }
        }
        Spacer(Modifier.weight(1f))
        Button(
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            onClick = {
                val routeCategory = if (category == "All categories") "All" else category
                navController.navigate("quiz/$routeCategory/$count")
            }
        ) { Text("Start test", fontWeight = FontWeight.Bold) }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun QuizScreen(
    pool: List<Question>,
    categoryLabel: String,
    onFinish: (TestRecord) -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableIntStateOf(-1) }
    var answers by remember { mutableStateOf(mutableListOf<Int>()) }
    var seconds by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    var recordSaved by remember { mutableStateOf(false) }

    LaunchedEffect(finished) {
        while (!finished) {
            delay(1000)
            seconds++
        }
    }

    if (pool.isEmpty()) {
        ScreenScaffold("Test") { Text("No questions are available.") }
        return
    }

    if (finished) {
        val score = pool.indices.count { i ->
            i < answers.size && answers[i] == pool[i].correctIndex
        }
        if (!recordSaved) {
            LaunchedEffect(Unit) {
                onFinish(TestRecord(System.currentTimeMillis(), SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date()), categoryLabel, score, pool.size, seconds))
                recordSaved = true
            }
        }
        ResultScreen(score, pool.size, seconds) { finished = false; index = 0; selected = -1; answers = mutableListOf(); recordSaved = false }
        return
    }

    val question = pool[index]
    Column(Modifier.fillMaxSize().background(Background).statusBarsPadding().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("${index + 1}/${pool.size}", fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            Surface(shape = RoundedCornerShape(50), color = Orange.copy(alpha = 0.25f)) {
                Text(" $seconds s ", modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), style = MaterialTheme.typography.labelLarge)
            }
        }
        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { (index + 1).toFloat() / pool.size },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(20.dp)),
            color = Purple,
            trackColor = Purple.copy(alpha = 0.12f)
        )
        Spacer(Modifier.height(24.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(20.dp)) {
                Text(question.category.label.uppercase(), style = MaterialTheme.typography.labelMedium, color = Purple)
                Spacer(Modifier.height(8.dp))
                Text(question.prompt, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(16.dp))
        question.options.forEachIndexed { optionIndex, option ->
            val isSelected = selected == optionIndex
            Surface(
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                shape = RoundedCornerShape(16.dp),
                color = if (isSelected) Purple.copy(alpha = 0.12f) else Color.White,
                border = androidx.compose.foundation.BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) Purple else Color(0xFFE3DFEA)),
                onClick = { if (selected == -1) selected = optionIndex }
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(32.dp).clip(CircleShape).background(if (isSelected) Purple else Color(0xFFF0EDF5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(('A' + optionIndex).toString(), color = if (isSelected) Color.White else Color.DarkGray, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(option, modifier = Modifier.weight(1f))
                }
            }
        }
        Spacer(Modifier.weight(1f))
        AnimatedVisibility(selected >= 0) {
            val correct = selected == question.correctIndex
            Column {
                Text(if (correct) "Correct!" else "Not quite.", color = if (correct) Color(0xFF247A4B) else Color(0xFFB3261E), fontWeight = FontWeight.Bold)
                Text(question.explanation, style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(
            modifier = Modifier.fillMaxWidth().height(56.dp),
            enabled = selected >= 0,
            shape = RoundedCornerShape(16.dp),
            onClick = {
                answers.add(selected)
                if (index == pool.lastIndex) finished = true else { index++; selected = -1 }
            }
        ) { Text(if (index == pool.lastIndex) "Finish test" else "Next question", fontWeight = FontWeight.Bold) }
    }
}

@Composable
fun ResultScreen(score: Int, total: Int, seconds: Int, onRestart: () -> Unit) {
    val percentage = if (total == 0) 0 else score * 100 / total
    val title = when {
        percentage >= 80 -> "Excellent"
        percentage >= 60 -> "Good progress"
        else -> "Keep practicing"
    }
    Column(
        Modifier.fillMaxSize().background(Background).statusBarsPadding().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(Modifier.size(140.dp).clip(CircleShape).background(Purple.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$percentage%", style = MaterialTheme.typography.headlineLarge, color = Purple, fontWeight = FontWeight.Bold)
                Text("$score / $total", color = Color.Gray)
            }
        }
        Spacer(Modifier.height(20.dp))
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Completed in ${seconds / 60}m ${seconds % 60}s", color = Color.Gray)
        Spacer(Modifier.height(28.dp))
        Button(onClick = onRestart, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(16.dp)) { Text("Restart test") }
    }
}

@Composable
fun HistoryScreen(records: List<TestRecord>, onBack: () -> Unit) {
    ScreenScaffold("Test history", onBack) {
        if (records.isEmpty()) {
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Icon(Icons.Default.History, null, tint = Purple.copy(alpha = 0.35f), modifier = Modifier.size(64.dp))
                Spacer(Modifier.height(12.dp))
                Text("No attempts yet", fontWeight = FontWeight.Bold)
                Text("Complete a test to see its score here.", color = Color.Gray)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
                itemsIndexed(records) { _, record -> RecordCard(record) }
            }
        }
    }
}

@Composable
fun RecordCard(record: TestRecord) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(54.dp).clip(CircleShape).background(Purple.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
                Text("${record.percentage}%", color = Purple, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(record.category, fontWeight = FontWeight.Bold)
                Text(record.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("${record.score}/${record.total}", fontWeight = FontWeight.Bold)
                Text("${record.durationSeconds}s", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
        }
    }
}

@Composable
fun ProfileScreen(profile: UserProfile, onBack: () -> Unit, onSave: (UserProfile) -> Unit) {
    var name by remember { mutableStateOf(profile.name) }
    var level by remember { mutableStateOf(profile.level) }
    ScreenScaffold("Profile", onBack) {
        OutlinedTextField(name, { name = it }, label = { Text("Display name") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Text("English level", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        listOf("Beginner", "Intermediate", "Advanced").forEach { item ->
            FilterChip(selected = level == item, onClick = { level = item }, label = { Text(item) }, modifier = Modifier.padding(end = 8.dp))
        }
        Spacer(Modifier.weight(1f))
        Button(onClick = { onSave(UserProfile(name.trim(), level)) }, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(16.dp)) { Text("Save profile") }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun ReferencesScreen(onBack: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    val sections = listOf(
        Triple("Syntactic Knowledge", listOf("Sentence structure", "Tenses", "Subject-verb agreement", "Passive voice", "Reported speech", "Conditionals", "Relative clauses", "Modals", "Word order"), "https://learnenglish.britishcouncil.org/grammar"),
        Triple("Lexical Knowledge", listOf("Synonyms", "Antonyms", "Word families", "Collocations", "Phrasal verbs", "Idioms", "Derivatives", "Word formation", "Contextual meaning"), "https://learnenglish.britishcouncil.org/vocabulary")
    )
    ScreenScaffold("Reference material", onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
            sections.forEach { (title, topics, url) ->
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Purple)
                            Spacer(Modifier.height(10.dp))
                            topics.forEach { topic ->
                                Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.CheckCircle, null, tint = Orange, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(topic)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            TextButton(onClick = { uriHandler.openUri(url) }) {
                                Icon(Icons.Default.OpenInNew, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Open British Council $title guide")
                            }
                        }
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                    Row(
                        Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Cambridge Dictionary", fontWeight = FontWeight.Bold)
                            Text("Look up words and examples.", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }
                        TextButton(onClick = { uriHandler.openUri("https://dictionary.cambridge.org/") }) {
                            Text("Open")
                        }
                    }
                }
            }
        }
    }
}
