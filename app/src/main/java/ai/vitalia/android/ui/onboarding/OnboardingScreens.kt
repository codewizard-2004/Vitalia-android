package ai.vitalia.android.ui.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val gradient = Brush.linearGradient(listOf(Color(0xFF8B5CF6), Color(0xFFD946EF)))
private val muted = Color(0xFF9CA3AF)

@Composable
fun ProfileOnboarding(onNext: () -> Unit) {
    var gender by rememberSaveable { mutableStateOf("Male") }
    var activity by rememberSaveable { mutableStateOf("Sedentary") }
    var height by rememberSaveable { mutableStateOf("") }
    var weight by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Color.Black).navigationBarsPadding().verticalScroll(rememberScrollState()).padding(start = 24.dp, end = 24.dp, top = 40.dp, bottom = 32.dp)) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Before we Start!!", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Complete your profile", color = Color(0xFFE5E7EB), fontSize = 16.sp)
            Spacer(Modifier.height(28.dp))
            Surface(Modifier.size(96.dp), shape = CircleShape, color = Color(0xFF1C1C1E), border = BorderStroke(2.dp, Color(0x80A855F7))) {
                Box(contentAlignment = Alignment.Center) {
                    androidx.compose.foundation.Canvas(Modifier.size(48.dp)) {
                        drawCircle(muted, radius = size.width * .20f, center = androidx.compose.ui.geometry.Offset(size.width / 2, size.height * .28f))
                        drawRoundRect(muted, topLeft = androidx.compose.ui.geometry.Offset(size.width * .1f, size.height * .55f), size = androidx.compose.ui.geometry.Size(size.width * .8f, size.height * .4f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(size.width * .22f))
                    }
                    Box(Modifier.align(Alignment.BottomEnd).size(28.dp).background(gradient, CircleShape), contentAlignment = Alignment.Center) { Text("+", color = Color.White, fontSize = 18.sp) }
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
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) { ActionButton("Next", onNext, Modifier.width(116.dp).height(46.dp)) }
    }
}

@Composable
fun HealthOnboarding(onComplete: () -> Unit) {
    var dietary by rememberSaveable { mutableStateOf(setOf("Vegetarian")) }
    var goals by rememberSaveable { mutableStateOf(setOf("Weight Loss")) }
    var allergies by rememberSaveable { mutableStateOf(emptySet<String>()) }
    var sugar by rememberSaveable { mutableStateOf("") }
    var pressure by rememberSaveable { mutableStateOf("") }
    var cholesterol by rememberSaveable { mutableStateOf("") }
    var heart by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Color.Black).navigationBarsPadding().verticalScroll(rememberScrollState()).padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 32.dp)) {
        Text("Add Health Info", modifier = Modifier.align(Alignment.CenterHorizontally), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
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
                    Surface(Modifier.weight(1f).height(96.dp).toggleable(selected, role = Role.Checkbox, onValueChange = { allergies = if (it) allergies + name else allergies - name }), shape = RoundedCornerShape(16.dp), color = if (selected) Color(0xFF25152F) else Color(0xFF141418), border = BorderStroke(1.dp, if (selected) Color(0xFFA855F7) else Color(0xFF2C2C34))) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) { Text(icon, fontSize = 24.sp); Spacer(Modifier.height(6.dp)); Text(name, color = Color(0xFFD1D5DB), fontSize = 12.sp, fontWeight = FontWeight.Medium) }
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        ActionButton("Complete", onComplete, Modifier.fillMaxWidth().height(56.dp))
    }
}

@Composable
private fun SectionTitle(text: String) { Text(text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 12.dp)) }

@Composable
private fun SelectRow(text: String, selected: Boolean, onClick: () -> Unit, size: Int = 16) {
    Row(Modifier.fillMaxWidth().toggleable(selected, role = Role.Checkbox, onValueChange = { onClick() }).padding(bottom = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(24.dp).clip(RoundedCornerShape(6.dp)).background(if (selected) gradient else Brush.linearGradient(listOf(Color(0xFFE5E7EB), Color(0xFFE5E7EB)))))
        Spacer(Modifier.width(12.dp))
        Text(text, color = if (size == 14) Color(0xFFD1D5DB) else muted, fontSize = size.sp)
    }
}

@Composable
private fun OnboardingField(value: String, onChange: (String) -> Unit, hint: String, keyboard: KeyboardType, height: Int) {
    BasicTextField(value = value, onValueChange = onChange, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = keyboard), textStyle = TextStyle(color = Color.White, fontSize = if (height == 56) 14.sp else 16.sp), modifier = Modifier.fillMaxWidth().height(height.dp).background(if (height == 56) Color(0xFF18181C) else Color(0xFF212327), RoundedCornerShape(if (height == 56) 16.dp else 22.dp)).padding(horizontal = 20.dp), decorationBox = { inner -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) { if (value.isEmpty()) Text(hint, color = muted, fontSize = if (height == 56) 14.sp else 16.sp); inner() } })
}

@Composable
private fun ActionButton(text: String, onClick: () -> Unit, modifier: Modifier) {
    Box(modifier.clip(CircleShape).background(gradient).clickable(onClick = onClick), contentAlignment = Alignment.Center) { Text(text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
}
