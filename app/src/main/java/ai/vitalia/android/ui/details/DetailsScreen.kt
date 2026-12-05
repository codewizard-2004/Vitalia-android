package ai.vitalia.android.ui.details

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.ui.home.NutriScore
import ai.vitalia.android.ui.home.RemoteImage
import ai.vitalia.android.R

private val purple = Brush.horizontalGradient(listOf(Color(0xFF8B5CF6), Color(0xFFD946EF)))
private val muted = Color(0xFFA1A1AA)
private val LocalDarkDetails = staticCompositionLocalOf { true }

data class DetailsProduct(val name: String, val description: String, val imageUrl: String, val nutriGrade: Char, val score: Int?)

@Composable
fun DetailsScreen(product: DetailsProduct, darkTheme: Boolean, onBack: () -> Unit) {
    CompositionLocalProvider(LocalDarkDetails provides darkTheme) { DetailsContent(product, onBack) }
}

@Composable
private fun DetailsContent(product: DetailsProduct, onBack: () -> Unit) {
    val dark = LocalDarkDetails.current
    var nutrition by rememberSaveable(product.name) { mutableStateOf(false) }
    var bookmarked by rememberSaveable(product.name) { mutableStateOf(false) }
    var feedback by rememberSaveable(product.name) { mutableStateOf(0) }
    Column(Modifier.fillMaxSize().background(if (dark) Color.Black else Color(0xFFF2F2F7)).statusBarsPadding().navigationBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = "Go back", modifier = Modifier.size(48.dp).clickable(role = Role.Button, onClick = onBack).padding(12.dp), tint = if (dark) Color.White else Color(0xFF0F172A))
            Icon(painterResource(if (bookmarked) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark_outline), contentDescription = if (bookmarked) "Remove bookmark" else "Bookmark", modifier = Modifier.size(48.dp).clickable(role = Role.Button, onClick = { bookmarked = !bookmarked }).padding(12.dp), tint = if (dark) Color.White else Color(0xFF0F172A))
        }
        Column(Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()).padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            ProductSummary(product, feedback, { feedback = if (feedback == it) 0 else it })
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DetailsTab("Ingredients", !nutrition, { nutrition = false }, Modifier.weight(1f))
                DetailsTab("Nutrition", nutrition, { nutrition = true }, Modifier.weight(1f))
            }
            if (product.name != "Lay's Classic") {
                Surface(shape = RoundedCornerShape(24.dp), color = if (dark) Color(0xFF161618) else Color.White, modifier = Modifier.fillMaxWidth()) {
                    Text(if (nutrition) "Nutrition information is not available for this sample product." else "Ingredient information is not available for this sample product.", modifier = Modifier.padding(20.dp), color = if (dark) Color(0xFFD4D4D8) else Color(0xFF475569), fontSize = 14.sp, lineHeight = 21.sp)
                }
            } else if (nutrition) {
                NutritionFacts()
            } else {
                IngredientFacts()
            }
        }
    }
}

@Composable
private fun ProductSummary(product: DetailsProduct, feedback: Int, onFeedback: (Int) -> Unit) {
    val dark = LocalDarkDetails.current
    val secondary = if (dark) muted else Color(0xFF64748B)
    Surface(shape = RoundedCornerShape(24.dp), color = if (dark) Color(0xFF161618) else Color.White, border = BorderStroke(1.dp, if (dark) Color.White.copy(alpha = .05f) else Color(0xFFE2E8F0))) {
        Row(Modifier.fillMaxWidth().heightIn(min = 165.dp).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.width(96.dp).height(150.dp).clip(RoundedCornerShape(16.dp)).background(if (dark) Color(0xFF1C1C1E) else Color(0xFFF2F2F7))) {
                RemoteImage(product.imageUrl, product.name, Modifier.fillMaxSize())
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.SpaceBetween) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    FeedbackIcon(R.drawable.ic_thumb_up, "Thumbs up", feedback == 1) { onFeedback(1) }
                    FeedbackIcon(R.drawable.ic_thumb_down, "Thumbs down", feedback == -1) { onFeedback(-1) }
                }
                Text(product.name, color = if (dark) Color.White else Color(0xFF0F172A), fontSize = 18.sp, fontWeight = FontWeight.Bold, lineHeight = 22.sp)
                Text(product.description, color = secondary, fontSize = 12.sp)
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = if (dark) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                    Column {
                        Text("Health Score", color = secondary, fontSize = 11.sp)
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(product.score?.toString() ?: "—", color = if ((product.score ?: 0) >= 80) (if (dark) Color(0xFF22C55E) else Color(0xFF16A34A)) else if ((product.score ?: 0) >= 60) (if (dark) Color(0xFF84CC16) else Color(0xFF65A30D)) else Color(0xFFF97316), fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            if (product.score != null) Text("/100", color = secondary, fontSize = 12.sp)
                        }
                    }
                    Column { Text("Nutri-Score", color = secondary, fontSize = 11.sp); Spacer(Modifier.height(4.dp)); NutriScore(product.nutriGrade, darkTheme = dark) }
                }
            }
        }
    }
}

