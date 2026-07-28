package rb.devspace.avani

import org.json.JSONObject

data class SoilData(
    val timestamp: Long,
    val temperature: Float,
    val airQuality: Float,
    val humidity: Float,
    val soilMoisture: Float
) {
    fun toJson(): JSONObject {
        return JSONObject().apply {
            put("timestamp", timestamp)
            put("temperature", temperature)
            put("airQuality", airQuality)
            put("humidity", humidity)
            put("soilMoisture", soilMoisture)
        }
    }
}



