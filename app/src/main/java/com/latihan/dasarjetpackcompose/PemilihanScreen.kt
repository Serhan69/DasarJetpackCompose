package com.latihan.dasarjetpackcompose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.AltRoute
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Grade
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.latihan.dasarjetpackcompose.ui.theme.CyanContainer
import com.latihan.dasarjetpackcompose.ui.theme.CyanDark
import com.latihan.dasarjetpackcompose.ui.theme.CyanLight
import com.latihan.dasarjetpackcompose.ui.theme.CyanPrimary
import com.latihan.dasarjetpackcompose.ui.theme.DasarJetpackComposeTheme
import com.latihan.dasarjetpackcompose.ui.theme.Navy800
import com.latihan.dasarjetpackcompose.ui.theme.Navy900
import java.util.Locale

data class EvaluationResult(
    val nilaiTugas: Double,
    val nilaiUts: Double,
    val nilaiUas: Double,
    val nilaiAkhir: Double,
    val grade: String,
    val predikat: String,
    val statusLulus: String,
    val isLulus: Boolean,
    val evaluasiPesan: String,
    val gradeColor: Color,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PemilihanScreen(
    onNavigateBack: () -> Unit = {},
    viewModel: PemilihanViewModel = viewModel(),
    namaStudent: String = "Septian Rama Subhan",
    nimStudent: String = "42240222",
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Studi Kasus: Pemilihan",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Konsep Selection (If-Else & When)",
                            color = CyanLight,
                            fontSize = 12.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Navy900
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StudentHeaderCard(
                nama = namaStudent,
                nim = nimStudent
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Navy900)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(CyanPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.AltRoute,
                            contentDescription = null,
                            tint = Navy900,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Apa itu Pemilihan (Selection)?",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "Logika percabangan untuk memilih jalur eksekusi berdasarkan kondisi tertentu menggunakan `if-else` atau `when`.",
                            color = CyanLight,
                            fontSize = 12.sp,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Input Nilai Komponen Mahasiswa",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy900
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = viewModel.inputTugas,
                            onValueChange = { viewModel.onTugasChange(it) },
                            label = { Text("Tugas (30%)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanDark,
                                focusedLabelColor = CyanDark
                            ),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = viewModel.inputUts,
                            onValueChange = { viewModel.onUtsChange(it) },
                            label = { Text("UTS (35%)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanDark,
                                focusedLabelColor = CyanDark
                            ),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = viewModel.inputUas,
                            onValueChange = { viewModel.onUasChange(it) },
                            label = { Text("UAS (35%)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyanDark,
                                focusedLabelColor = CyanDark
                            ),
                            singleLine = true
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { viewModel.evaluateSelection() },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Navy900,
                                contentColor = Color.White
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                tint = CyanLight,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Evaluasi Kategori Nilai",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        IconButton(
                            onClick = { viewModel.reset() },
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Navy900.copy(alpha = 0.08f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reset",
                                tint = Navy900
                            )
                        }
                    }
                }
            }

            viewModel.errorMessage?.let { errorText ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = Color(0xFFDC2626),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = errorText,
                            color = Color(0xFF991B1B),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            viewModel.evaluationResult?.let { eval ->
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn() + slideInVertically()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "HASIL EVALUASI KELULUSAN",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Navy800.copy(alpha = 0.6f),
                                            letterSpacing = 1.sp
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "Nilai Akhir: ${String.format(Locale.US, "%.2f", eval.nilaiAkhir)}",
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = Navy900
                                        )
                                    }

                                    Box(
                                        modifier = Modifier
                                            .size(64.dp)
                                            .clip(CircleShape)
                                            .background(eval.gradeColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = eval.grade,
                                            color = Color.White,
                                            fontSize = 28.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                Surface(
                                    color = if (eval.isLulus) Color(0xFFD1FAE5) else Color(0xFFFEE2E2),
                                    shape = RoundedCornerShape(30.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = if (eval.isLulus) Icons.Default.CheckCircle else Icons.Default.Warning,
                                            contentDescription = null,
                                            tint = if (eval.isLulus) Color(0xFF059669) else Color(0xFFDC2626),
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "STATUS: ${eval.statusLulus} (${eval.predikat})",
                                            color = if (eval.isLulus) Color(0xFF065F46) else Color(0xFF991B1B),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                Surface(
                                    color = CyanContainer,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Catatan: \"${eval.evaluasiPesan}\"",
                                        modifier = Modifier.padding(12.dp),
                                        color = Navy900,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Rincian Logika Pemilihan Ter-eksekusi",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Navy900
                        )

                        SelectionLogicStepCard(
                            logicName = "1. Ekspresi 'when' (Nilai Akhir -> Grade)",
                            conditionText = "when (nilaiAkhir: ${String.format(Locale.US, "%.2f", eval.nilaiAkhir)})",
                            resultText = "Mencocokkan kondisi: >= ${if (eval.nilaiAkhir >= 85) "85" else if (eval.nilaiAkhir >= 75) "75" else if (eval.nilaiAkhir >= 65) "65" else if (eval.nilaiAkhir >= 50) "50" else "< 50"} -> Grade '${eval.grade}' (${eval.predikat})"
                        )

                        SelectionLogicStepCard(
                            logicName = "2. Percabangan 'if-else' (Status Kelulusan)",
                            conditionText = "if (nilaiAkhir >= 60.0)",
                            resultText = "Kondisi (${String.format(Locale.US, "%.2f", eval.nilaiAkhir)} >= 60.0) bernilai ${eval.isLulus.toString().uppercase()} -> Memilih blok ${if (eval.isLulus) "'IF'" else "'ELSE'"} -> Status '${eval.statusLulus}'"
                        )

                        CodeSnippetCard(
                            title = "Implementasi Kode Kotlin (If-Else & When)",
                            code = """
                                // 1. Hitung Nilai Akhir
                                val nilaiAkhir = (0.30 * tugas) + (0.35 * uts) + (0.35 * uas)

                                // 2. Pemilihan Kategori dengan WHEN
                                val grade = when {
                                    nilaiAkhir >= 85.0 -> "A"
                                    nilaiAkhir >= 75.0 -> "B"
                                    nilaiAkhir >= 65.0 -> "C"
                                    nilaiAkhir >= 50.0 -> "D"
                                    else -> "E"
                                }

                                // 3. Pemilihan Status dengan IF-ELSE
                                val status = if (nilaiAkhir >= 60.0) {
                                    "LULUS"
                                } else {
                                    "TIDAK LULUS"
                                }
                            """.trimIndent()
                        )
                    }
                }
            }

            Button(
                onClick = onNavigateBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Navy800,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Kembali ke Menu Utama")
            }
        }
    }
}

@Composable
fun SelectionLogicStepCard(
    logicName: String,
    conditionText: String,
    resultText: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Grade,
                    contentDescription = null,
                    tint = CyanDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = logicName,
                    fontWeight = FontWeight.Bold,
                    color = Navy900,
                    fontSize = 13.sp
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                color = Navy900.copy(alpha = 0.05f),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text(
                        text = "Kondisi: $conditionText",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        color = Navy900,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = resultText,
                        fontSize = 11.sp,
                        color = Navy800.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PemilihanScreenPreview() {
    DasarJetpackComposeTheme {
        PemilihanScreen()
    }
}
