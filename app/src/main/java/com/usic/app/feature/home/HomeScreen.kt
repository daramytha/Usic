package com.usic.app.feature.home

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.usic.app.core.components.GlassCard
import com.usic.app.core.theme.UsicPurple
import com.usic.app.data.model.Track

@Composable
fun HomeScreen(
    onOpenPlayer: () -> Unit,
    onOpenSearch: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val tracks by viewModel.tracks.collectAsState()
    val context = LocalContext.current

    // Tentukan izin berdasarkan versi Android
    val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_AUDIO
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    // Cek apakah izin sudah diberikan
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, permission) == android.content.pm.PackageManager.PERMISSION_GRANTED
        )
    }

    // Launcher untuk meminta izin
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasPermission = isGranted
        if (isGranted) {
            viewModel.scanDevice()
        }
    }

    // Minta izin otomatis saat layar dibuka
    LaunchedEffect(Unit) {
        if (!hasPermission) {
            permissionLauncher.launch(permission)
        } else if (tracks.isEmpty()) {
            viewModel.scanDevice()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF2E1C2B), Color(0xFF0D0D12))))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(vertical = 24.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Usic", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Row {
                        IconButton(onClick = { viewModel.scanDevice() }) {
                            Icon(Icons.Default.Refresh, contentDescription = "Scan", tint = Color.White)
                        }
                        IconButton(onClick = onOpenSearch) {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                        }
                    }
                }
            }

            if (!hasPermission) {
                item {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Izin diperlukan", color = Color.White, fontWeight = FontWeight.Bold)
                            Text(
                                "Beri izin akses audio untuk memutar musik di perangkat kamu.",
                                color = Color.White.copy(alpha = 0.7f),
                                fontSize = 13.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Beri Izin",
                                color = UsicPurple,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { permissionLauncher.launch(permission) }
                            )
                        }
                    }
                }
            }

            if (tracks.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = UsicPurple)
                    }
                }
            } else {
                item { Text("Recently Played", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold) }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(tracks.take(5)) { track ->
                            RecentCard(track) { viewModel.play(track); onOpenPlayer() }
                        }
                    }
                }

                item { Text("All Songs", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold) }
                items(tracks) { track ->
                    TrackRow(track) { viewModel.play(track); onOpenPlayer() }
                }
            }
        }
    }
}

@Composable
private fun RecentCard(track: Track, onClick: () -> Unit) {
    Column(modifier = Modifier.width(140.dp)) {
        GlassCard(modifier = Modifier.size(140.dp).clickable(onClick = onClick)) {
            AsyncImage(
                model = track.albumArtUrl.ifBlank { null },
                contentDescription = track.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp))
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(track.title, color = Color.White, fontSize = 14.sp, maxLines = 1)
        Text(track.artist, color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp, maxLines = 1)
    }
}

@Composable
private fun TrackRow(track: Track, onPlay: () -> Unit) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = track.albumArtUrl.ifBlank { null },
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(track.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text(track.artist, color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp, maxLines = 1)
            }
            IconButton(
                onClick = onPlay,
                modifier = Modifier.background(UsicPurple, CircleShape)
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.White)
            }
        }
    }
}
