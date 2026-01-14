package com.example.vayntra.dashboard.owner.analytics

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.*

class OwnerAnalyticsFragment :
    Fragment(R.layout.fragment_owner_analytics) {

    private lateinit var viewModel: OwnerAnalyticsViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[OwnerAnalyticsViewModel::class.java]

        val chart = view.findViewById<LineChart>(R.id.lineChart)
        val growthTv = view.findViewById<TextView>(R.id.tvGrowth)

        viewModel.monthlyRevenue.observe(viewLifecycleOwner) { data ->
            renderChart(chart, data)

            val growth = viewModel.growthPercentage()
            growthTv.text =
                if (growth >= 0) "↑ $growth% from last month"
                else "↓ ${-growth}% from last month"

            growthTv.setTextColor(
                if (growth >= 0)
                    requireContext().getColor(R.color.green)
                else
                    requireContext().getColor(R.color.red)
            )
        }
    }

    private fun renderChart(chart: LineChart, data: List<com.example.vayntra.dashboard.owner.analytics.model.RevenueStat>) {

        val entries = data.mapIndexed { index, item ->
            Entry(index.toFloat(), item.amount.toFloat())
        }

        val set = LineDataSet(entries, "Monthly Revenue").apply {
            color = requireContext().getColor(R.color.brandPrimary)
            valueTextColor = Color.TRANSPARENT
            lineWidth = 3f
            circleRadius = 5f
            setCircleColor(requireContext().getColor(R.color.brandPrimary))
            mode = LineDataSet.Mode.CUBIC_BEZIER
        }

        chart.data = LineData(set)
        chart.description.isEnabled = false
        chart.legend.isEnabled = false
        chart.axisRight.isEnabled = false
        chart.xAxis.isEnabled = false
        chart.animateX(600)
        chart.invalidate()
    }
}
