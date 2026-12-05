package ai.vitalia.android.ui.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.R
import ai.vitalia.android.ui.components.VitaliaDialog
import ai.vitalia.android.ui.components.VitaliaDialogType
import ai.vitalia.android.ui.validation.InputValidation

private val gradient = Brush.linearGradient(listOf(Color(0xFF8B5CF6), Color(0xFFD946EF)))
private val muted = Color(0xFF9CA3AF)
private val LocalDarkOnboarding = staticCompositionLocalOf { true }
private val healthGradient = Brush.linearGradient(listOf(Color(0xFFA855F7), Color(0xFFEC4899)))

@Composable
fun ProfileOnboarding(darkTheme: Boolean, onNext: () -> Unit) {
    CompositionLocalProvider(LocalDarkOnboarding provides darkTheme) {
        ProfileOnboardingContent(onNext)
    }
}

@Composable
private fun ProfileOnboardingContent(onNext: () -> Unit) {
    val dark = LocalDarkOnboarding.current
    var gender by rememberSaveable { mutableStateOf("Male") }
    var activity by rememberSaveable { mutableStateOf("Sedentary") }
    var height by rememberSaveable { mutableStateOf("") }
    var weight by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    var validationMessage by remember { mutableStateOf<String?>(null) }
    validationMessage?.let { message ->
        VitaliaDialog(type = VitaliaDialogType.Warning, title = "Check your information", message = message, darkTheme = dark, onDismiss = { validationMessage = null }, primaryLabel = "Try Again", onPrimary = { validationMessage = null })
    }
    Column(Modifier.fillMaxSize().background(if (dark) Color.Black else Color(0xFFF8FAFC)).statusBarsPadding().navigationBarsPadding().verticalScroll(rememberScrollState()).padding(start = 24.dp, end = 24.dp, top = 40.dp, bottom = 32.dp)) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Before we Start!!", color = if (dark) Color.White else Color(0xFF0F172A), fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Complete your profile", color = if (dark) Color(0xFFE5E7EB) else Color(0xFF475569), fontSize = 16.sp)
            Spacer(Modifier.height(28.dp))
            Surface(Modifier.size(96.dp), shape = CircleShape, color = if (dark) Color(0xFF1C1C1E) else Color.White, border = BorderStroke(2.dp, Color(0x80A855F7))) {
                Box(contentAlignment = Alignment.Center) {
                    androidx.compose.foundation.Canvas(Modifier.size(48.dp)) {
                        drawCircle(if (dark) muted else Color(0xFF94A3B8), radius = size.width * .20f, center = androidx.compose.ui.geometry.Offset(size.width / 2, size.height * .28f))
                        drawRoundRect(if (dark) muted else Color(0xFF94A3B8), topLeft = androidx.compose.ui.geometry.Offset(size.width * .1f, size.height * .55f), size = androidx.compose.ui.geometry.Size(size.width * .8f, size.height * .4f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(size.width * .22f))
                    }
                    Box(Modifier.align(Alignment.BottomEnd).size(28.dp).background(healthGradient, CircleShape).border(2.dp, if (dark) Color.Black else Color(0xFFF8FAFC), CircleShape), contentAlignment = Alignment.Center) { Icon(painterResource(R.drawable.ic_camera), contentDescription = "Profile picture", tint = Color.White, modifier = Modifier.size(14.dp)) }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
        SectionTitle("Select Gender")
        listOf("Male", "Female").forEach { option -> SelectRow(option, gender == option, { gender = option }) }
        Spacer(Modifier.height(20.dp))
        OnboardingField(height, { height = it }, "Height (cm)", KeyboardType.Decimal, 60)
        Spacer(Modifier.height(14.dp))
        OnboardingField(weight, { weight = it }, "Weight (KG)", KeyboardType.Decimal, 60)
        Spacer(Modifier.height(14.dp))
        OnboardingField(age, { age = it }, "Age", KeyboardType.Number, 60)
        Spacer(Modifier.height(24.dp))
        SectionTitle("Set Activity level")
        listOf("Sedentary", "Somewhat Active", "Active", "Insanely Active").forEach { option -> SelectRow(option, activity == option, { activity = option }) }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) { ActionButton("Next", {
            val error = InputValidation.profile(height, weight, age, gender, activity)
            if (error == null) onNext() else validationMessage = error
        }, Modifier.width(116.dp).height(46.dp)) }
    }
}

@Composable
fun HealthOnboarding(darkTheme: Boolean, onComplete: () -> Unit) {
    CompositionLocalProvider(LocalDarkOnboarding provides darkTheme) {
        HealthOnboardingContent(onComplete)
    }
}

