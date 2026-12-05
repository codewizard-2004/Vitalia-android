package ai.vitalia.android.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import ai.vitalia.android.R

enum class VitaliaDialogType { Error, Warning, Confirmation }

/** Reusable modal. The caller owns visibility and decides what each action does. */
@Composable
fun VitaliaDialog(
    type: VitaliaDialogType,
    title: String,
    message: String,
    darkTheme: Boolean,
    onDismiss: () -> Unit,
    primaryLabel: String,
    onPrimary: () -> Unit,
    secondaryLabel: String? = null,
    onSecondary: (() -> Unit)? = null
) {
    val background = if (darkTheme) Color(0xFF141416) else Color.White
    val border = if (darkTheme) Color.White.copy(alpha = .1f) else Color(0xFFE2E8F0)
    val foreground = if (darkTheme) Color.White else Color(0xFF0F172A)
    val secondary = if (darkTheme) Color(0xFF9CA3AF) else Color(0xFF64748B)
    val control = if (darkTheme) Color(0xFF1C1C1E) else Color(0xFFF2F2F7)
    val iconColor = when (type) {
        VitaliaDialogType.Error -> if (darkTheme) Color(0xFFF87171) else Color(0xFFDC2626)
        VitaliaDialogType.Warning -> if (darkTheme) Color(0xFFF5B82E) else Color(0xFFD97706)
        VitaliaDialogType.Confirmation -> if (darkTheme) Color(0xFFA855F7) else Color(0xFF9333EA)
    }
    val iconResource = when (type) {
        VitaliaDialogType.Error -> R.drawable.ic_dialog_error
        VitaliaDialogType.Warning -> R.drawable.ic_dialog_warning
        VitaliaDialogType.Confirmation -> R.drawable.ic_dialog_confirmation
    }
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).widthIn(max = 360.dp), shape = RoundedCornerShape(24.dp), color = background, border = BorderStroke(1.dp, border), shadowElevation = 16.dp) {
            Box {
                Column(modifier = Modifier.fillMaxWidth().heightIn(max = 600.dp).verticalScroll(rememberScrollState()).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(modifier = Modifier.size(56.dp), shape = RoundedCornerShape(16.dp), color = iconColor.copy(alpha = if (darkTheme) .15f else .08f), border = BorderStroke(1.dp, iconColor.copy(alpha = .3f))) {
                        Box(contentAlignment = Alignment.Center) { Icon(painterResource(iconResource), contentDescription = null, modifier = Modifier.size(28.dp), tint = iconColor) }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(title, color = foreground, fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(8.dp))
                    Text(message, color = secondary, fontSize = 14.sp, lineHeight = 21.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(24.dp))
                    if (type == VitaliaDialogType.Confirmation) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            DialogButton(secondaryLabel ?: "Cancel", Modifier.weight(1f), control, border, foreground, onSecondary ?: onDismiss)
                            DialogButton(primaryLabel, Modifier.weight(1f), if (darkTheme) Color(0x26EF4444) else Color(0xFFFEF2F2), if (darkTheme) Color(0x4DEF4444) else Color(0xFFFECACA), if (darkTheme) Color(0xFFF87171) else Color(0xFFDC2626), onPrimary)
                        }
                    } else {
                        Box(Modifier.fillMaxWidth().height(48.dp).clip(CircleShape).background(Brush.linearGradient(listOf(Color(0xFF8B5CF6), Color(0xFFC061CB), Color(0xFFEC4899)))).clickable(role = Role.Button, onClick = onPrimary), contentAlignment = Alignment.Center) {
                            Text(primaryLabel, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        }
                        if (secondaryLabel != null && onSecondary != null) {
                            Spacer(Modifier.height(10.dp))
                            if (type == VitaliaDialogType.Error) {
                                DialogButton(secondaryLabel, Modifier.fillMaxWidth(), control, border, if (darkTheme) Color(0xFFD1D5DB) else Color(0xFF334155), onSecondary)
                            } else {
                                Box(Modifier.fillMaxWidth().heightIn(min = 48.dp).clickable(role = Role.Button, onClick = onSecondary), contentAlignment = Alignment.Center) { Text(secondaryLabel, color = if (darkTheme) Color(0xFFA855F7) else Color(0xFF9333EA), fontSize = 14.sp, fontWeight = FontWeight.Medium) }
                            }
                        }
                    }
                }
                Box(Modifier.align(Alignment.TopEnd).padding(8.dp).size(48.dp).clip(CircleShape).clickable(role = Role.Button, onClickLabel = "Close", onClick = onDismiss), contentAlignment = Alignment.Center) {
                    Surface(modifier = Modifier.size(32.dp), shape = CircleShape, color = control, border = BorderStroke(1.dp, border)) {
                        Box(contentAlignment = Alignment.Center) { Icon(painterResource(R.drawable.ic_close), contentDescription = "Close", tint = secondary, modifier = Modifier.size(16.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogButton(label: String, modifier: Modifier, color: Color, border: Color, text: Color, onClick: () -> Unit) {
    Surface(onClick = onClick, modifier = modifier.height(48.dp), shape = CircleShape, color = color, border = BorderStroke(1.dp, border)) {
        Box(contentAlignment = Alignment.Center) { Text(label, modifier = Modifier.padding(horizontal = 6.dp), color = text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center) }
    }
}
