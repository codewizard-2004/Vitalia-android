package ai.vitalia.android.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.selection.toggleable
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.ui.theme.VitaliaAccent
import ai.vitalia.android.ui.theme.VitaliaTextMuted
import ai.vitalia.android.ui.components.VitaliaDialog
import ai.vitalia.android.ui.components.VitaliaDialogType
import ai.vitalia.android.ui.validation.InputValidation

private val ScreenBackground = Color(0xFF000000)
private val FieldBackground = Color(0xFF22252A)
private val AccentGradient = Brush.linearGradient(
    listOf(Color(0xFF8B3DFF), Color(0xFFD946EF), Color(0xFFE879A9))
)

@Composable
fun WelcomeScreen(darkTheme: Boolean, onGetStarted: () -> Unit) {
    val headingColor = if (darkTheme) Color.White else Color(0xFF0F172A)
    Box(Modifier.fillMaxSize().background(if (darkTheme) ScreenBackground else Color(0xFFF8FAFC))) {
        WelcomeRings(darkTheme, Modifier.align(Alignment.TopEnd))
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(start = 24.dp, end = 24.dp, top = 48.dp, bottom = 40.dp)
        ) {
            Text(
                text = "Vitalia.ai",
                color = headingColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = (-0.4).sp
            )
            Spacer(Modifier.weight(1f))
            Column(Modifier.fillMaxWidth().padding(top = 80.dp, bottom = 32.dp)) {
                Text(
                    text = "UNLOCK\nTHE TRUTH\nBEHIND EVERY\nBITE",
                    color = headingColor,
                    fontSize = 40.sp,
                    lineHeight = 43.2.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-1).sp
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    text = "Discover what's really inside your food. Our app scans barcodes, deciphers ingredients, and alerts you to potential health risks. Stay informed, make smarter choices, and take control of your well-being — one scan at a time.",
                    color = if (darkTheme) Color(0xE6D4D4D8) else Color(0xFF475569),
                    fontSize = 15.sp,
                    lineHeight = 24.4.sp
                )
            }
            Spacer(Modifier.weight(1f))
            Row(Modifier.fillMaxWidth().padding(top = 16.dp), horizontalArrangement = Arrangement.End) {
                WelcomeCta(onClick = onGetStarted)
            }
        }
    }
}

@Composable
private fun WelcomeRings(darkTheme: Boolean, modifier: Modifier = Modifier) {
    androidx.compose.foundation.Canvas(modifier.fillMaxSize()) {
        val center = Offset(size.width - 74.dp.toPx(), 74.dp.toPx())
        listOf(170.dp, 245.dp, 325.dp).forEachIndexed { index, radius ->
            drawCircle(
                color = if (darkTheme) Color.White.copy(alpha = 0.24f) else Color(0xFF581C87).copy(alpha = listOf(.38f, .32f, .24f)[index]),
                radius = radius.toPx(),
                center = center,
                style = Stroke(width = (if (darkTheme) 1.dp else 2.dp).toPx())
            )
        }
    }
}

