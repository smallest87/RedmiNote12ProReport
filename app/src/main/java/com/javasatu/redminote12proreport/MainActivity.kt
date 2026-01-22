package com.javasatu.redminote12proreport

import android.graphics.Rect
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.hardware.camera2.CameraMetadata.*
import android.os.Bundle
import android.util.Range
import android.util.Size
import androidx.appcompat.app.AppCompatActivity
import com.javasatu.redminote12proreport.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCheck.setOnClickListener {
            runLensReport()
        }
    }

    private fun runLensReport() {
        val manager = getSystemService(CAMERA_SERVICE) as CameraManager
        val sb = StringBuilder()
        val targetIds = listOf("0", "1", "2", "3", "4")

        sb.append("==========================================\n")
        sb.append("   DEVICE REPORT: REDMI NOTE 12 PRO\n")
        sb.append("   Package: javasatu.redminote12proreport\n")
        sb.append("==========================================\n\n")

        for (id in targetIds) {
            try {
                val c = manager.getCameraCharacteristics(id)
                sb.append(">>> CAMERA ID: $id [AKTIF] <<<\n")

                // --- COLOR CORRECTION & CONTROL ---
                sb.append("\n[ COLOR CORRECTION & CONTROL ]\n")
                appendRow(sb, "Aberration Modes", c.get(CameraCharacteristics.COLOR_CORRECTION_AVAILABLE_ABERRATION_MODES), "COLOR_CORRECTION_ABERRATION_MODE_")
                appendRow(sb, "Antibanding Modes", c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES), "CONTROL_AE_ANTIBANDING_MODE_")
                appendRow(sb, "AE Modes", c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), "CONTROL_AE_MODE_")
                appendRow(sb, "Target FPS", c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES))
                appendRow(sb, "AE Comp. Range", c.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE))
                appendRow(sb, "AE Comp. Step", c.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP))
                appendRow(sb, "AE Lock Available", c.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE))
                appendRow(sb, "AF Modes", c.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), "CONTROL_AF_MODE_")
                appendRow(sb, "Effects", c.get(CameraCharacteristics.CONTROL_AVAILABLE_EFFECTS), "CONTROL_EFFECT_MODE_")
                appendRow(sb, "Control Modes", c.get(CameraCharacteristics.CONTROL_AVAILABLE_MODES), "CONTROL_MODE_")
                appendRow(sb, "Scene Modes", c.get(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES), "CONTROL_SCENE_MODE_")
                appendRow(sb, "Video Stab. Modes", c.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES), "CONTROL_VIDEO_STABILIZATION_MODE_")
                appendRow(sb, "AWB Modes", c.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES), "CONTROL_AWB_MODE_")
                appendRow(sb, "AWB Lock Available", c.get(CameraCharacteristics.CONTROL_AWB_LOCK_AVAILABLE))
                appendRow(sb, "Max Regions AE", c.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE))
                appendRow(sb, "Max Regions AF", c.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF))
                appendRow(sb, "Max Regions AWB", c.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB))
                appendRow(sb, "Raw Sens. Boost", c.get(CameraCharacteristics.CONTROL_POST_RAW_SENSITIVITY_BOOST_RANGE))
                appendRow(sb, "Zoom Ratio Range", c.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE))

                // --- LENS & DISTORTION CORRECTION ---
                sb.append("\n[ LENS & DISTORTION CORRECTION ]\n")
                appendRow(sb, "Lens Facing", c.get(CameraCharacteristics.LENS_FACING), "LENS_FACING_")
                appendRow(sb, "Available Apertures", c.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES))
                appendRow(sb, "Filter Densities", c.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FILTER_DENSITIES))
                appendRow(sb, "Focal Lengths", c.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS), unit = "mm")
                appendRow(sb, "Optical Stab.", c.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION), "LENS_OPTICAL_STABILIZATION_MODE_")
                appendRow(sb, "Hyperfocal Dist.", c.get(CameraCharacteristics.LENS_INFO_HYPERFOCAL_DISTANCE), "mm")
                appendRow(sb, "Min Focus Dist.", c.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE), "mm")
                appendRow(sb, "Focus Calib.", c.get(CameraCharacteristics.LENS_INFO_FOCUS_DISTANCE_CALIBRATION), "LENS_INFO_FOCUS_DISTANCE_CALIBRATION_")
                appendRow(sb, "Pose Rotation", c.get(CameraCharacteristics.LENS_POSE_ROTATION))
                appendRow(sb, "Pose Translation", c.get(CameraCharacteristics.LENS_POSE_TRANSLATION))
                appendRow(sb, "Intrinsic Calib.", c.get(CameraCharacteristics.LENS_INTRINSIC_CALIBRATION))
                appendRow(sb, "Lens Distortion", c.get(CameraCharacteristics.LENS_DISTORTION))
                appendRow(sb, "Pose Reference", c.get(CameraCharacteristics.LENS_POSE_REFERENCE), "LENS_POSE_REFERENCE_")
                appendRow(sb, "Distortion Modes", c.get(CameraCharacteristics.DISTORTION_CORRECTION_AVAILABLE_MODES), "DISTORTION_CORRECTION_MODE_")

                // --- SENSOR & FLASH ---
                sb.append("\n[ SENSOR & FLASH ]\n")
                appendRow(sb, "Active Array Size", c.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE))
                appendRow(sb, "Sensitivity Range", c.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE))
                appendRow(sb, "Color Arrangement", c.get(CameraCharacteristics.SENSOR_INFO_COLOR_FILTER_ARRANGEMENT), "SENSOR_INFO_COLOR_FILTER_ARRANGEMENT_")
                appendRow(sb, "Exposure Range", c.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE), "ns")
                appendRow(sb, "Max Frame Duration", c.get(CameraCharacteristics.SENSOR_INFO_MAX_FRAME_DURATION), "ns")
                appendRow(sb, "Physical Size", c.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE), "mm")
                appendRow(sb, "Pixel Array Size", c.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE))
                appendRow(sb, "White Level", c.get(CameraCharacteristics.SENSOR_INFO_WHITE_LEVEL))
                appendRow(sb, "Timestamp Source", c.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE), "SENSOR_INFO_TIMESTAMP_SOURCE_")
                appendRow(sb, "Lens Shading Applied", c.get(CameraCharacteristics.SENSOR_INFO_LENS_SHADING_APPLIED))
                appendRow(sb, "Pre-Corr Array Size", c.get(CameraCharacteristics.SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE))
                appendRow(sb, "Sensor Orientation", c.get(CameraCharacteristics.SENSOR_ORIENTATION), "°")
                appendRow(sb, "Ref Illuminant 1", c.get(CameraCharacteristics.SENSOR_REFERENCE_ILLUMINANT1))
                appendRow(sb, "Ref Illuminant 2", c.get(CameraCharacteristics.SENSOR_REFERENCE_ILLUMINANT2))
                appendRow(sb, "Black Level Pattern", c.get(CameraCharacteristics.SENSOR_BLACK_LEVEL_PATTERN))
                appendRow(sb, "Max Analog Sens.", c.get(CameraCharacteristics.SENSOR_MAX_ANALOG_SENSITIVITY))
                appendRow(sb, "Flash Available", c.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))

                // --- HARDWARE, INFO & REQUEST ---
                sb.append("\n[ HARDWARE, INFO & REQUEST ]\n")
                appendRow(sb, "HW Level", c.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL), "INFO_SUPPORTED_HARDWARE_LEVEL_")
                appendRow(sb, "Info Version", c.get(CameraCharacteristics.INFO_VERSION))
                appendRow(sb, "Capabilities", c.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES), "REQUEST_AVAILABLE_CAPABILITIES_")
                appendRow(sb, "Max Input Streams", c.get(CameraCharacteristics.REQUEST_MAX_NUM_INPUT_STREAMS))
                appendRow(sb, "Pipeline Max Depth", c.get(CameraCharacteristics.REQUEST_PIPELINE_MAX_DEPTH))
                appendRow(sb, "Partial Res Count", c.get(CameraCharacteristics.REQUEST_PARTIAL_RESULT_COUNT))

                // --- SCALER, STATISTICS & OTHERS ---
                sb.append("\n[ SCALER, STATISTICS & OTHERS ]\n")
                appendRow(sb, "Max Digital Zoom", c.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM), "x")
                appendRow(sb, "Cropping Type", c.get(CameraCharacteristics.SCALER_CROPPING_TYPE), "SCALER_CROPPING_TYPE_")
                appendRow(sb, "Face Detect Modes", c.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES), "STATISTICS_FACE_DETECT_MODE_")
                appendRow(sb, "Max Face Count", c.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT))
                appendRow(sb, "Tonemap Curve Points", c.get(CameraCharacteristics.TONEMAP_MAX_CURVE_POINTS))
                appendRow(sb, "Sync Max Latency", c.get(CameraCharacteristics.SYNC_MAX_LATENCY))

                sb.append("\n" + "-".repeat(42) + "\n\n")

            } catch (e: Exception) {
                sb.append(">>> CAMERA ID: $id [ERROR] <<<\n")
                sb.append("-" .repeat(42) + "\n\n")
            }
        }
        binding.tvResult.text = sb.toString()
    }

    private fun appendRow(sb: StringBuilder, label: String, value: Any?, prefix: String = "", unit: String = "") {
        if (value == null) {
            sb.append(String.format("  %-18s: N/A\n", label))
            return
        }

        val itemList = when (value) {
            is IntArray -> value.map { resolveConstant(prefix, it) }
            is FloatArray -> value.map { it.toString() }
            is Array<*> -> value.map { it.toString() }
            else -> null
        }

        if (itemList != null) {
            sb.append(String.format("  %-18s:\n", label))
            for (item in itemList) {
                sb.append(String.format("      - %s %s\n", item, unit))
            }
        } else {
            val formattedValue = when (value) {
                is Rect -> "Rect(${value.left}, ${value.top}, ${value.right}, ${value.bottom})"
                is Range<*> -> "[${value.lower}, ${value.upper}]"
                is Size -> "${value.width}x${value.height}"
                is Int -> resolveConstant(prefix, value)
                else -> value.toString()
            }
            sb.append(String.format("  %-18s: %s %s\n", label, formattedValue, unit))
        }
    }

    private fun resolveConstant(prefix: String, value: Int): String {
        if (prefix.isEmpty()) return value.toString()
        return when (prefix) {
            "COLOR_CORRECTION_ABERRATION_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "FAST" 2 -> "HIGH_QUALITY" else -> "UNKNOWN($value)"
            }
            "CONTROL_AE_ANTIBANDING_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "50HZ" 2 -> "60HZ" 3 -> "AUTO" else -> "UNKNOWN($value)"
            }
            "CONTROL_AE_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "ON" 2 -> "ON_AUTO_FLASH" 3 -> "ON_ALWAYS_FLASH" 4 -> "ON_AUTO_FLASH_REDEYE" 5 -> "ON_EXTERNAL_FLASH" else -> "UNKNOWN($value)"
            }
            "CONTROL_AF_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "AUTO" 2 -> "MACRO" 3 -> "CONTINUOUS_VIDEO" 4 -> "CONTINUOUS_PICTURE" 5 -> "EDOF" else -> "UNKNOWN($value)"
            }
            "CONTROL_EFFECT_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "MONO" 2 -> "NEGATIVE" 3 -> "SOLARIZE" 4 -> "SEPIA" 5 -> "POSTERIZE" 6 -> "WHITEBOARD" 7 -> "BLACKBOARD" 8 -> "AQUA" else -> "UNKNOWN($value)"
            }
            "CONTROL_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "AUTO" 2 -> "USE_SCENE_MODE" 3 -> "OFF_KEEP_STATE" else -> "UNKNOWN($value)"
            }
            "CONTROL_SCENE_MODE_" -> when (value) {
                0 -> "DISABLED" 1 -> "FACE_PRIORITY" 2 -> "ACTION" 3 -> "PORTRAIT" 4 -> "LANDSCAPE" 5 -> "NIGHT" 6 -> "NIGHT_PORTRAIT" 7 -> "THEATRE" 8 -> "BEACH" 9 -> "SNOW" 10 -> "FIREWORKS" 11 -> "SPORTS" 12 -> "PARTY" 13 -> "CANDLELIGHT" 14 -> "BARCODE" 15 -> "HIGH_SPEED_VIDEO" 16 -> "HDR" else -> "CUSTOM($value)"
            }
            "CONTROL_VIDEO_STABILIZATION_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "ON" 2 -> "PREVIEW_STABILIZATION" else -> "UNKNOWN($value)"
            }
            "LENS_FACING_" -> when (value) {
                0 -> "FRONT" 1 -> "BACK" 2 -> "EXTERNAL" else -> "UNKNOWN($value)"
            }
            "INFO_SUPPORTED_HARDWARE_LEVEL_" -> when (value) {
                0 -> "LIMITED" 1 -> "FULL" 2 -> "LEGACY" 3 -> "LEVEL_3" 4 -> "EXTERNAL" else -> "UNKNOWN($value)"
            }
            "CONTROL_AWB_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "AUTO" 2 -> "INCANDESCENT" 3 -> "FLUORESCENT" 4 -> "WARM_FLUORESCENT" 5 -> "DAYLIGHT" 6 -> "CLOUDY" 7 -> "TWILIGHT" 8 -> "SHADE" else -> "UNKNOWN($value)"
            }
            "REQUEST_AVAILABLE_CAPABILITIES_" -> when (value) {
                0 -> "BACKWARD_COMPATIBLE" 1 -> "MANUAL_SENSOR" 2 -> "MANUAL_POST_PROCESSING" 3 -> "RAW" 4 -> "ZSL" 5 -> "READ_SENSOR_SETTINGS" 6 -> "BURST_CAPTURE" 7 -> "MANUAL_LEVEL" 8 -> "DEPTH_OUTPUT" 9 -> "CONSTRAINED_HIGH_SPEED_VIDEO" 10 -> "MOTION_TRACKING" 11 -> "LOGICAL_MULTI_CAMERA" 12 -> "MONOCHROME" 13 -> "SECURE_IMAGE_DATA" 14 -> "SYSTEM_CAMERA" 15 -> "OFFLINE_REPROCESS" 16 -> "REMOSAIC_REPROCESS" 17 -> "DYNAMIC_RANGE_TEN_BIT" 18 -> "STREAM_USE_CASE" 19 -> "COLOR_SPACE_PROFILES" else -> "UNKNOWN($value)"
            }
            "STATISTICS_FACE_DETECT_MODE_" -> when (value) {
                0 -> "OFF" 1 -> "SIMPLE" 2 -> "FULL" else -> "UNKNOWN($value)"
            }
            else -> "$value"
        }
    }
}