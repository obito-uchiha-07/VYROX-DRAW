package com.obito.autodraw

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SupportAccent = Color(0xFFBFC7D0)
private val SupportGreen = Color(0xFF8FD5AE)

@Composable
fun HelpSupportCenter(
    userId: String,
    userNickname: String,
    userCharm: String,
    userPhotoUrl: String
) {
    val context = LocalContext.current
    val ownerId = "384969427"
    val linked = userId.isNotBlank() && userNickname.isNotBlank()
    val card = MaterialTheme.colorScheme.surface
    val muted = MaterialTheme.colorScheme.onSurfaceVariant
    val main = MaterialTheme.colorScheme.onSurface
    val edge = MaterialTheme.colorScheme.outlineVariant.copy(alpha = .62f)
    val shape = RoundedCornerShape(15.dp)

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(13.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("HELP & SUPPORT", color = main, fontSize = 22.sp,
                fontWeight = FontWeight.Black, letterSpacing = .8.sp)
            Text("Need assistance? Reach the VYROX owner through WePlay.",
                color = muted, fontSize = 12.sp)
        }

        // Official VYROX owner and WePlay contact information.
        Column(
            Modifier.fillMaxWidth()
                .background(Brush.linearGradient(listOf(card, MaterialTheme.colorScheme.surfaceVariant, card)), shape)
                .border(1.dp, edge, shape).padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Image(
                    painter = painterResource(R.drawable.owner_weplay_mascot),
                    contentDescription = "VYROX owner profile",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(62.dp).clip(RoundedCornerShape(14.dp))
                        .border(1.5.dp, SupportAccent, RoundedCornerShape(14.dp))
                )
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text("OBITO UCHIHA", color = main, fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold, letterSpacing = .4.sp)
                    Text("VYROX OWNER", color = muted, fontSize = 9.sp,
                        fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                    Text("Official WePlay Contact", color = muted, fontSize = 11.sp)
                }
                Text("OWNER", color = main, fontSize = 8.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.background(SupportAccent.copy(alpha = .16f), RoundedCornerShape(5.dp))
                        .padding(horizontal = 8.dp, vertical = 5.dp))
            }
            HorizontalDivider(color = edge)
            Text("OFFICIAL OWNER · WEPLAY ID", color = muted, fontSize = 9.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Row(
                Modifier.fillMaxWidth().background(Color.Black.copy(alpha = .22f), RoundedCornerShape(9.dp))
                    .border(1.dp, edge, RoundedCornerShape(9.dp))
                    .padding(start = 12.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(ownerId, color = main, fontSize = 20.sp, fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp, modifier = Modifier.weight(1f))
                TextButton(onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("VYROX Owner WePlay ID", ownerId))
                    Toast.makeText(context, "Owner WePlay ID copied", Toast.LENGTH_SHORT).show()
                }) { Text("COPY ID", color = main, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold) }
            }
            Text("OFFICIAL WEPLAY OWNER CONTACT", color = muted, fontSize = 10.sp,
                fontWeight = FontWeight.Bold, letterSpacing = .7.sp)
        }

        Column(
            Modifier.fillMaxWidth().background(card, shape).border(1.dp, edge, shape).padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text("CONTACT THE OWNER ON WEPLAY", color = main, fontSize = 13.sp,
                fontWeight = FontWeight.ExtraBold)
            Text("For app support, questions, or assistance, contact the VYROX owner directly.",
                color = muted, fontSize = 11.sp, lineHeight = 16.sp)
            listOf(
                "1. Tap COPY ID above.",
                "2. Open the WePlay app.",
                "3. Search for WePlay ID 384969427.",
                "4. Open the Obito Uchiha profile and send a message."
            ).forEach { step ->
                Row(horizontalArrangement = Arrangement.spacedBy(9.dp), verticalAlignment = Alignment.Top) {
                    Box(Modifier.padding(top = 5.dp).size(5.dp).background(SupportAccent, RoundedCornerShape(50)))
                    Text(step, color = main, fontSize = 11.sp, lineHeight = 16.sp)
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(9.dp))
                .border(1.dp, edge, RoundedCornerShape(9.dp)).padding(11.dp),
            horizontalArrangement = Arrangement.spacedBy(9.dp), verticalAlignment = Alignment.Top
        ) {
            Text("i", color = main, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text("Include your VYROX app version and a short description of the issue. Never share your password or verification codes.",
                color = muted, fontSize = 10.sp, lineHeight = 15.sp)
        }

        HorizontalDivider(color = edge, modifier = Modifier.padding(vertical = 2.dp))

        // The currently linked user's saved WePlay profile.
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("MY WEPLAY ACCOUNT", color = main, fontSize = 16.sp,
                fontWeight = FontWeight.Black, letterSpacing = .45.sp)
            Spacer(Modifier.weight(1f))
            Text(if (linked) "LINKED" else "NOT LINKED",
                color = if (linked) SupportGreen else muted, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(6.dp))
                    .padding(horizontal = 9.dp, vertical = 6.dp))
        }
        Column(
            Modifier.fillMaxWidth().background(card, shape).border(1.dp, edge, shape).padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(11.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                if (userPhotoUrl.isNotBlank()) {
                    coil.compose.AsyncImage(
                        model = userPhotoUrl,
                        contentDescription = "Linked WePlay profile photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(66.dp).clip(RoundedCornerShape(13.dp))
                            .border(1.dp, edge, RoundedCornerShape(13.dp))
                    )
                } else {
                    Box(Modifier.size(66.dp).background(MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                        Text("W", color = main, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(userNickname.ifBlank { "No WePlay account linked" }, color = main,
                        fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Text(if (userId.isBlank()) "No WePlay ID saved" else "WEPLAY ID · $userId",
                        color = muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
            HorizontalDivider(color = edge)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("CHARMS", color = muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(userCharm.ifBlank { "Not available" }, color = main, fontSize = 12.sp,
                    fontWeight = FontWeight.Bold)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("ACCOUNT STATUS", color = muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(if (linked) "LINKED PROFILE" else "NOT LINKED",
                    color = if (linked) SupportGreen else muted, fontSize = 10.sp,
                    fontWeight = FontWeight.Bold)
            }
            Text(
                if (linked) "This is the WePlay profile saved during VYROX registration."
                else "Your WePlay profile will appear here after completing account registration.",
                color = muted, fontSize = 10.sp, lineHeight = 15.sp
            )
        }
        Text("VYROX · OWNER SUPPORT", color = muted, fontSize = 8.sp,
            fontWeight = FontWeight.Bold, letterSpacing = 1.7.sp,
            modifier = Modifier.fillMaxWidth().padding(top = 1.dp), textAlign = TextAlign.Center)
    }
}
