package ai.vitalia.android.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.graphics.BitmapFactory
import java.net.HttpURLConnection
import java.net.URL
import ai.vitalia.android.R
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.ui.theme.VitaliaAccent
import ai.vitalia.android.ui.theme.VitaliaBackground
import ai.vitalia.android.ui.theme.VitaliaCaution
import ai.vitalia.android.ui.theme.VitaliaGood
import ai.vitalia.android.ui.theme.VitaliaPoor
import ai.vitalia.android.ui.theme.VitaliaSurface
import ai.vitalia.android.ui.theme.VitaliaSurfaceElevated
import ai.vitalia.android.ui.theme.VitaliaTextMuted

private const val productImage1 = "https://lh3.googleusercontent.com/aida-public/AB6AXuDLLyPG0tbC68aNSg94-8iJltQQfHooJFfAJKRlJ98AlIzzu-HkvyL08TvrYUjsh3yOxWEf7-IwDs8fUOsYCpQApd_lTEZG4YfZD_2jtHw9oH5A8P9AQLqTGlzYv0OnbafOrTcCRwWG4URJL-n_gfW23z7ieXOmUs-1JbLOtdATyzWvTOASaK9rhPfeud-U_4elSO4b3pnxhMIvjdv83XMEpT32zJnd8AIjAC89Isv-"
private const val productImage2 = "https://lh3.googleusercontent.com/aida-public/AB6AXuAmvfJiFagFv2nzF5lToqdGkITXvnssuMkzQjjgybdF-eJMyJ8FIfQ3lKoIWXqyFQkPwWT1vaYi99rRaqKVzhBKgWBoPzqJtH2Cr8dOdssk-QOSv_fJqhRHLIsHIlPM-f1MG-kT3C-uHfyTwg2gtmstniBwDhqXa2fJtHvkwKn2EIYRuEFeO0iqrZxzEPw83XN2zvQDUAta5ndyCjeQ5zidwlXmig_wClJImvKZqGPh"
private const val productImage3 = "https://lh3.googleusercontent.com/aida-public/AB6AXuAd1jct7aUDm0KjXfqm2DMqPA8I177JDn_F_tE7DQwAh8Uq_7TIcc4GCHF4TKa4MzH3XUkfmaL_PInzuV5zVCj95-gTHIBsnI23VjG7tR9bJ2ddDQ_LzJ0a_yuDRigOg-OZiCQCtzDf2rHsg8zafyiZ1dn-TQ8jsrHnEf3FmcjXizDBLRuflCA75ko0A0BPT8lptiT1du-5E8ox_YhdAsb43fm7Fx7CrcTHbzUr5P2R"
private const val recipeImage0 = "https://lh3.googleusercontent.com/aida-public/AB6AXuAkDxhc7UG0gBm_S0ufAPAIop5tnE51nCHShlBd8UYxm_MKqFp6MxSMt1rtLCA5loXuj8U2xMTrH0Bd5iGulS9EU6rQkK7fgDbX6ibcll6b6xF6PoqhPmsMYCRaG9U0Ih1AIHAoGurb7FbHI60HaNRYt7S12oWYowcfCiMQuxS9z1-lSFAUyphs8Ebwdtmz8Q_qiJd0ncarvTXTULtytXRdKGy5hJsOuYdH5HSr_vk5"
private const val recipeImage1 = "https://lh3.googleusercontent.com/aida-public/AB6AXuD9j_V60-zgkS4hQnoOs0LrgS39QYkCYwprbb8ruk6aO9xdzCGCz-r3VF0bSRpEGFAQQzopdIkSixim42GFh-yeXP1GJeNahjC_6lXiK-rI5TZ6dQjUJxt2vRyi8CBxedm4F3caQZsqfaX6BTkQj_Q-P74CSc3Ce4UVzzUylOfwpFUsxzTR4GShH9ZjpkElDh9lDTNC_wvJFwQnf_upR7bRQQBY4RWL8F03xTIeDwfg"
private const val recipeImage2 = "https://lh3.googleusercontent.com/aida-public/AB6AXuBcwTFmzvd1MC5fbAV3raNG29lHSIwwoRLJ6OE_KmHB6I2NXj2gObGYwkiyAGRx8QbRC_0SJcgMwl5nrDuQOFHTwbRZ8xPpGkCdrnvgwxdfDL8fQUIPiG777kU5iwZj3etHS01y90u8rOz9LB0WmLn3d0Xsujj8Mm9TJnskO-xP4rABL_Po_z6b8wEvKME96rtoE3gt4URxzMIDoU_kuNNC5Ma8UIZtt4hfF-_xXIae"