@Composable
private fun WelcomeCta(onClick: () -> Unit) {
    Row(
        modifier = Modifier.height(52.dp).shadow(
            elevation = 18.dp,
            shape = CircleShape,
            ambientColor = Color(0x59A855F7),
            spotColor = Color(0x59A855F7)
        ).clip(CircleShape).background(
            Brush.horizontalGradient(listOf(Color(0xFF8B5CF6), Color(0xFFC061CB), Color(0xFFE879A9)))
        ).clickable(onClick = onClick).padding(horizontal = 28.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Get Started", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.4.sp)
        androidx.compose.foundation.Canvas(Modifier.size(20.dp)) {
            val stroke = 2.2.dp.toPx()
            val start = Offset(3.dp.toPx(), size.height / 2f)
            val tip = Offset(size.width - 2.dp.toPx(), size.height / 2f)
            drawLine(Color.White, start, tip, strokeWidth = stroke, cap = StrokeCap.Round)
            val arrow = Path().apply {
                moveTo(size.width - 8.dp.toPx(), 6.dp.toPx())
                lineTo(tip.x, tip.y)
                lineTo(size.width - 8.dp.toPx(), size.height - 6.dp.toPx())
            }
            drawPath(arrow, Color.White, style = Stroke(width = stroke, cap = StrokeCap.Round))
        }
    }
}

@Composable
fun AuthScreen(isSignUp: Boolean, darkTheme: Boolean, onBack: () -> Unit, onSwitchMode: () -> Unit, onSubmit: () -> Unit) {
    if (isSignUp) {
        SignUpScreen(darkTheme = darkTheme, onCancel = onSwitchMode, onLogin = onSwitchMode, onSubmit = onSubmit)
    } else {
        LoginScreen(darkTheme = darkTheme, onSignUp = onSwitchMode, onSubmit = onSubmit)
    }
}

@Composable
private fun SignUpScreen(darkTheme: Boolean, onCancel: () -> Unit, onLogin: () -> Unit, onSubmit: () -> Unit) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var validationMessage by remember { mutableStateOf<String?>(null) }
    validationMessage?.let { message ->
        VitaliaDialog(type = VitaliaDialogType.Warning, title = "Check your information", message = message, darkTheme = darkTheme, onDismiss = { validationMessage = null }, primaryLabel = "Try Again", onPrimary = { validationMessage = null })
    }
    val muted = if (darkTheme) Color(0xFF71717A) else Color(0xFF64748B)
    Column(
        modifier = Modifier.fillMaxSize().background(if (darkTheme) Color.Black else Color(0xFFF8FAFC))
            .navigationBarsPadding().padding(start = 24.dp, end = 24.dp, top = 64.dp, bottom = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Create your ", color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 26.sp, fontWeight = FontWeight.Normal, letterSpacing = (-0.65).sp)
            Text("Account", color = Color(0xFFA855F7), fontSize = 26.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.65).sp)
        }
        Spacer(Modifier.height(40.dp))
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center
        ) {
            SignUpField(firstName, { firstName = it }, "First Name", darkTheme = darkTheme)
            Spacer(Modifier.height(16.dp))
            SignUpField(lastName, { lastName = it }, "Last Name", darkTheme = darkTheme)
            Spacer(Modifier.height(32.dp))
            SignUpField(email, { email = it }, "Email", darkTheme = darkTheme, keyboardType = KeyboardType.Email)
            Spacer(Modifier.height(16.dp))
            SignUpField(password, { password = it }, "Password", darkTheme = darkTheme, isPassword = true)
            Spacer(Modifier.height(8.dp))
            Text("At least 6 characters, including an uppercase letter, a number, and a special character.", color = muted, fontSize = 12.sp, lineHeight = 18.sp)
            Spacer(Modifier.height(32.dp))
            Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("cancel", modifier = Modifier.clickable(onClick = onCancel).padding(horizontal = 12.dp, vertical = 8.dp), color = muted, fontSize = 16.sp)
                Box(
                    Modifier.height(52.dp).clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(Color(0xFFA855F7), Color(0xFFC04EE6), Color(0xFFE052B8))))
                        .clickable {
                            val error = InputValidation.signUp(firstName, lastName, email, password)
                            if (error == null) onSubmit() else validationMessage = error
                        }.padding(horizontal = 28.dp),
                    contentAlignment = Alignment.Center
                ) { Text("Create Account", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
            }
            Spacer(Modifier.height(20.dp))
            GoogleSignInButton(darkTheme = darkTheme)
        }
        Row(Modifier.padding(top = 40.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Already have an account ? ", color = muted, fontSize = 14.sp)
            Text("Log in", modifier = Modifier.clickable(onClick = onLogin), color = if (darkTheme) Color(0xFFA855F7) else Color(0xFF9333EA), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun SignUpField(value: String, onValueChange: (String) -> Unit, placeholder: String, darkTheme: Boolean, keyboardType: KeyboardType = KeyboardType.Text, isPassword: Boolean = false) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth().height(64.dp).background(if (darkTheme) Color(0xFF1C1C22) else Color.White, RoundedCornerShape(22.dp)).then(if (!darkTheme) Modifier.border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(22.dp)) else Modifier).padding(horizontal = 24.dp),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = if (isPassword) KeyboardType.Password else keyboardType),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = if (darkTheme) Color.White else Color(0xFF0F172A), fontSize = 16.sp),
        cursorBrush = SolidColor(if (darkTheme) Color.White else Color(0xFFA855F7)),
        decorationBox = { inner ->
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) Text(placeholder, color = if (darkTheme) Color(0xFF71717A) else Color(0xFF94A3B8), fontSize = 16.sp)
                inner()
            }
        }
    )
}