@Composable
private fun HealthOnboardingContent(onComplete: () -> Unit) {
    val dark = LocalDarkOnboarding.current
    var dietary by rememberSaveable { mutableStateOf(setOf("Vegetarian")) }
    var goals by rememberSaveable { mutableStateOf(setOf("Weight Loss")) }
    var allergies by rememberSaveable { mutableStateOf(emptySet<String>()) }
    var sugar by rememberSaveable { mutableStateOf("") }
    var pressure by rememberSaveable { mutableStateOf("") }
    var cholesterol by rememberSaveable { mutableStateOf("") }
    var heart by rememberSaveable { mutableStateOf("") }
    var validationMessage by remember { mutableStateOf<String?>(null) }
    validationMessage?.let { message ->
        VitaliaDialog(type = VitaliaDialogType.Warning, title = "Check your information", message = message, darkTheme = dark, onDismiss = { validationMessage = null }, primaryLabel = "Try Again", onPrimary = { validationMessage = null })
    }
    Column(Modifier.fillMaxSize().background(if (dark) Color.Black else Color(0xFFF8FAFC)).statusBarsPadding().navigationBarsPadding().verticalScroll(rememberScrollState()).padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 32.dp)) {
        Text("Add Health Info", modifier = Modifier.align(Alignment.CenterHorizontally), color = if (dark) Color.White else Color(0xFF0F172A), fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        SectionTitle("Dietary Preferences")
        listOf("Vegetarian", "Non Vegetarian", "Jain", "Vegan").forEach { item -> SelectRow(item, item in dietary, { dietary = if (item in dietary) dietary - item else dietary + item }, 14) }
        Spacer(Modifier.height(24.dp))
        SectionTitle("Health and Lifestyle Goals")
        listOf("Weight Loss", "Cardio Training", "Strength Training", "Healthy Heart").forEach { item -> SelectRow(item, item in goals, { goals = if (item in goals) goals - item else goals + item }, 14) }
        Spacer(Modifier.height(24.dp))
        OnboardingField(sugar, { sugar = it }, "Blood Sugar (mg/dL)", KeyboardType.Decimal, 56)
        Spacer(Modifier.height(12.dp))
        OnboardingField(pressure, { pressure = it }, "Blood Pressure (mmHg)", KeyboardType.Text, 56)
        Spacer(Modifier.height(12.dp))
        OnboardingField(cholesterol, { cholesterol = it }, "Cholesterol (mg/dL)", KeyboardType.Decimal, 56)
        Spacer(Modifier.height(12.dp))
        OnboardingField(heart, { heart = it }, "Heart Rate (bpm)", KeyboardType.Number, 56)
        Spacer(Modifier.height(28.dp))
        SectionTitle("Allergies and Aversions")
        val items = listOf("🥜" to "Peanuts", "🥛" to "Dairy", "🌾" to "Gluten", "🦐" to "Shellfish", "🫘" to "Soy", "🥚" to "Eggs", "🌰" to "Tree Nuts", "🐟" to "Fish", "🥯" to "Sesame")
        items.chunked(3).forEach { row ->
            Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { (icon, name) ->
                    val selected = name in allergies
                    Surface(Modifier.weight(1f).height(96.dp).toggleable(selected, role = Role.Checkbox, onValueChange = { allergies = if (it) allergies + name else allergies - name }), shape = RoundedCornerShape(16.dp), color = if (selected) { if (dark) Color(0xFF25152F) else Color(0xFFFAF5FF) } else if (dark) Color(0xFF141418) else Color.White, border = BorderStroke(1.dp, if (selected) Color(0xFFA855F7) else if (dark) Color(0xFF2C2C34) else Color(0xFFE2E8F0))) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) { Text(icon, fontSize = 24.sp); Spacer(Modifier.height(6.dp)); Text(name, color = if (dark) Color(0xFFD1D5DB) else if (selected) Color(0xFF581C87) else Color(0xFF334155), fontSize = 12.sp, fontWeight = FontWeight.Medium) }
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        ActionButton("Complete", {
            val error = InputValidation.health(sugar, pressure, cholesterol, heart)
            if (error == null) onComplete() else validationMessage = error
        }, Modifier.fillMaxWidth().height(56.dp))
    }
}

@Composable
private fun SectionTitle(text: String) { Text(text, color = if (LocalDarkOnboarding.current) Color.White else Color(0xFF0F172A), fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 12.dp)) }

@Composable
private fun SelectRow(text: String, selected: Boolean, onClick: () -> Unit, size: Int = 16) {
    val dark = LocalDarkOnboarding.current
    val unchecked = if (dark) Color(0xFFE5E7EB) else Color(0xFFE2E8F0)
    Row(Modifier.fillMaxWidth().toggleable(selected, role = Role.Checkbox, onValueChange = { onClick() }).padding(bottom = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(if (size == 14) 22.dp else 24.dp).clip(RoundedCornerShape(6.dp)).background(if (selected) { if (size == 14) healthGradient else gradient } else Brush.linearGradient(listOf(unchecked, unchecked))))
        Spacer(Modifier.width(12.dp))
        Text(text, color = if (dark) { if (size == 14) Color(0xFFD1D5DB) else muted } else if (size == 14) Color(0xFF334155) else Color(0xFF475569), fontSize = size.sp)
    }
}

@Composable
private fun OnboardingField(value: String, onChange: (String) -> Unit, hint: String, keyboard: KeyboardType, height: Int) {
    val dark = LocalDarkOnboarding.current
    val shape = RoundedCornerShape(if (height == 56) 16.dp else 22.dp)
    BasicTextField(
        value = value,
        onValueChange = onChange,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboard),
        textStyle = TextStyle(color = if (dark) Color.White else Color(0xFF0F172A), fontSize = if (height == 56) 14.sp else 16.sp),
        cursorBrush = SolidColor(if (dark) Color.White else Color(0xFFA855F7)),
        modifier = Modifier.fillMaxWidth().height(height.dp)
            .background(if (dark) { if (height == 56) Color(0xFF18181C) else Color(0xFF212327) } else Color.White, shape)
            .then(if (!dark) Modifier.border(1.dp, Color(0xFFE2E8F0), shape) else Modifier)
            .padding(horizontal = 20.dp),
        decorationBox = { inner -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) {
            if (value.isEmpty()) Text(hint, color = if (dark) muted else Color(0xFF94A3B8), fontSize = if (height == 56) 14.sp else 16.sp)
            inner()
        } }
    )
}

@Composable
private fun ActionButton(text: String, onClick: () -> Unit, modifier: Modifier) {
    Box(modifier.clip(CircleShape).background(if (text == "Complete") healthGradient else gradient).clickable(onClick = onClick), contentAlignment = Alignment.Center) { Text(text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
}