data class ProductCardData(val name: String, val detail: String, val caption: String, val score: Int, val nutriGrade: Char, val imageUrl: String)

private val history = listOf(
    ProductCardData("Lay's Classic", "Potato Chips", "Today, 8:30 AM", 32, 'D', productImage1),
    ProductCardData("Oat Milk", "Unsweetened", "Yesterday, 6:15 PM", 88, 'A', productImage2),
    ProductCardData("Dark Chocolate", "70% Cocoa", "Oct 12, 2:00 PM", 74, 'B', productImage3)
)
private val suggestions = listOf(
    ProductCardData("Baked Veggie Chips", "Root Vegetables", "Smart Swap", 77, 'B', productImage1),
    ProductCardData("Organic Chia Seeds", "Morning Fiber", "Tip of the Day", 89, 'A', productImage2),
    ProductCardData("Greek Yogurt", "Zero Added Sugar", "Healthy Pick", 92, 'A', productImage2)
)

@Composable
fun HomeScreen(darkTheme: Boolean = true, onProfile: () -> Unit = {}, onSearch: (String) -> Unit = {}, onProduct: (ProductCardData) -> Unit = {}, onScanner: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(if (darkTheme) VitaliaBackground else Color(0xFFF2F2F7)).statusBarsPadding().navigationBarsPadding()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                SearchPill(value = "", onValueChange = onSearch, darkTheme = darkTheme, modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 18.dp))
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    Text("Hi, Dummy", color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 34.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.7).sp)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(painterResource(R.drawable.ic_profile_shield), contentDescription = null, tint = VitaliaCaution, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Prime member", color = if (darkTheme) Color(0xFFE2DFE5) else Color(0xFF334155), fontSize = 14.sp)
                    }
                }
            }
            item {
                Column {
                    SectionTitle("Scanned History", Modifier.padding(horizontal = 20.dp), darkTheme)
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        history.forEach { product -> ProductCard(product, darkTheme = darkTheme, onClick = { onProduct(product) }) }
                    }
                }
            }
            item {
                Column {
                    SectionTitle("Recommended for you", Modifier.padding(horizontal = 20.dp), darkTheme)
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        suggestions.forEach { product -> ProductCard(product, darkTheme = darkTheme, onClick = { onProduct(product) }) }
                    }
                }
            }
            item {
                Column {
                    SectionTitle("Recipies For You", Modifier.padding(horizontal = 20.dp), darkTheme)
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        RecipeCard("Avocado Quinoa Bowl", "15 min • 420 kcal", "High Fiber", recipeImage0, darkTheme)
                        RecipeCard("Berry Chia Overnight Oats", "10 min • 310 kcal", "Antioxidants", recipeImage1, darkTheme)
                        RecipeCard("Grilled Salmon & Greens", "20 min • 480 kcal", "Omega-3 Rich", recipeImage2, darkTheme)
                    }
                }
            }
            item {
                Column {
                    SectionTitle("What's New", Modifier.padding(horizontal = 20.dp), darkTheme)
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        ArticleCard("Understanding Ultra-Processed Foods", "Dr. Sarah Jenkins, MD", "Nutrition Specialist", "4 min read", darkTheme)
                        ArticleCard("Why Fiber Matters for Gut Health", "Dr. Marcus Chen, MD", "Gastroenterology", "5 min read", darkTheme)
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }
        }
        BottomNavigation(profileSelected = false, darkTheme = darkTheme, onHome = {}, onProfile = onProfile, onScanner = onScanner)
    }
}

@Composable
fun SearchPill(value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier, focusRequester: FocusRequester? = null, darkTheme: Boolean = true) {
    Surface(modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(28.dp), color = if (darkTheme) Color(0xFFF2F2F7) else Color.White, border = if (darkTheme) null else androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0))) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 14.dp)) {
            Surface(shape = RoundedCornerShape(50), color = Color.Black, modifier = Modifier.size(30.dp)) {
                androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                    Icon(painterResource(R.drawable.ic_search), contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(Modifier.width(10.dp))
            BasicTextField(value = value, onValueChange = onValueChange, modifier = Modifier.weight(1f).then(if (focusRequester != null) Modifier.focusRequester(focusRequester) else Modifier), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text), textStyle = TextStyle(color = Color(0xFF111827), fontSize = 14.sp), cursorBrush = SolidColor(Color(0xFF111827)), decorationBox = { inner ->
                androidx.compose.foundation.layout.Box { if (value.isEmpty()) Text("Search products or ingredients...", color = Color(0xFF707078), fontSize = 14.sp); inner() }
            })
        }
    }
}