@Composable
private fun FeedbackIcon(icon: Int, label: String, selected: Boolean, onClick: () -> Unit) {
    val dark = LocalDarkDetails.current
    Box(Modifier.size(48.dp).clickable(role = Role.Button, onClickLabel = label, onClick = onClick), contentAlignment = Alignment.Center) {
        Box(Modifier.size(28.dp).background(if (selected) Color(0xFF5B3CC4) else if (dark) Color.White.copy(alpha = .05f) else Color(0xFFF1F5F9), CircleShape), contentAlignment = Alignment.Center) {
            Icon(painterResource(icon), contentDescription = label, modifier = Modifier.size(16.dp), tint = if (selected) Color.White else if (dark) muted else Color(0xFF64748B))
        }
    }
}

@Composable
private fun DetailsTab(label: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val dark = LocalDarkDetails.current
    Surface(onClick = onClick, modifier = modifier, shape = CircleShape, color = if (selected) Color.Transparent else if (dark) Color(0xFF121214) else Color.White, border = if (selected) null else BorderStroke(1.5.dp, Color(0xFFA855F7))) {
        Box(Modifier.then(if (selected) Modifier.background(purple) else Modifier).padding(vertical = 10.dp), contentAlignment = Alignment.Center) { Text(label, color = if (selected || dark) Color.White else Color(0xFF6B21A8), fontSize = 14.sp, fontWeight = FontWeight.Medium) }
    }
}

@Composable
private fun IngredientFacts() {
    val dark = LocalDarkDetails.current
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        InfoCard("Hazardous Ingredients", if (dark) Color(0xFF5B3CC4) else Color(0xFFEDE9FE), 220, if (dark) Color.White else Color(0xFF3B0764), if (dark) null else Color(0xFFE9D5FF)) {
            Text("•  High Sodium: 170mg per serving (7% DV), contributes to elevated blood pressure.\n\n•  Refined Vegetable Oil: Sunflower, corn, and/or canola oil high in omega-6 fatty acids.", color = if (dark) Color(0xFFF3E8FF) else Color(0xFF581C87), fontSize = 14.sp, lineHeight = 21.sp)
        }
        InfoCard("Allergens", if (dark) Color(0xFF381818) else Color(0xFFFEE2E2), 200, if (dark) Color.White else Color(0xFF450A0A), if (dark) null else Color(0xFFFECACA)) {
            Text("No primary allergens declared in standard recipe. May contain trace amounts of Milk and Soy due to shared manufacturing equipment.", color = if (dark) Color(0xFFFEE2E2) else Color(0xFF881337), fontSize = 14.sp, lineHeight = 22.sp)
        }
        InfoCard("Long Term Effects", if (dark) Color(0xFF543030) else Color(0xFFFFF1F2), 280, if (dark) Color.White else Color(0xFF4C0519), if (dark) null else Color(0xFFFECDD3)) {
            Surface(shape = RoundedCornerShape(20.dp), color = if (dark) Color(0xFF222224) else Color.White, border = if (dark) null else BorderStroke(1.dp, Color(0xFFFFE4E6))) {
                Text("•  Increased risk of hypertension and cardiovascular strain from frequent sodium intake.\n\n•  Low satiety and calorie-dense profile may contribute to weight gain over time.", modifier = Modifier.padding(16.dp), color = if (dark) Color(0xFFD4D4D8) else Color(0xFF334155), fontSize = 14.sp, lineHeight = 21.sp)
            }
            Spacer(Modifier.height(14.dp))
            Text("Recommended Consumption: Limit to occasional servings", color = if (dark) Color(0xFFFEE2E2) else Color(0xFF881337), fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun InfoCard(title: String, color: Color, minHeight: Int, headingColor: Color, borderColor: Color?, content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier = Modifier.fillMaxWidth().heightIn(min = minHeight.dp), shape = RoundedCornerShape(28.dp), color = color, border = borderColor?.let { BorderStroke(1.dp, it) }) {
        Column(Modifier.padding(20.dp)) { Text(title, color = headingColor, fontSize = 20.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.height(12.dp)); content() }
    }
}

@Composable
private fun NutritionFacts() {
    val dark = LocalDarkDetails.current
    val secondary = if (dark) muted else Color(0xFF64748B)
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Nutrition Facts", color = if (dark) Color.White else Color(0xFF0F172A), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Per 1 oz (28g) serving", color = secondary, fontSize = 12.sp)
        }
        listOf(listOf(Triple("Calories", "160", "kcal"), Triple("Total Fat", "10", "g")), listOf(Triple("Saturated Fat", "1.5", "g"), Triple("Sodium", "170", "mg")), listOf(Triple("Carbohydrates", "15", "g"), Triple("Protein", "2", "g"))).forEach { pair ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                pair.forEach { (name, amount, unit) ->
                    Surface(Modifier.weight(1f), shape = RoundedCornerShape(22.dp), color = if (dark) Color(0xFF161618) else Color.White, border = BorderStroke(1.dp, if (dark) Color.White.copy(alpha = .05f) else Color(0xFFE2E8F0))) {
                        Column(Modifier.padding(16.dp)) {
                            Text(name, color = secondary, fontSize = 12.sp)
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(amount, color = when (name) { "Total Fat" -> if (dark) Color(0xFFFB923C) else Color(0xFFF97316); "Sodium" -> if (dark) Color(0xFFF87171) else Color(0xFFDC2626); "Protein" -> if (dark) Color(0xFF34D399) else Color(0xFF059669); else -> if (dark) Color.White else Color(0xFF0F172A) }, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                Text(" $unit", color = secondary, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
