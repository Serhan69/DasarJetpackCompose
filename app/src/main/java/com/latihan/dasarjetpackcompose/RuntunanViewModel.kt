package com.latihan.dasarjetpackcompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RuntunanViewModel : ViewModel() {
    var inputPanjang by mutableStateOf("10")
        private set

    var inputLebar by mutableStateOf("5")
        private set

    var inputTinggi by mutableStateOf("4")
        private set

    var isCalculated by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var stepsList by mutableStateOf<List<SequenceStep>>(emptyList())
        private set

    var luasAlas by mutableDoubleStateOf(0.0)
        private set

    var kelilingAlas by mutableDoubleStateOf(0.0)
        private set

    var volumeBalok by mutableDoubleStateOf(0.0)
        private set

    fun onPanjangChange(value: String) {
        inputPanjang = value
        errorMessage = null
    }

    fun onLebarChange(value: String) {
        inputLebar = value
        errorMessage = null
    }

    fun onTinggiChange(value: String) {
        inputTinggi = value
        errorMessage = null
    }

    fun calculateSequence() {
        val p = inputPanjang.toDoubleOrNull()
        val l = inputLebar.toDoubleOrNull()
        val t = inputTinggi.toDoubleOrNull()

        if (p == null || l == null || t == null) {
            errorMessage = "Masukkan angka yang valid untuk panjang, lebar, dan tinggi."
            isCalculated = false
            return
        }

        if (p <= 0 || l <= 0 || t <= 0) {
            errorMessage = "Nilai dimensi (panjang, lebar, tinggi) harus lebih besar dari 0."
            isCalculated = false
            return
        }

        errorMessage = null

        // Step 1: Inisialisasi
        val step1 = SequenceStep(
            stepNumber = 1,
            title = "Inisialisasi & Input Data",
            description = "Membaca nilai variabel dimensi geometri secara berurutan",
            formulaOrDetail = "val p = $p, val l = $l, val t = $t"
        )

        // Step 2: Perhitungan Luas Alas
        val resLuas = p * l
        val step2 = SequenceStep(
            stepNumber = 2,
            title = "Perhitungan Luas Alas",
            description = "Menghitung luas alas persegi panjang (Panjang × Lebar)",
            formulaOrDetail = "luasAlas = $p × $l = $resLuas cm²"
        )

        // Step 3: Perhitungan Keliling Alas
        val resKeliling = 2 * (p + l)
        val step3 = SequenceStep(
            stepNumber = 3,
            title = "Perhitungan Keliling Alas",
            description = "Menghitung keliling alas (2 × (Panjang + Lebar))",
            formulaOrDetail = "kelilingAlas = 2 × ($p + $l) = $resKeliling cm"
        )

        // Step 4: Perhitungan Volume Balok
        val resVolume = resLuas * t
        val step4 = SequenceStep(
            stepNumber = 4,
            title = "Perhitungan Volume Balok",
            description = "Menghitung volume balok (Luas Alas × Tinggi)",
            formulaOrDetail = "volumeBalok = $resLuas × $t = $resVolume cm³"
        )

        // Step 5: Format dan Output
        val step5 = SequenceStep(
            stepNumber = 5,
            title = "Menampilkan Hasil Akhir",
            description = "Menyusun dan menampilkan ringkasan hasil kalkulasi",
            formulaOrDetail = "Output: Luas=$resLuas cm², Keliling=$resKeliling cm, Volume=$resVolume cm³"
        )

        luasAlas = resLuas
        kelilingAlas = resKeliling
        volumeBalok = resVolume
        stepsList = listOf(step1, step2, step3, step4, step5)
        isCalculated = true
    }

    fun reset() {
        inputPanjang = "10"
        inputLebar = "5"
        inputTinggi = "4"
        isCalculated = false
        errorMessage = null
        stepsList = emptyList()
        luasAlas = 0.0
        kelilingAlas = 0.0
        volumeBalok = 0.0
    }
}
