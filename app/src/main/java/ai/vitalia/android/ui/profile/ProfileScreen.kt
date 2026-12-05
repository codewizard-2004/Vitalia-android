package ai.vitalia.android.ui.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.R
import ai.vitalia.android.ui.home.BottomNavigation
import ai.vitalia.android.ui.components.VitaliaDialog
import ai.vitalia.android.ui.components.VitaliaDialogType

private val card = Color(0xFF141416)
private val muted = Color(0xFF9CA3AF)
private val border = Color.White.copy(alpha = .1f)

@Composable
fun ProfileScreen(darkMode: Boolean, onDarkModeChange: (Boolean) -> Unit, onHome: () -> Unit, onLogOut: () -> Unit, onScanner: () -> Unit = {}) {
    var showLogOutConfirmation by rememberSaveable { mutableStateOf(false) }
    if (showLogOutConfirmation) {
        VitaliaDialog(type = VitaliaDialogType.Confirmation, title = "Log out?", message = "Are you sure you want to log out?", darkTheme = darkMode, onDismiss = { showLogOutConfirmation = false }, primaryLabel = "Log Out", onPrimary = { showLogOutConfirmation = false; onLogOut() }, secondaryLabel = "Cancel")
    }
    val background = if (darkMode) Color.Black else Color(0xFFF2F2F7)
    val surface = if (darkMode) card else Color.White
    val foreground = if (darkMode) Color.White else Color(0xFF111827)
    val outline = if (darkMode) border else Color.Black.copy(alpha = .05f)
    Column(Modifier.fillMaxSize().background(background).statusBarsPadding().navigationBarsPadding()) {
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 24.dp)) {
            Text("Profile", color = foreground, fontSize = 36.sp, lineHeight = 40.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.9).sp)
            Spacer(Modifier.height(24.dp))
            Surface(shape = RoundedCornerShape(24.dp), color = surface, border = BorderStroke(1.dp, outline)) {
                Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(R.drawable.profile_avatar), contentDescription = "Alex Rivera", contentScale = ContentScale.Crop, modifier = Modifier.size(80.dp).clip(CircleShape))
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Alex Rivera", color = foreground, fontSize = 20.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text("alex.rivera@vitalia.ai", color = muted, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(painterResource(R.drawable.ic_profile_shield), contentDescription = null, tint = Color(0xFFF5B82E), modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Prime member", color = if (darkMode) Color(0xFFE5E7EB) else Color(0xFF374151), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
            SectionLabel("PREFERENCES")
            Spacer(Modifier.height(10.dp))
            Surface(shape = RoundedCornerShape(24.dp), color = surface, border = BorderStroke(1.dp, outline)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    ProfileIcon(R.drawable.ic_profile_moon, Color(0xFFF5B82E), darkMode)
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Change Theme", color = foreground, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text(if (darkMode) "Dark Mode" else "Light Mode", color = muted, fontSize = 12.sp)
                    }
                    Switch(checked = darkMode, onCheckedChange = onDarkModeChange, colors = SwitchDefaults.colors(checkedTrackColor = Color(0xFFA855F7), checkedThumbColor = Color.White, checkedBorderColor = Color.Transparent))
                }
            }
            Spacer(Modifier.height(24.dp))
            SectionLabel("LEGAL")
            Spacer(Modifier.height(10.dp))
            Surface(shape = RoundedCornerShape(24.dp), color = surface, border = BorderStroke(1.dp, outline)) {
                Column {
                    LegalRow("Terms and Conditions", R.drawable.ic_profile_document, foreground, darkMode)
                    HorizontalDivider(color = outline)
                    LegalRow("Privacy Policy", R.drawable.ic_profile_lock, foreground, darkMode)
                }
            }
            Spacer(Modifier.height(32.dp))
            ActionRow("Log Out", R.drawable.ic_profile_logout, surface, foreground, outline) { showLogOutConfirmation = true }
            Spacer(Modifier.height(12.dp))
            ActionRow("Delete Account", R.drawable.ic_profile_delete, Color(0x1AF44343), Color(0xFFF87171), Color(0x40EF4444), null)
        }
        BottomNavigation(profileSelected = true, darkTheme = darkMode, onHome = onHome, onProfile = {}, onScanner = onScanner)
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(text, modifier = Modifier.padding(horizontal = 4.dp), color = muted, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.2.sp)
}

@Composable
private fun ProfileIcon(icon: Int, tint: Color, darkMode: Boolean) {
    Box(Modifier.size(40.dp).background(if (darkMode) Color(0xFF1C1C1E) else Color(0xFFF2F2F7), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
        Icon(painterResource(icon), contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
    }
}

@Composable
private fun LegalRow(label: String, icon: Int, foreground: Color, darkMode: Boolean) {
    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        ProfileIcon(icon, if (darkMode) Color(0xFFD1D5DB) else Color(0xFF374151), darkMode)
        Spacer(Modifier.width(14.dp))
        Text(label, modifier = Modifier.weight(1f), color = foreground, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        Text("›", color = muted, fontSize = 24.sp)
    }
}

@Composable
private fun ActionRow(label: String, icon: Int, background: Color, foreground: Color, outline: Color, onClick: (() -> Unit)?) {
    Surface(modifier = Modifier.fillMaxWidth().then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier), shape = RoundedCornerShape(24.dp), color = background, border = BorderStroke(1.dp, outline)) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(icon), contentDescription = null, tint = foreground, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Text(label, color = foreground, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}
