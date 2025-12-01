package com.example.omar_alvarado_20251130

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class GraficoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grafico)

        val barChart = findViewById<BarChart>(R.id.barChart)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        configurarGrafico(barChart)

        btnVolver.setOnClickListener {
            finish()
        }
    }

    private fun configurarGrafico(barChart: BarChart) {
        val jugadores = listOf("Romario", "Klinsman", "Maldini", "Higuita", "Maradona")
        val goles = listOf(23, 30, 22, 28, 38)

        val entries = ArrayList<BarEntry>()
        goles.forEachIndexed { index, goles ->
            entries.add(BarEntry(index.toFloat(), goles.toFloat()))
        }

        val dataSet = BarDataSet(entries, "Goles")
        dataSet.color = Color.parseColor("#FF5722")
        dataSet.valueTextColor = Color.WHITE
        dataSet.valueTextSize = 12f

        val barData = BarData(dataSet)
        barChart.data = barData

        val xAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(jugadores)
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.setDrawGridLines(false)
        xAxis.textColor = Color.WHITE
        xAxis.textSize = 12f

        val leftAxis = barChart.axisLeft
        leftAxis.textColor = Color.WHITE
        leftAxis.setDrawGridLines(false)
        leftAxis.textSize = 12f

        barChart.axisLeft.setDrawGridLines(false)
        barChart.axisRight.isEnabled = false

        val legend = barChart.legend
        legend.textColor = Color.WHITE
        legend.textSize = 12f

        barChart.description.isEnabled = false
        barChart.setNoDataTextColor(Color.WHITE)
        barChart.setDrawGridBackground(false)
        barChart.legend.isEnabled = false
        barChart.setDrawBorders(false)
        barChart.setFitBars(true)
        barChart.animateY(1000)

        barChart.invalidate()
    }
}