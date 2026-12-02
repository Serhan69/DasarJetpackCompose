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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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

enum class LoopType {
    FOR_LOOP,
    WHILE_LOOP
}

data class MultiplicationRow(
    val index: Int,
    val baseNumber: Int,
    val multiplier: Int,
    val result: Int,
    val isEven: Boolean,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengulanganScreen(
    onNavigateBack: () -> Unit = {},
    viewModel: PengulanganViewModel = viewModel(),
    namaStudent: String = "Septian Rama Subhan",
    nimStudent: String = "42240222",
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Studi Kasus: Pengulangan",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Konsep Iteration (For & While Loop)",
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
                            imageVector = Icons.Default.Loop,
                            contentDescription = null,
                            tint = Navy900,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Apa itu Pengulangan (Iteration)?",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "Proses mengeksekusi satu atau sekelompok instruksi secara berulang selama kondisi terpenuhi (`for` atau `while`).",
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
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Konfigurasi Tabel Perkalian & Loop",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy900
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = viewModel.inputAngka,
                            onValueChange = { viewModel.onAngkaChange(it) },
                            label = { Text("Angka Perkalian") },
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
                            value = viewModel.inputLimit,
                            onValueChange = { viewModel.onLimitChange(it) },
                            label = { Text("Jumlah Iterasi (N)") },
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

                    Column {
                        Text(
                            text = "Pilih Jenis Loop (Pengulangan):",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Navy800
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FilterChip(
                                selected = viewModel.selectedLoopType == LoopType.FOR_LOOP,
                                onClick = { viewModel.onLoopTypeChange(LoopType.FOR_LOOP) },
                                label = { Text("For Loop (for i in 1..N)") },
                                modifier = Modifier.weight(1f),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Navy900,
                                    selectedLabelColor = Color.White,
                                    containerColor = CyanContainer,
                                    labelColor = Navy900
                                )
                            )

                            FilterChip(
                                selected = viewModel.selectedLoopType == LoopType.WHILE_LOOP,
                                onClick = { viewModel.onLoopTypeChange(LoopType.WHILE_LOOP) },
                                label = { Text("While Loop (while i <= N)") },
                                modifier = Modifier.weight(1f),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Navy900,
                                    selectedLabelColor = Color.White,
                                    containerColor = CyanContainer,
                                    labelColor = Navy900
                                )
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { viewModel.generateIteration() },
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
                                text = "Generasi Tabel Perkalian",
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

            AnimatedVisibility(
                visible = viewModel.isGenerated,
                enter = fadeIn() + slideInVertically()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Ringkasan Statistik Iterasi",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy900
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IterationMetricCard(
                            label = "Total Jumlah Hasil",
                            value = viewModel.totalSum.toString(),
                            accentColor = CyanPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        IterationMetricCard(
                            label = "Jumlah Genap",
                            value = viewModel.countEven.toString(),
                            accentColor = Color(0xFF0284C7),
                            modifier = Modifier.weight(1f)
                        )
                        IterationMetricCard(
                            label = "Jumlah Ganjil",
                            value = viewModel.countOdd.toString(),
                            accentColor = Color(0xFF0F766E),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Text(
                        text = "Hasil Eksekusi Loop (${if (viewModel.selectedLoopType == LoopType.FOR_LOOP) "FOR" else "WHILE"})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy900
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Navy900)
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Iterasi",
                                    color = CyanLight,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    modifier = Modifier.width(60.dp)
                                )
                                Text(
                                    text = "Ekspresi Perkalian",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "Tipe Angka",
                                    color = CyanLight,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            viewModel.generatedList.forEach { (index, baseNumber, multiplier, result, isEven) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = Navy900.copy(alpha = 0.08f),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "#$index",
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Navy900
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Text(
                                        text = "$baseNumber × $multiplier = $result",
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = Navy900,
                                        modifier = Modifier.weight(1f)
                                    )

                                    Surface(
                                        color = if (isEven) Color(0xFFE0F2FE) else Color(0xFFFEF3C7),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(
                                            text = if (isEven) "GENAP" else "GANJIL",
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isEven) Color(0xFF0369A1) else Color(0xFFB45309)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    val loopCodeSnippet = if (viewModel.selectedLoopType == LoopType.FOR_LOOP) {
                        """
                            // Implementasi Pengulangan dengan FOR LOOP
                            val baseNumber = ${viewModel.inputAngka.toIntOrNull() ?: 1}
                            val limit = ${viewModel.inputLimit.toIntOrNull() ?: 10}

                            for (i in 1..limit) {
                                val hasil = baseNumber * i
                                println("${'$'}baseNumber x ${'$'}i = ${'$'}hasil")
                            }
                        """.trimIndent()
                    } else {
                        """
                            // Implementasi Pengulangan dengan WHILE LOOP
                            val baseNumber = ${viewModel.inputAngka.toIntOrNull() ?: 1}
                            val limit = ${viewModel.inputLimit.toIntOrNull() ?: 10}

                            var i = 1
                            while (i <= limit) {
                                val hasil = baseNumber * i
                                println("${'$'}baseNumber x ${'$'}i = ${'$'}hasil")
                                i++ // Increment counter
                            }
                        """.trimIndent()
                    }

                    CodeSnippetCard(
                        title = "Implementasi Kode Kotlin (${if (viewModel.selectedLoopType == LoopType.FOR_LOOP) "FOR LOOP" else "WHILE LOOP"})",
                        code = loopCodeSnippet
                    )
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
fun IterationMetricCard(
    label: String,
    value: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(accentColor)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                color = Navy800.copy(alpha = 0.7f),
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                fontSize = 15.sp,
                color = Navy900,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PengulanganScreenPreview() {
    DasarJetpackComposeTheme {
        PengulanganScreen()
    }
}
