package com.latihan.dasarjetpackcompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel

class PemilihanViewModel : ViewModel() {
    var inputTugas by mutableStateOf("85")
        private set

    var inputUts by mutableStateOf("80")
        private set

    var inputUas by mutableStateOf("90")
        private set

    var evaluationResult by mutableStateOf<EvaluationResult?>(null)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun onTugasChange(value: String) {
        inputTugas = value
        errorMessage = null
    }

    fun onUtsChange(value: String) {
        inputUts = value
        errorMessage = null
    }

    fun onUasChange(value: String) {
        inputUas = value
        errorMessage = null
    }

    fun evaluateSelection() {
        val tugas = inputTugas.toDoubleOrNull()
        val uts = inputUts.toDoubleOrNull()
        val uas = inputUas.toDoubleOrNull()

        if (tugas == null || uts == null || uas == null) {
            errorMessage = "Mohon masukkan angka nilai yang valid untuk Tugas, UTS, dan UAS."
            evaluationResult = null
            return
        }

        if (tugas !in 0.0..100.0 || uts !in 0.0..100.0 || uas !in 0.0..100.0) {
            errorMessage = "Nilai harus berada dalam rentang 0 sampai 100."
            evaluationResult = null
            return
        }

        errorMessage = null

        // Hitung Nilai Akhir
        val nilaiAkhir = (0.30 * tugas) + (0.35 * uts) + (0.35 * uas)

        // Pemilihan dengan WHEN
        val (grade, predikat, color) = when {
            nilaiAkhir >= 85.0 -> Triple("A", "Sangat Memuaskan", Color(0xFF10B981))
            nilaiAkhir >= 75.0 -> Triple("B", "Baik", Color(0xFF0284C7))
            nilaiAkhir >= 65.0 -> Triple("C", "Cukup", Color(0xFFF59E0B))
            nilaiAkhir >= 50.0 -> Triple("D", "Kurang", Color(0xFFF97316))
            else -> Triple("E", "Sangat Kurang", Color(0xFFEF4444))
        }

        // Pemilihan dengan IF-ELSE
        val isLulus = nilaiAkhir >= 60.0
        val statusLulus = if (isLulus) "LULUS" else "TIDAK LULUS"

        // Pemilihan Pesan Evaluasi dengan WHEN
        val evaluasiPesan = when (grade) {
            "A" -> "Luar biasa! Pertahankan prestasi terbaik Anda."
            "B" -> "Sangat baik! Tingkatkan terus kemampuan Anda."
            "C" -> "Cukup baik, perlu ditingkatkan lagi latihan materinya."
            "D" -> "Kurang memuaskan, disarankan berkonsultasi dengan dosen pembimbing."
            else -> "TIDAK LULUS. Diwajibkan mengulang mata kuliah ini pada semester depan."
        }

        evaluationResult = EvaluationResult(
            nilaiTugas = tugas,
            nilaiUts = uts,
            nilaiUas = uas,
            nilaiAkhir = nilaiAkhir,
            grade = grade,
            predikat = predikat,
            statusLulus = statusLulus,
            isLulus = isLulus,
            evaluasiPesan = evaluasiPesan,
            gradeColor = color
        )
    }

    fun reset() {
        inputTugas = "85"
        inputUts = "80"
        inputUas = "90"
        evaluationResult = null
        errorMessage = null
    }
}
