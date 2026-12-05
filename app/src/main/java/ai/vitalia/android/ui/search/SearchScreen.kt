package ai.vitalia.android.ui.search

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.ui.home.NutriScore
import ai.vitalia.android.ui.home.RemoteImage
import ai.vitalia.android.ui.home.SearchPill

data class SearchProduct(val name: String, val description: String, val category: String, val nutriGrade: Char, val imageUrl: String)

private val sampleProducts = listOf(
    SearchProduct("Lay's Classic", "Potato Chips", "Snacks", 'D', "https://lh3.googleusercontent.com/aida-public/AB6AXuAR9sAB-Nu3Tk8r3uyMaBD_Ht60MLzR5TZyAcl8o2OYiIUe1RqgqEzZSwyp_YOe_dt1pT2YmhLBueB4SvyjsOPOUocthe33CmOwUPm1WRW3I-YoeNozHEjbkMePZfr1t7qVEd5AHCM9SYpqbTiTfAjGLNbyabuePXMQgrMnJMRKUYRUAMLUePUFXiDjE2x_Uk_1UJbKzbz4GWneWhuGhzhgtjOMWiGyOx1HsgIW9MEM"),
    SearchProduct("Baked Veggie Chips", "Root Vegetables", "Snacks", 'B', "https://lh3.googleusercontent.com/aida-public/AB6AXuDPrwesvIqB5PuZqO2CGpKXZTiStllJwS_YxTyK7Grvj5ZFeFCNmLVOert1CJY4UpjaO0fHKNF9L-7Pm84FCBbDU0u6Wzm-u4UDysDOLy5Cr8bmQbJxjZQrS8SLWDgdAutPrfelwDQNXfKwrwYRybflaVtGT00VD-mql0NvS2wnJXh87NBci6KM8OlHMB15iiY_KFnsK7JsLHlKlTVjjvG7HZEIN_ULlt6MZ0SEm8eC"),
    SearchProduct("Oat Milk", "Plant-Based Dairy", "Beverages", 'A', "https://lh3.googleusercontent.com/aida-public/AB6AXuCB2v6H7eiZYwt-XtgSQjbIioEy4IrUC9QWl5tcoDccleJbNTkwiF4X8rAqn8uv3-sDqn6vQJA6uf0Hmt3kricPahonbUJy_1UKXXKBqhRY1p4_1qOY0Q_w_1i5eoG06S5iXUn4J2G6gSi9nSg7TD6utWidTjGlJG5wZGviNVJsSM6e8v-r0wpVMbqJvtUMHKDLI4IDgteAnJwEgxl_i1wGANj8iEIueoEPVcrDNiI3"),
    SearchProduct("Dark Chocolate", "Sweets", "Sweets", 'B', "https://lh3.googleusercontent.com/aida-public/AB6AXuB7Au54EPtiIa9f03LNViwTgA9pXZVQZEiFV3udJ8J_n_H6hBQwBBAFGKxbjyJ1IrEQhbBKz2mgyrsFgExlmqmlKR63D8apb36ZNl_AVgSpDME4tt23E5ydloqhTqj5PZ1MdYifLRVXYswHkKyt9uuv39z6asq1rdPCpDfojb1vl0bGILXvPQBGPt3yRWJ_0wEs-pAbEvpWTcrujuhbD7h9PBjOJfDicokTIuAFIkyc"),
    SearchProduct("Sparkling Berry Water", "Beverages", "Beverages", 'A', "https://images.unsplash.com/photo-1556881286-fc6915169721?auto=format&fit=crop&w=400&q=80")
)

@Composable
fun SearchScreen(query: String, onQueryChange: (String) -> Unit, darkTheme: Boolean = true, onProduct: (SearchProduct) -> Unit = {}) {
    var selectedCategory by rememberSaveable { mutableStateOf("All") }
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { focusRequester.requestFocus() }
    val matches = sampleProducts.filter { product ->
        (selectedCategory == "All" || product.category == selectedCategory) &&
            (query.isBlank() || product.name.contains(query.trim(), ignoreCase = true) ||
                product.description.contains(query.trim(), ignoreCase = true) ||
                product.category.contains(query.trim(), ignoreCase = true))
    }
    Column(Modifier.fillMaxSize().background(if (darkTheme) Color.Black else Color(0xFFF2F2F7)).statusBarsPadding().navigationBarsPadding()) {
        SearchPill(value = query, onValueChange = onQueryChange, modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp), focusRequester = focusRequester, darkTheme = darkTheme)
        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Search Results", color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 24.sp, fontWeight = if (darkTheme) FontWeight.SemiBold else FontWeight.Bold)
            Surface(shape = RoundedCornerShape(50), color = if (darkTheme) Color(0xFF231E27) else Color.White, border = if (darkTheme) null else BorderStroke(1.dp, Color(0xFFE2E8F0))) {
                Text("${matches.size} found", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), color = if (darkTheme) Color(0xFFCEC3D5) else Color(0xFF475569), fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("All", "Snacks", "Beverages", "Sweets").forEach { category ->
                FilterChip(category, category == selectedCategory, darkTheme) { selectedCategory = category }
            }
        }
        Spacer(Modifier.height(12.dp))
        if (matches.isEmpty()) {
            Text("No products found", modifier = Modifier.padding(20.dp), color = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B), fontSize = 14.sp)
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(matches, key = { it.name }) { product -> SearchResultCard(product, darkTheme = darkTheme, onClick = { onProduct(product) }) }
            }
        }
    }
}

@Composable
private fun FilterChip(label: String, selected: Boolean, darkTheme: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(50)
    Surface(
        onClick = onClick,
        shape = shape,
        color = if (selected) Color.Transparent else if (darkTheme) Color(0xFF141416) else Color.White,
        border = if (selected) null else BorderStroke(1.dp, if (darkTheme) Color(0x4DB76DFF) else Color(0x59A855F7))
    ) {
        Box(Modifier.then(if (selected) Modifier.background(Brush.horizontalGradient(listOf(Color(0xFFB76DFF), Color(0xFFAA0266)))) else Modifier).padding(horizontal = 14.dp, vertical = 6.dp)) {
            Text(label, color = if (selected || darkTheme) Color.White else Color(0xFF1E293B), fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun SearchResultCard(product: SearchProduct, modifier: Modifier = Modifier, darkTheme: Boolean = true, onClick: () -> Unit = {}) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (darkTheme) Color(0xFF141416) else Color.White,
        border = BorderStroke(1.dp, if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0))
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(Modifier.fillMaxWidth().height(112.dp).clip(RoundedCornerShape(12.dp)).background(if (darkTheme) Color(0xFF231E27) else Color(0xFFF2F2F7))) {
                RemoteImage(product.imageUrl, product.name, Modifier.fillMaxSize())
            }
            Column {
                Text(product.name, color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 14.sp, fontWeight = if (darkTheme) FontWeight.Medium else FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(product.description, color = if (darkTheme) Color(0xFFA3A3A3) else Color(0xFF64748B), fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            NutriScore(product.nutriGrade, darkTheme = darkTheme)
        }
    }
}