@Composable
private fun LoginScreen(darkTheme: Boolean, onSignUp: () -> Unit, onSubmit: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var staySignedIn by remember { mutableStateOf(false) }
    var validationMessage by remember { mutableStateOf<String?>(null) }
    validationMessage?.let { message ->
        VitaliaDialog(type = VitaliaDialogType.Warning, title = "Check your information", message = message, darkTheme = darkTheme, onDismiss = { validationMessage = null }, primaryLabel = "Try Again", onPrimary = { validationMessage = null })
    }
    val muted = if (darkTheme) Color(0xFFA3A3A3) else Color(0xFF475569)
    val secondary = if (darkTheme) Color(0xFF737373) else Color(0xFF64748B)
    val foreground = if (darkTheme) Color.White else Color(0xFF0F172A)
    Column(
        modifier = Modifier.fillMaxSize().background(if (darkTheme) Color.Black else Color(0xFFF8FAFC))
            .navigationBarsPadding().padding(horizontal = 24.dp, vertical = 40.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome Back!", color = foreground, fontSize = 30.sp, lineHeight = 36.sp, fontWeight = FontWeight.Medium, letterSpacing = (-0.75).sp)
            Spacer(Modifier.height(8.dp))
            Text("Please sign in to your account", color = secondary, fontSize = 14.sp, lineHeight = 20.sp)
            Spacer(Modifier.height(48.dp))
            AuthField(email, { email = it }, "Email", darkTheme = darkTheme, keyboardType = KeyboardType.Email)
            Spacer(Modifier.height(16.dp))
            AuthField(password, { password = it }, "Password", darkTheme = darkTheme, isPassword = true)
            Spacer(Modifier.height(16.dp))
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 8.dp).height(48.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    Modifier.toggleable(value = staySignedIn, role = Role.Checkbox, onValueChange = { staySignedIn = it }),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(24.dp).background(if (staySignedIn) Color(0xFF8B3DFF) else Color.White, RoundedCornerShape(6.dp)).then(if (!darkTheme && !staySignedIn) Modifier.border(1.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(6.dp)) else Modifier), contentAlignment = Alignment.Center) {
                        if (staySignedIn) Text("✓", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.size(12.dp))
                    Text("Stay Signed in?", color = muted, fontSize = 14.sp)
                }
                Text("Forgot Password?", color = muted, fontSize = 14.sp)
            }
            Spacer(Modifier.height(24.dp))
            Box(
                Modifier.fillMaxWidth().height(64.dp).clip(RoundedCornerShape(24.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFF8B3DFF), Color(0xFFD946EF))))
                    .clickable {
                        val error = InputValidation.credentials(email, password)
                        if (error == null) onSubmit() else validationMessage = error
                    },
                contentAlignment = Alignment.Center
            ) { Text("Sign in", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold) }
            Spacer(Modifier.height(20.dp))
            GoogleSignInButton(darkTheme = darkTheme)
            Spacer(Modifier.height(20.dp))
        }
        Row(Modifier.fillMaxWidth().padding(top = 32.dp, bottom = 8.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Text("Don't have an account ? ", color = secondary, fontSize = 16.sp)
            Text("Sign up", modifier = Modifier.clickable(onClick = onSignUp), color = if (darkTheme) Color(0xFFC056E8) else Color(0xFF9333EA), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun GoogleSignInButton(darkTheme: Boolean) {
    Row(
        Modifier.fillMaxWidth().height(64.dp).clip(RoundedCornerShape(24.dp)).background(Color.White).then(if (!darkTheme) Modifier.border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(24.dp)) else Modifier),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(ai.vitalia.android.R.drawable.google_logo),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.size(12.dp))
        Text("Sign in with Google", color = if (darkTheme) Color(0xFF171717) else Color(0xFF0F172A), fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun AuthField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    darkTheme: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth().height(64.dp).background(if (darkTheme) FieldBackground else Color.White, RoundedCornerShape(16.dp)).then(if (!darkTheme) Modifier.border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp)) else Modifier).padding(horizontal = 20.dp),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = if (isPassword) KeyboardType.Password else keyboardType),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = if (darkTheme) Color.White else Color(0xFF0F172A)),
        cursorBrush = SolidColor(if (darkTheme) Color.White else Color(0xFF8B3DFF)),
        decorationBox = { inner ->
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) Text(placeholder, color = if (darkTheme) Color(0xFF737373) else Color(0xFF94A3B8), fontSize = 16.sp)
                inner()
            }
        }
    )
}

@Composable
private fun GradientButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.height(58.dp).background(AccentGradient, RoundedCornerShape(30.dp)),
        shape = RoundedCornerShape(30.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 22.dp, vertical = 12.dp)
    ) {
        Text(label, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun TextAction(label: String, onClick: () -> Unit) {
    androidx.compose.material3.TextButton(onClick = onClick, contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp, vertical = 2.dp)) {
        Text(label, color = VitaliaAccent, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    }
}
