package com.quranapp.android.qibla

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.tan

class QiblaCompassManager(context: Context) : SensorEventListener {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
    private val rotationSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
    private val accelSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    private val magnetSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

    val hasCompassSensor: Boolean =
        rotationSensor != null || (accelSensor != null && magnetSensor != null)

    private val _azimuthFlow = MutableStateFlow(0f)
    val azimuthFlow: StateFlow<Float> = _azimuthFlow.asStateFlow()

    private val _needsCalibration = MutableStateFlow(false)
    val needsCalibration: StateFlow<Boolean> = _needsCalibration.asStateFlow()

    private val rotationMatrix = FloatArray(9)
    private val orientationAngles = FloatArray(3)

    private var lastAccel: FloatArray? = null
    private var lastMagnet: FloatArray? = null

    fun startListening() {
        if (rotationSensor != null) {
            sensorManager?.registerListener(this, rotationSensor, SensorManager.SENSOR_DELAY_UI)
        } else {
            accelSensor?.let { sensorManager?.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) }
            magnetSensor?.let { sensorManager?.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) }
        }
    }

    fun stopListening() {
        sensorManager?.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type == Sensor.TYPE_ROTATION_VECTOR) {
            SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
            SensorManager.getOrientation(rotationMatrix, orientationAngles)
            var azimuth = Math.toDegrees(orientationAngles[0].toDouble()).toFloat()
            azimuth = (azimuth + 360f) % 360f
            _azimuthFlow.value = azimuth
        } else {
            if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                lastAccel = event.values.clone()
            } else if (event.sensor.type == Sensor.TYPE_MAGNETIC_FIELD) {
                lastMagnet = event.values.clone()
            }
            if (lastAccel != null && lastMagnet != null) {
                val success = SensorManager.getRotationMatrix(rotationMatrix, null, lastAccel, lastMagnet)
                if (success) {
                    SensorManager.getOrientation(rotationMatrix, orientationAngles)
                    var azimuth = Math.toDegrees(orientationAngles[0].toDouble()).toFloat()
                    azimuth = (azimuth + 360f) % 360f
                    _azimuthFlow.value = azimuth
                }
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        if (sensor?.type == Sensor.TYPE_MAGNETIC_FIELD || sensor?.type == Sensor.TYPE_ROTATION_VECTOR) {
            _needsCalibration.value = accuracy == SensorManager.SENSOR_STATUS_UNRELIABLE ||
                accuracy == SensorManager.SENSOR_STATUS_ACCURACY_LOW
        }
    }

    companion object {
        fun calculateQiblaBearing(lat: Double, lng: Double): Float {
            val makkahLat = Math.toRadians(21.4225)
            val makkahLng = Math.toRadians(39.8262)
            val phi = Math.toRadians(lat)
            val lambda = Math.toRadians(lng)
            val deltaLambda = makkahLng - lambda

            val y = sin(deltaLambda)
            val x = cos(phi) * tan(makkahLat) - sin(phi) * cos(deltaLambda)
            val qibla = Math.toDegrees(atan2(y, x)).toFloat()
            return (qibla + 360f) % 360f
        }

        fun calculateDistanceToMakkah(lat: Double, lng: Double): Int {
            val r = 6371.0 // Radius bumi dalam km
            val dLat = Math.toRadians(21.4225 - lat)
            val dLng = Math.toRadians(39.8262 - lng)
            val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(lat)) * cos(Math.toRadians(21.4225)) *
                sin(dLng / 2) * sin(dLng / 2)
            val c = 2 * atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1 - a))
            return (r * c).toInt()
        }
    }
}
