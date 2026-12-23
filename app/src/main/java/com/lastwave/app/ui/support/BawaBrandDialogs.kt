package com.lastwave.app.ui.support

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.net.toUri
import com.lastwave.app.R

private const val YOUTUBE_URL = "https://www.youtube.com/@ranveergamingofficial"
private const val INSTAGRAM_URL = "https://www.instagram.com/ranveerbawa17?cnvx=MXRwdXR5ZTN5MnhzNg=="
private const val DEVELOPER_INSTAGRAM_URL = "https://www.instagram.com/dev.ranveerbawa?bqrl=ZjU3YmU5MmQxdGts"
private const val UPI_ID = "ranveerbawa@fam"

@Composable
fun BawaWelcomeDialog(onDismiss: () -> Unit, onSupport: () -> Unit = {}) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        AnimatedVisibility(visible = true, enter = fadeIn() + scaleIn(initialScale = 0.94f)) {
            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 460.dp).padding(horizontal = 20.dp).heightIn(max = 680.dp),
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Black),
            ) {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()).background(
                        Brush.verticalGradient(listOf(Color(0xFF071A16), Color.Black))
                    ).padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        IconButton(onClick = onDismiss) { Icon(Icons.Rounded.Close, "Close welcome", tint = Color.White) }
                    }
                    Surface(shape = RoundedCornerShape(25.dp), color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp) {
                        androidx.compose.foundation.Image(
                            painter = painterResource(R.drawable.bawa_music_brand),
                            contentDescription = "BAWA MUSIC logo",
                            modifier = Modifier.size(112.dp).clip(RoundedCornerShape(25.dp)),
                        )
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("Welcome to BAWA MUSIC", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.White)
                    Spacer(Modifier.height(5.dp))
                    Text("Your music. Your vibe.", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(8.dp))
                    Text("Developed by Ranveer Bawa", style = MaterialTheme.typography.bodyMedium, color = Color.LightGray)
                    Spacer(Modifier.height(22.dp))
                    SocialRow("YouTube channel", "@ranveergamingofficial", Icons.Rounded.PlayCircle) { runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, YOUTUBE_URL.toUri())) } }
                    SocialRow("Main Instagram", "@ranveerbawa17", Icons.Rounded.CameraAlt) { runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, INSTAGRAM_URL.toUri())) } }
                    SocialRow("Developer Instagram", "@dev.ranveerbawa", Icons.Rounded.CameraAlt) { runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, DEVELOPER_INSTAGRAM_URL.toUri())) } }
                    SocialRow("Discord", "ranveerbawa · tap to copy", Icons.Rounded.Forum) {
                        clipboard.setText(androidx.compose.ui.text.AnnotatedString("ranveerbawa")); copied = true
                    }
                    Spacer(Modifier.height(18.dp))
                    Button(onClick = { onDismiss(); onSupport() }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
                        Icon(Icons.Rounded.FavoriteBorder, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Support BAWA MUSIC")
                    }
                    if (copied) Text("Discord username copied", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelSmall)
                    Spacer(Modifier.height(4.dp))
                    Text("An independent community project.", style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                }
            }
        }
    }
}

@Composable
fun BawaSupportDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.Black,
        icon = { Icon(Icons.Rounded.FavoriteBorder, null, tint = MaterialTheme.colorScheme.primary) },
        title = { Text("Support BAWA MUSIC", color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Thank you for supporting independent development.", color = Color.LightGray)
                Surface(shape = RoundedCornerShape(18.dp), color = Color(0xFF101A17)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Rounded.QrCode2, null, modifier = Modifier.size(46.dp), tint = Color.LightGray)
                        Spacer(Modifier.height(6.dp))
                        Text("QR code not configured", fontWeight = FontWeight.SemiBold, color = Color.White)
                        Text("Your personal payment QR can be added later.", style = MaterialTheme.typography.bodySmall, color = Color.LightGray, textAlign = TextAlign.Center)
                    }
                }
                Text("UPI ID", style = MaterialTheme.typography.labelMedium, color = Color.LightGray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(UPI_ID, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = Color.White)
                    IconButton(onClick = { clipboard.setText(androidx.compose.ui.text.AnnotatedString(UPI_ID)); copied = true }) {
                        Icon(if (copied) Icons.Rounded.Check else Icons.Rounded.ContentCopy, if (copied) "Copied" else "Copy UPI ID", tint = Color.LightGray)
                    }
                }
                if (copied) Text("UPI ID copied", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelSmall)
                Text("Choose your UPI app to continue. BAWA MUSIC does not receive payment confirmation.", style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
            }
        },
        confirmButton = {
            Button(onClick = {
                val uri = Uri.parse("upi://pay").buildUpon()
                    .appendQueryParameter("pa", UPI_ID)
                    .appendQueryParameter("pn", "BAWA MUSIC")
                    .appendQueryParameter("cu", "INR")
                    .build()
                val intent = Intent(Intent.ACTION_VIEW, uri)
                runCatching { context.startActivity(Intent.createChooser(intent, "Pay with UPI")) }
            }) { Text("Pay using UPI") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Close") } },
    )
}

@Composable
private fun SocialRow(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF101A17),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold, color = Color.White)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
            }
        }
    }
}

@Composable
internal fun PlayerArtworkSlot(
    modifier: Modifier = Modifier,
    accent: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary,
    content: @Composable () -> Unit,
) {
    androidx.compose.foundation.layout.Box(modifier = modifier) { content() }
}