@Composable
private fun SectionTitle(title: String, modifier: Modifier = Modifier, darkTheme: Boolean = true) {
    Text(title, modifier = modifier, color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 22.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.4).sp)
}

@Composable
fun ProductCard(food: ProductCardData, modifier: Modifier = Modifier, darkTheme: Boolean = true, onClick: () -> Unit = {}) {
    Surface(
        onClick = onClick,
        modifier = modifier.width(340.dp).height(220.dp),
        shape = RoundedCornerShape(24.dp), color = if (darkTheme) VitaliaSurface else Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, if (darkTheme) Color.White.copy(alpha = 0.1f) else Color(0xFFE2E8F0))
    ) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Surface(Modifier.width(96.dp).fillMaxSize(), shape = RoundedCornerShape(16.dp), color = if (darkTheme) Color(0xFF1C1C1E) else Color(0xFFF2F2F7)) {
                RemoteImage(food.imageUrl, food.name, Modifier.fillMaxSize().padding(8.dp).clip(RoundedCornerShape(8.dp)))
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.SpaceBetween) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(Modifier.weight(1f)) {
                        Text(food.caption, color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 12.sp)
                        Text(food.name, color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 18.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Text(food.detail, color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 12.sp)
                    }
                    Text("›", color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 23.sp)
                }
                HorizontalDivider(color = if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Health Score", color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 11.sp)
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text("${food.score}", color = scoreColor(food.score, darkTheme), fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp)
                            Text("/100", color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 12.sp)
                        }
                    }
                    Column {
                        Text("Nutri-Score", color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 11.sp)
                        Spacer(Modifier.height(4.dp))
                        NutriScore(food.nutriGrade, darkTheme = darkTheme)
                    }
                }
            }
        }
    }
}

@Composable
fun NutriScore(grade: Char, modifier: Modifier = Modifier, expanded: Boolean = false, darkTheme: Boolean = true) {
    val colors = listOf(0xFF15803D, 0xFF65A30D, 0xFFCA8A04, 0xFFEA580C, 0xFFB91C1C)
    Row(modifier) {
        ('A'..'E').forEachIndexed { index, letter ->
            val selected = letter == grade.uppercaseChar()
            Surface(modifier = if (expanded) Modifier.weight(1f) else Modifier, color = Color(colors[index]), shape = RoundedCornerShape(if (expanded) 50 else 2), border = if (selected) androidx.compose.foundation.BorderStroke(1.dp, if (darkTheme) Color.White else Color(0xFF0F172A)) else null) {
                Text(letter.toString(), modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center, color = Color.White.copy(alpha = if (selected) 1f else .7f), fontSize = 10.sp, fontWeight = FontWeight.Bold, lineHeight = 12.sp)
            }
        }
    }
}

@Composable
private fun RecipeCard(title: String, meta: String, tag: String, imageUrl: String, darkTheme: Boolean) {
    Surface(Modifier.width(280.dp), shape = RoundedCornerShape(24.dp), color = if (darkTheme) VitaliaSurface else Color.White, border = androidx.compose.foundation.BorderStroke(1.dp, if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))) {
        Column(Modifier.padding(16.dp)) {
            Surface(Modifier.fillMaxWidth().height(128.dp), shape = RoundedCornerShape(12.dp), color = if (darkTheme) VitaliaSurfaceElevated else Color(0xFFF8FAFC)) {
                RemoteImage(imageUrl, title, Modifier.fillMaxSize())
            }
            Spacer(Modifier.height(12.dp))
            Text(title, color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(meta, color = if (darkTheme) VitaliaTextMuted else Color(0xFF64748B), fontSize = 12.sp)
            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(tag, modifier = Modifier.background(if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFF1F5F9), RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 2.dp), color = if (darkTheme) Color.White.copy(alpha = .8f) else Color(0xFF334155), fontSize = 11.sp, fontWeight = FontWeight.Medium)
                Text("View Recipe →", color = if (darkTheme) VitaliaTextMuted else Color(0xFF64748B), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun ArticleCard(title: String, author: String, specialty: String, duration: String, darkTheme: Boolean) {
    Surface(Modifier.width(310.dp), shape = RoundedCornerShape(24.dp), color = if (darkTheme) VitaliaSurface else Color.White, border = androidx.compose.foundation.BorderStroke(1.dp, if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(Modifier.size(40.dp), shape = androidx.compose.foundation.shape.CircleShape, color = if (darkTheme) VitaliaSurfaceElevated else Color(0xFFF8FAFC)) { androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) { Text("●", color = if (darkTheme) VitaliaTextMuted else Color(0xFF64748B)) } }
                Spacer(Modifier.width(12.dp))
                Column { Text(author, color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 14.sp, fontWeight = FontWeight.SemiBold); Text(specialty, color = if (darkTheme) VitaliaTextMuted else Color(0xFF64748B), fontSize = 11.sp) }
            }
            Spacer(Modifier.height(12.dp))
            Text(title, color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))
            Spacer(Modifier.height(12.dp))
            Text(duration, color = if (darkTheme) VitaliaTextMuted else Color(0xFF64748B), fontSize = 12.sp)
        }
    }
}

