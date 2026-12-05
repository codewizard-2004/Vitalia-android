package ai.vitalia.android.ui.scanner

import android.graphics.BitmapFactory
import android.net.Uri
import android.Manifest
import android.content.pm.PackageManager
import android.content.Intent
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ai.vitalia.android.R
import ai.vitalia.android.ui.components.VitaliaDialog
import ai.vitalia.android.ui.components.VitaliaDialogType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun ScannerScreen(darkTheme: Boolean, onClose: () -> Unit) {
    var selectedImage by rememberSaveable { mutableStateOf<String?>(null) }
    var cameraError by remember { mutableStateOf<String?>(null) }
    var showCameraError by remember { mutableStateOf(false) }
    var cameraAttempt by remember { mutableIntStateOf(0) }
    if (showCameraError) {
        VitaliaDialog(
            type = VitaliaDialogType.Error,
            title = "Camera unavailable",
            message = "We couldn't open the camera. Please try again.",
            darkTheme = darkTheme,
            onDismiss = { showCameraError = false },
            primaryLabel = "Try Again",
            onPrimary = { showCameraError = false; cameraError = null; cameraAttempt++ },
            secondaryLabel = "Dismiss",
            onSecondary = { showCameraError = false }
        )
    }
    val gallery = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri -> selectedImage = uri?.toString() ?: selectedImage }
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var cameraGranted by remember { mutableStateOf(ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) }
    var permissionRequested by rememberSaveable { mutableStateOf(false) }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted -> cameraGranted = granted }
    LaunchedEffect(Unit) {
        if (!cameraGranted && !permissionRequested) {
            permissionRequested = true
            permission.launch(Manifest.permission.CAMERA)
        }
    }
    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                cameraGranted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val bitmap by produceState<android.graphics.Bitmap?>(null, selectedImage) {
        val image = selectedImage
        value = if (image == null) null else withContext(Dispatchers.IO) {
            try { context.contentResolver.openInputStream(Uri.parse(image))?.use { BitmapFactory.decodeStream(it) } } catch (_: Exception) { null }
        }
    }
    val overlay = if (darkTheme) Color.Black else Color(0xFFF2F2F7)
    val foreground = if (darkTheme) Color.White else Color(0xFF0F172A)
    val pill = if (darkTheme) Color(0xDB141416) else Color(0xEDFFFFFF)
    val outline = if (darkTheme) Color.White.copy(alpha = .15f) else Color(0xFFE2E8F0)
    var rootPosition by remember { mutableStateOf(Offset.Zero) }
    var frameBounds by remember { mutableStateOf<Rect?>(null) }
    Box(Modifier.fillMaxSize().background(overlay).onGloballyPositioned { rootPosition = it.positionInRoot() }) {
        if (bitmap != null) {
            Image(bitmap!!.asImageBitmap(), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        } else if (cameraGranted) {
            key(cameraAttempt) {
                CameraPreview(onError = { cameraError = it; showCameraError = true }, modifier = Modifier.fillMaxSize())
            }
        }
        Canvas(Modifier.fillMaxSize()) {
            val cutout = frameBounds
            val shade = if (darkTheme) Color.Black.copy(alpha = .58f) else Color(0xFFF2F2F7).copy(alpha = .55f)
            if (cutout == null) {
                drawRect(shade)
            } else {
                val path = Path().apply {
                    addRoundRect(RoundRect(cutout, CornerRadius(14.dp.toPx())))
                }
                clipPath(path, clipOp = ClipOp.Difference) { drawRect(shade) }
            }
        }
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
            Box(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 16.dp)) {
                Surface(onClick = onClose, modifier = Modifier.align(Alignment.CenterStart).size(48.dp), shape = CircleShape, color = pill, border = androidx.compose.foundation.BorderStroke(1.dp, outline)) {
                    Box(contentAlignment = Alignment.Center) { Icon(painterResource(R.drawable.ic_close), contentDescription = "Close scanner", tint = foreground, modifier = Modifier.size(20.dp)) }
                }
                Surface(modifier = Modifier.align(Alignment.Center), shape = CircleShape, color = pill, border = androidx.compose.foundation.BorderStroke(1.dp, outline)) {
                    Text("Scan Product", modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp), color = foreground, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box(Modifier.align(Alignment.Center).offset(y = (-28).dp).padding(horizontal = 24.dp)) {
                    ScannerFrame(Modifier.onGloballyPositioned { coordinates ->
                        val position = coordinates.positionInRoot() - rootPosition
                        frameBounds = Rect(position.x, position.y, position.x + coordinates.size.width, position.y + coordinates.size.height)
                    })
                }
                Column(Modifier.align(Alignment.Center).offset(y = 112.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(shape = CircleShape, color = pill, border = androidx.compose.foundation.BorderStroke(1.dp, outline)) {
                        Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(8.dp).background(Color(0xFFA855F7), CircleShape))
                            Spacer(Modifier.width(8.dp))
                            Text(when { bitmap != null -> "Selected image preview"; !cameraGranted -> "Camera permission required"; cameraError != null -> "Camera unavailable"; else -> "Align barcode within the frame" }, color = if (darkTheme) Color(0xFFE5E7EB) else Color(0xFF1E293B), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    if (bitmap != null) {
                        Text("Return to camera", color = foreground, fontSize = 12.sp, modifier = Modifier.background(pill, CircleShape).clickable { selectedImage = null }.padding(horizontal = 12.dp, vertical = 8.dp))
                    } else if (!cameraGranted) {
                        Text("Open camera settings", color = foreground, fontSize = 12.sp, modifier = Modifier.background(pill, CircleShape).clickable {
                            context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${context.packageName}")))
                        }.padding(horizontal = 12.dp, vertical = 8.dp))
                    } else if (cameraError != null) {
                        Text("Close and reopen the scanner to try again", color = foreground, fontSize = 11.sp, modifier = Modifier.background(pill, CircleShape).padding(horizontal = 10.dp, vertical = 4.dp))
                    }
                }
            }
            Row(Modifier.fillMaxWidth().padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 32.dp), horizontalArrangement = Arrangement.Center) {
                Surface(onClick = { gallery.launch("image/*") }, shape = CircleShape, color = pill, border = androidx.compose.foundation.BorderStroke(1.dp, outline)) {
                    Row(Modifier.padding(horizontal = 24.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(painterResource(R.drawable.ic_gallery), contentDescription = null, tint = Color(0xFFA855F7), modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(12.dp))
                        Text("Open Gallery", color = foreground, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ScannerFrame(modifier: Modifier = Modifier) {
    Canvas(modifier.widthIn(max = 280.dp).fillMaxWidth().height(184.dp)) {
        val stroke = 4.dp.toPx()
        val length = 30.dp.toPx()
        val inset = stroke / 2
        val corners = listOf(
            listOf(Offset(inset, length), Offset(inset, inset), Offset(length, inset)),
            listOf(Offset(size.width - length, inset), Offset(size.width - inset, inset), Offset(size.width - inset, length)),
            listOf(Offset(inset, size.height - length), Offset(inset, size.height - inset), Offset(length, size.height - inset)),
            listOf(Offset(size.width - length, size.height - inset), Offset(size.width - inset, size.height - inset), Offset(size.width - inset, size.height - length))
        )
        corners.forEach { points ->
            val cornerRadius = 14.dp.toPx()
            val first = points[0]
            val corner = points[1]
            val last = points[2]
            val before = Offset(corner.x + (first.x - corner.x) * cornerRadius / (length - inset), corner.y + (first.y - corner.y) * cornerRadius / (length - inset))
            val after = Offset(corner.x + (last.x - corner.x) * cornerRadius / (length - inset), corner.y + (last.y - corner.y) * cornerRadius / (length - inset))
            val path = Path().apply { moveTo(first.x, first.y); lineTo(before.x, before.y); quadraticTo(corner.x, corner.y, after.x, after.y); lineTo(last.x, last.y) }
            drawPath(path, Color(0xFFA855F7), style = Stroke(width = stroke, cap = StrokeCap.Round))
        }
    }
}

@Composable
private fun CameraPreview(onError: (String) -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val previewView = remember(context) { PreviewView(context).apply { implementationMode = PreviewView.ImplementationMode.COMPATIBLE; scaleType = PreviewView.ScaleType.FILL_CENTER } }
    val currentErrorHandler by rememberUpdatedState(onError)
    DisposableEffect(context, lifecycleOwner, previewView) {
        var disposed = false
        var provider: ProcessCameraProvider? = null
        var preview: Preview? = null
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            if (!disposed) {
                try {
                    val cameraProvider = future.get()
                    val cameraPreview = Preview.Builder().build().also { it.setSurfaceProvider(previewView.surfaceProvider) }
                    cameraProvider.bindToLifecycle(lifecycleOwner, CameraSelector.DEFAULT_BACK_CAMERA, cameraPreview)
                    provider = cameraProvider
                    preview = cameraPreview
                } catch (_: Exception) {
                    currentErrorHandler("Camera unavailable")
                }
            }
        }, ContextCompat.getMainExecutor(context))
        onDispose {
            disposed = true
            preview?.let { provider?.unbind(it) }
        }
    }
    AndroidView(factory = { previewView }, modifier = modifier)
}
