package com.daishin.graphics

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090D16)
private val Panel = Color(0xFF121A29)
private val Blue = Color(0xFF55A6FF)
private val Muted = Color(0xFF9AA8BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Blue, background = Bg, surface = Panel,
                onBackground = Color.White, onSurface = Color.White
            )) {
                DaishinApp(
                    onOpenRoblox = { openRoblox() },
                    onHelp = { openHelp() }
                )
            }
        }
    }

    private fun openRoblox() {
        val launch = packageManager.getLaunchIntentForPackage("com.roblox.client")
        if (launch != null) startActivity(launch)
        else startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.roblox.com/mobile")))
    }

    private fun openHelp() {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://en.help.roblox.com/")))
    }
}

private data class Preset(val name: String, val subtitle: String, val detail: String)

@Composable
private fun DaishinApp(onOpenRoblox: () -> Unit, onHelp: () -> Unit) {
    val presets = listOf(
        Preset("Econômico", "Prioriza estabilidade", "Use a qualidade gráfica manual do Roblox em um nível baixo ou automático."),
        Preset("Massinha", "Visual simplificado", "Não existe um comando universal para transformar os gráficos em massinha. O resultado depende dos recursos do próprio jogo."),
        Preset("Escuro", "Visual mais sóbrio", "A iluminação é controlada por cada experiência. Use apenas opções visuais oferecidas pelo jogo."),
        Preset("Padrão", "Sem personalização", "Mantém as configurações normais do Roblox.")
    )
    var selected by remember { mutableStateOf("Econômico") }
    var expanded by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 28.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("DAISHIN", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                        Text("GRAPHICS", color = Blue, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
                    }
                    Surface(color = Color(0xFF16304C), shape = RoundedCornerShape(50)) {
                        Text("V1.0", color = Blue, modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item {
                Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(20.dp)).padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Tune, contentDescription = null, tint = Blue)
                        Spacer(Modifier.width(9.dp))
                        Text("PRESETS VISUAIS", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("Escolha um perfil de referência. O app não altera arquivos, memória ou Fast Flags do Roblox.", color = Muted, fontSize = 13.sp)
                }
            }
            items(presets.size) { index ->
                val preset = presets[index]
                val active = selected == preset.name
                Column(
                    Modifier.fillMaxWidth()
                        .background(if (active) Color(0xFF14243A) else Panel, RoundedCornerShape(16.dp))
                        .border(1.dp, if (active) Blue else Color(0xFF263247), RoundedCornerShape(16.dp))
                        .clickable { selected = preset.name }
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(preset.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(preset.subtitle, color = Muted, fontSize = 12.sp)
                        }
                        if (active) Icon(Icons.Default.CheckCircle, contentDescription = "Selecionado", tint = Blue)
                    }
                    if (active) {
                        Spacer(Modifier.height(10.dp))
                        Text(preset.detail, color = Color(0xFFD1DBE9), fontSize = 13.sp, lineHeight = 19.sp)
                    }
                }
            }
            item {
                Button(onClick = onOpenRoblox, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(14.dp)) {
                    Text("ABRIR ROBLOX", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Default.OpenInNew, contentDescription = null)
                }
            }
            item {
                OutlinedButton(onClick = onHelp, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                    Text("Central de ajuda do Roblox")
                }
            }
            item {
                Text("Compatibilidade e segurança", color = Blue, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text("Esta versão é um companion launcher: organiza perfis, explica ajustes suportados e abre o aplicativo oficial. Não aplica FFlags nem promete mudanças gráficas automáticas.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
    }
}
