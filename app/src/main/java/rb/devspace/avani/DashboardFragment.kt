package rb.devspace.avani

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.Description
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader

class DashboardFragment : Fragment() {

    private lateinit var soilMoistureChart: LineChart
    private lateinit var temperatureChart: LineChart
    private lateinit var airQualityChart: LineChart
    private lateinit var humidityChart: LineChart

    private lateinit var sensorData: List<Pair<Long, Map<String, Float>>>
    private var currentIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dash, container, false)

        soilMoistureChart = view.findViewById(R.id.soilMoistureChart)
        temperatureChart = view.findViewById(R.id.temperatureChart)
        airQualityChart = view.findViewById(R.id.airQualityChart)
        humidityChart = view.findViewById(R.id.humidityChart)

        lifecycleScope.launch(Dispatchers.IO) {
            sensorData = readJSONData()
            if (sensorData.isNotEmpty()) {
                startDataLoop()
            }
        }

        return view
    }

    private suspend fun startDataLoop() {
        while (isAdded) {
            if (currentIndex >= sensorData.size) {
                currentIndex = 0  // Restart loop
            }

            val serialNumber = currentIndex.toFloat() + 1
            val dataPoint = sensorData[currentIndex].second

            updateChart(soilMoistureChart, dataPoint["soilMoisture"], serialNumber, "Soil Moisture")
            updateChart(temperatureChart, dataPoint["temperature"], serialNumber, "Temperature")
            updateChart(airQualityChart, dataPoint["airQuality"], serialNumber, "Air Quality")
            updateChart(humidityChart, dataPoint["humidity"], serialNumber, "Humidity")

            currentIndex++
            delay(1000) // Update every 5 seconds
        }
    }

    private fun readJSONData(): List<Pair<Long, Map<String, Float>>> {
        return try {
            val inputStream = requireContext().assets.open("soildata.json")
            val reader = BufferedReader(InputStreamReader(inputStream))
            val jsonString = reader.use { it.readText() }
            val jsonArray = JSONArray(jsonString)

            val data = mutableListOf<Pair<Long, Map<String, Float>>>()

            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                val timestamp = jsonObject.getLong("timestamp")

                val payload = jsonObject.optJSONObject("payload")?.optJSONObject("payload")
                    ?: continue

                val values = mutableMapOf<String, Float>()
                listOf("temperature", "airQuality", "humidity", "soilMoisture").forEach { key ->
                    payload.optDouble(key, Double.NaN).takeIf { !it.isNaN() }?.toFloat()?.let { values[key] = it }
                }

                data.add(Pair(timestamp, values))
            }

            data
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    private fun updateChart(chart: LineChart, value: Float?, xValue: Float, label: String) {
        if (value == null || !isAdded) return

        val dataset = if (chart.data != null && chart.data.dataSetCount > 0) {
            chart.data.getDataSetByIndex(0) as LineDataSet
        } else {
            val newDataset = LineDataSet(mutableListOf(), label).apply {
                setDrawCircles(false)
                setDrawValues(false)
                valueTextColor = requireContext().getColor(R.color.descText2)
            }
            chart.data = LineData(newDataset)
            newDataset
        }

        dataset.addEntry(Entry(xValue, value))

        chart.data.notifyDataChanged()
        chart.notifyDataSetChanged()

        styleChart(chart)
    }

    private fun styleChart(chart: LineChart) {
        chart.description = Description().apply { text = "" }
        chart.axisLeft.textColor = requireContext().getColor(R.color.descText2)
        chart.axisRight.textColor = requireContext().getColor(R.color.descText2)
        chart.xAxis.textColor = requireContext().getColor(R.color.descText2)
        chart.legend.textColor = requireContext().getColor(R.color.descText2)
        chart.invalidate()
    }
}