@Composable
fun BottomNavigation(profileSelected: Boolean, darkTheme: Boolean = true, onHome: () -> Unit, onProfile: () -> Unit, onScanner: () -> Unit = {}) {
    androidx.compose.foundation.layout.Box(Modifier.fillMaxWidth().height(86.dp).padding(horizontal = 32.dp, vertical = 8.dp), contentAlignment = Alignment.BottomCenter) {
        Surface(Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(16.dp), color = if (darkTheme) Color(0xD9141416) else Color(0xE6FFFFFF), border = androidx.compose.foundation.BorderStroke(1.dp, if (darkTheme) Color.White.copy(alpha = .1f) else Color.Black.copy(alpha = .1f))) {
            Row(Modifier.fillMaxSize().padding(horizontal = 24.dp), horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.ic_nav_home), contentDescription = if (profileSelected) "Home" else "Home, selected", modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).clickable(onClick = onHome).background(if (profileSelected) Color.Transparent else if (darkTheme) Color(0xFF43324F) else Color(0xFFEDE9FE)).padding(12.dp), tint = if (profileSelected) Color(0xFF9CA3AF) else if (darkTheme) Color.White else Color(0xFF0F172A))
                Spacer(Modifier.width(64.dp))
                Icon(painterResource(R.drawable.ic_nav_profile), contentDescription = if (profileSelected) "Profile, selected" else "Profile", modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).clickable(onClick = onProfile).background(if (profileSelected) { if (darkTheme) Color(0xFF43324F) else Color(0xFFEDE9FE) } else Color.Transparent).padding(12.dp), tint = if (profileSelected) { if (darkTheme) Color.White else Color(0xFF0F172A) } else Color(0xFF9CA3AF))
            }
        }
        Image(painterResource(R.drawable.ic_nav_barcode), contentDescription = "Scan barcode", modifier = Modifier.align(Alignment.TopCenter).size(66.dp).clip(androidx.compose.foundation.shape.CircleShape).clickable(role = androidx.compose.ui.semantics.Role.Button, onClick = onScanner))
    }
}

@Composable
fun RemoteImage(url: String, description: String, modifier: Modifier = Modifier) {
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, key1 = url) {
        value = withContext(Dispatchers.IO) {
            try {
                val connection = URL(url).openConnection() as HttpURLConnection
                try {
                    connection.connectTimeout = 8000
                    connection.readTimeout = 8000
                    connection.inputStream.use { BitmapFactory.decodeStream(it) }
                } finally { connection.disconnect() }
            } catch (_: Exception) { null }
        }
    }
    bitmap?.let { Image(it.asImageBitmap(), contentDescription = description, modifier = modifier, contentScale = ContentScale.Crop) }
}

private fun scoreColor(score: Int, darkTheme: Boolean): Color = when {
    score >= 80 -> if (darkTheme) VitaliaGood else Color(0xFF16A34A)
    score >= 60 -> if (darkTheme) Color(0xFF84CC16) else Color(0xFF65A30D)
    else -> VitaliaPoor
}

private fun scoreDescription(score: Int): String = when {
    score >= 80 -> "Great fit for you"
    score >= 60 -> "Good in moderation"
    else -> "Consider an alternative"
}
