package com.example.budget_e_moble_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class SpendVsGoalChartActivity : AppCompatActivity() {

    private lateinit var barChart: BarChart

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_spend_vs_goal)

        barChart = findViewById(R.id.spendGoalChart)

        val categories = listOf("Food", "Transport", "Entertainment", "Utilities")
        val spendValues = floatArrayOf(900f, 500f, 300f, 400f)
        val goalValues = floatArrayOf(800f, 700f, 500f, 450f)

        val spendEntries = mutableListOf<BarEntry>()
        val goalEntries = mutableListOf<BarEntry>()

        for (i in categories.indices) {
            spendEntries.add(BarEntry(i.toFloat(), spendValues[i]))
            goalEntries.add(BarEntry(i.toFloat(), goalValues[i]))
        }

        val spendDataSet = BarDataSet(spendEntries, "Spend").apply {
            color = resources.getColor(R.color.colorPrimary, null)
        }

        val goalDataSet = BarDataSet(goalEntries, "Goal").apply {
            color = resources.getColor(R.color.teal_700, null)
        }

        val barData = BarData(spendDataSet, goalDataSet).apply {
            barWidth = 0.4f
        }

        barChart.data = barData
        barChart.setFitBars(true)
        barChart.setScaleEnabled(false)
        barChart.description.isEnabled = false

        // Grouped bars config
        barChart.xAxis.apply {
            valueFormatter = IndexAxisValueFormatter(categories)
            position = XAxis.XAxisPosition.BOTTOM
            granularity = 1f
            isGranularityEnabled = true
            setDrawGridLines(false)
        }

        barChart.axisLeft.axisMinimum = 0f
        barChart.axisRight.isEnabled = false
        barChart.xAxis.axisMinimum = -0.5f
        barChart.xAxis.axisMaximum = categories.size.toFloat()
        barChart.groupBars(0f, 0.2f, 0.02f) // groupSpace = 0.2f, barSpace = 0.02f
        barChart.invalidate()
    }
}
