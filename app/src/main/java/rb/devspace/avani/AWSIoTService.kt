package rb.devspace.avani

import android.content.Context
import android.util.Log
import org.eclipse.paho.client.mqttv3.*
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

object AWSIoTService {
    private const val BROKER_URL = "ssl://a1d2jk54lh13ly-ats.iot.us-east-1.amazonaws.com:8883"
    private const val TOPIC = "sensor/data"
    private const val CLIENT_ID = "iot-android-client"

    private var mqttClient: MqttAsyncClient? = null
    private var appContext: Context? = null
    private var realTimeDataCallback: ((SoilData) -> Unit)? = null

    fun initialize(context: Context) {
        if (appContext == null) {
            appContext = context.applicationContext
        }
    }

    fun connectToAWS(
        caCert: InputStream,
        clientCert: InputStream,
        privateKey: InputStream,
        onConnected: (Boolean) -> Unit
    ) {
        try {
            val options = MqttConnectOptions().apply {
                isCleanSession = true
                socketFactory = AWSIoTUtils.getSocketFactory(caCert, clientCert, privateKey, "key-password")
            }

            mqttClient = MqttAsyncClient(BROKER_URL, CLIENT_ID, null).apply {
                connect(options, null, object : IMqttActionListener {
                    override fun onSuccess(asyncActionToken: IMqttToken?) {
                        Log.d("AWSIoT", "✅ Connected to AWS IoT")
                        subscribeToTopic()
                        onConnected(true)
                    }

                    override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
                        Log.e("AWSIoT", "❌ Connection Failed: ${exception?.message}")
                        onConnected(false)
                    }
                })
            }

        } catch (e: Exception) {
            Log.e("AWSIoT", "⚠️ Connection error: ${e.message}")
            onConnected(false)
        }
    }

    private fun subscribeToTopic() {
        try {
            mqttClient?.subscribe(TOPIC, 1, null, object : IMqttActionListener {
                override fun onSuccess(asyncActionToken: IMqttToken?) {
                    Log.d("AWSIoT", "✅ Subscribed to $TOPIC")
                }

                override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
                    Log.e("AWSIoT", "❌ Subscription Failed: ${exception?.message}")
                }
            }, object : IMqttMessageListener {
                override fun messageArrived(topic: String?, message: MqttMessage?) {
                    val payload = message?.payload?.toString(Charsets.UTF_8) ?: ""
                    Log.d("AWSIoT", "📩 Received: $payload")

                    try {
                        val jsonObject = JSONObject(payload)
                        val data = SoilData(
                            System.currentTimeMillis(),
                            jsonObject.getDouble("temperature").toFloat(),
                            jsonObject.getDouble("humidity").toFloat(),
                            jsonObject.getDouble("airQuality").toFloat(),
                            jsonObject.getDouble("soilMoisture").toFloat()
                        )

                        // Notify real-time data callback
                        realTimeDataCallback?.invoke(data)

                        appContext?.let { context ->
                            saveDataLocally(context, data)
                        } ?: Log.e("AWSIoT", "❌ Context is null!")

                    } catch (e: Exception) {
                        Log.e("AWSIoT", "⚠️ JSON Parsing Error: ${e.message}")
                    }
                }
            })
        } catch (e: Exception) {
            Log.e("AWSIoT", "⚠️ Error subscribing to topic: ${e.message}")
        }
    }

    fun fetchRealTimeData(callback: (SoilData) -> Unit) {
        realTimeDataCallback = callback
    }

    private fun saveDataLocally(context: Context, data: SoilData) {
        try {
            val file = File(context.getExternalFilesDir(null), "soil_data.json")

            val json = JSONObject().apply {
                put("timestamp", data.timestamp)
                put("temperature", data.temperature)
                put("humidity", data.humidity)
                put("airQuality", data.airQuality)
                put("soilMoisture", data.soilMoisture)
            }

            FileOutputStream(file, true).use { fos ->
                fos.write((json.toString() + "\n").toByteArray(Charsets.UTF_8))
            }

            Log.d("AWSIoT", "✅ Data saved at ${file.absolutePath}")

        } catch (e: Exception) {
            Log.e("AWSIoT", "❌ Error writing file: ${e.message}")
        }
    }

    fun disconnect() {
        try {
            mqttClient?.disconnect()
            mqttClient = null
            realTimeDataCallback = null  // Clear callback to avoid memory leaks
            Log.d("AWSIoT", "🛑 Disconnected from AWS IoT")
        } catch (e: Exception) {
            Log.e("AWSIoT", "⚠️ Disconnection error: ${e.message}")
        }
    }
}
