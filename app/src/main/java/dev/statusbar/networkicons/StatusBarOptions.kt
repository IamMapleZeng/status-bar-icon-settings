package dev.statusbar.networkicons

import android.content.SharedPreferences

internal enum class WeatherLanguage { SYSTEM, CHINESE, ENGLISH }

internal const val DEFAULT_FLASH_SECONDS = 3
internal val FLASH_SECONDS = 1..15
internal const val DEFAULT_MEDIUM_SPEED_KB = 50
internal const val DEFAULT_HIGH_SPEED_KB = 1024
internal val LOW_LEVEL_COLOR = 0xFFD32F2F.toInt()
internal val MEDIUM_LEVEL_COLOR = 0xFFF57C00.toInt()
internal val HIGH_LEVEL_COLOR = 0xFF32A852.toInt()

internal const val DEFAULT_BATTERY_MEDIUM_START = 30
internal const val DEFAULT_BATTERY_MEDIUM_END = 60

internal data class BatteryLineColors(
    val mediumStart: Int = DEFAULT_BATTERY_MEDIUM_START,
    val mediumEnd: Int = DEFAULT_BATTERY_MEDIUM_END,
    val low: Int = LOW_LEVEL_COLOR,
    val medium: Int = MEDIUM_LEVEL_COLOR,
    val high: Int = HIGH_LEVEL_COLOR,
) {
    fun colorAt(percent: Double): Int = when {
        percent < mediumStart -> low
        percent <= mediumEnd -> medium
        else -> high
    }
}

internal data class StatusBarOptions(
    val showWeather: Boolean = true,
    val showWeatherCondition: Boolean = false,
    val showWeatherUnit: Boolean = false,
    val weatherLanguage: WeatherLanguage = WeatherLanguage.SYSTEM,
    val speedColors: Boolean = true,
    val mediumSpeedKb: Int = DEFAULT_MEDIUM_SPEED_KB,
    val highSpeedKb: Int = DEFAULT_HIGH_SPEED_KB,
    val mediumSpeedColor: Int = MEDIUM_LEVEL_COLOR,
    val highSpeedColor: Int = LOW_LEVEL_COLOR,
    val speedSmoothing: Boolean = true,
    val batteryColors: Boolean = true,
    val batteryLineColors: BatteryLineColors = BatteryLineColors(),
    val weekday: Boolean = false,
    val dimSeconds: Boolean = true,
    val clockGestures: Boolean = true,
    val iconOrder: String = "",
    val iconSpacing: Int? = null,
    val speedByClock: Boolean = false,
    val notificationApps: String? = null,
    val notificationFlash: Boolean = true,
    val notificationFlashSeconds: Int = DEFAULT_FLASH_SECONDS,
    val notificationFlashStart: Int = 0xFF42A5F5.toInt(),
    val notificationFlashEnd: Int = 0xFFAB47BC.toInt(),
    val readingApps: String = "",
    val gamingApps: String = "",
    val rainNotice: Boolean = true,
    val headphoneTrack: Boolean = true,
    val timerLine: Boolean = true,
    val hourlyStar: Boolean = false,
    val chargeParticles: Boolean = true,
    val privacyLabels: Boolean = true,
    val batteryPercentage: Boolean = true,
    val chargingPower: Boolean = true,
    val calendarCountdown: Boolean = true,
    val calendarTitle: Boolean = true,
    val rainDrops: Boolean = true,
    val chargeFinale: Boolean = true,
    val unreadDot: Boolean = true,
) {
    fun save(editor: SharedPreferences.Editor) {
        editor.putBoolean("show_weather", showWeather)
            .putBoolean("show_weather_condition", showWeatherCondition)
            .putBoolean("show_weather_unit", showWeatherUnit)
            .putString("weather_language", weatherLanguage.name)
            .putBoolean("speed_colors", speedColors)
            .putInt("medium_speed_kb", mediumSpeedKb)
            .putInt("high_speed_kb", highSpeedKb)
            .putInt("medium_speed_color", mediumSpeedColor)
            .putInt("high_speed_color", highSpeedColor)
            .putBoolean("speed_smoothing", speedSmoothing)
            .putBoolean("battery_colors", batteryColors)
            .putInt("battery_medium_start", batteryLineColors.mediumStart)
            .putInt("battery_medium_end", batteryLineColors.mediumEnd)
            .putInt("battery_low_color", batteryLineColors.low)
            .putInt("battery_medium_color", batteryLineColors.medium)
            .putInt("battery_high_color", batteryLineColors.high)
            .putBoolean("clock_weekday", weekday)
            .putBoolean("clock_dim_seconds", dimSeconds)
            .putBoolean("clock_gestures", clockGestures)
            .putString("icon_order", iconOrder)
            .putInt("icon_spacing", iconSpacing ?: -1)
            .putBoolean("speed_by_clock", speedByClock)
            .putString("notification_apps", notificationApps)
            .putBoolean("notification_flash", notificationFlash)
            .putInt("notification_flash_seconds", notificationFlashSeconds)
            .putInt("notification_flash_start", notificationFlashStart)
            .putInt("notification_flash_end", notificationFlashEnd)
            .putString("reading_apps", readingApps)
            .putString("gaming_apps", gamingApps)
            .putBoolean("rain_notice", rainNotice)
            .putBoolean("headphone_track", headphoneTrack)
            .putBoolean("timer_line", timerLine)
            .putBoolean("hourly_star", hourlyStar)
            .putBoolean("charge_particles", chargeParticles)
            .putBoolean("privacy_labels", privacyLabels)
            // Keep the original preference key so existing users retain their tap setting.
            .putBoolean("battery_estimate", batteryPercentage)
            .putBoolean("charging_power", chargingPower)
            .putBoolean("calendar_countdown", calendarCountdown)
            .putBoolean("calendar_title", calendarTitle)
            .putBoolean("rain_drops", rainDrops)
            .putBoolean("charge_finale", chargeFinale)
            .putBoolean("unread_dot", unreadDot)
    }

    companion object {
        fun read(values: Map<String, *>): StatusBarOptions {
            val medium = values["medium_speed_kb"] as? Int ?: DEFAULT_MEDIUM_SPEED_KB
            val high = values["high_speed_kb"] as? Int ?: DEFAULT_HIGH_SPEED_KB
            val validSpeedRanges = medium > 0 && high > medium
            val batteryStart = values["battery_medium_start"] as? Int ?: DEFAULT_BATTERY_MEDIUM_START
            val batteryEnd = values["battery_medium_end"] as? Int ?: DEFAULT_BATTERY_MEDIUM_END
            val validBatteryRange = batteryStart in 1..98 && batteryEnd in (batteryStart + 1)..99
            return StatusBarOptions(
                showWeather = values["show_weather"] as? Boolean ?: true,
                showWeatherCondition = values["show_weather_condition"] == true,
                showWeatherUnit = values["show_weather_unit"] == true,
                weatherLanguage = WeatherLanguage.entries.firstOrNull { it.name == values["weather_language"] }
                    ?: WeatherLanguage.SYSTEM,
                speedColors = values["speed_colors"] as? Boolean ?: true,
                mediumSpeedKb = if (validSpeedRanges) medium else DEFAULT_MEDIUM_SPEED_KB,
                highSpeedKb = if (validSpeedRanges) high else DEFAULT_HIGH_SPEED_KB,
                mediumSpeedColor = values["medium_speed_color"] as? Int ?: MEDIUM_LEVEL_COLOR,
                highSpeedColor = values["high_speed_color"] as? Int ?: LOW_LEVEL_COLOR,
                speedSmoothing = values["speed_smoothing"] as? Boolean ?: true,
                batteryColors = values["battery_colors"] as? Boolean ?: true,
                batteryLineColors = BatteryLineColors(
                    mediumStart = if (validBatteryRange) batteryStart else DEFAULT_BATTERY_MEDIUM_START,
                    mediumEnd = if (validBatteryRange) batteryEnd else DEFAULT_BATTERY_MEDIUM_END,
                    low = values["battery_low_color"] as? Int ?: LOW_LEVEL_COLOR,
                    medium = values["battery_medium_color"] as? Int ?: MEDIUM_LEVEL_COLOR,
                    high = values["battery_high_color"] as? Int ?: HIGH_LEVEL_COLOR,
                ),
                weekday = values["clock_weekday"] == true,
                dimSeconds = values["clock_dim_seconds"] as? Boolean ?: true,
                clockGestures = values["clock_gestures"] as? Boolean ?: true,
                iconOrder = values["icon_order"] as? String ?: "",
                iconSpacing = (values["icon_spacing"] as? Int)?.takeIf { it in 0..12 },
                speedByClock = values["speed_by_clock"] == true,
                notificationApps = values["notification_apps"] as? String,
                notificationFlash = values["notification_flash"] as? Boolean ?: true,
                notificationFlashSeconds = (values["notification_flash_seconds"] as? Int)
                    ?.takeIf { it in FLASH_SECONDS } ?: DEFAULT_FLASH_SECONDS,
                notificationFlashStart = values["notification_flash_start"] as? Int ?: 0xFF42A5F5.toInt(),
                notificationFlashEnd = values["notification_flash_end"] as? Int ?: 0xFFAB47BC.toInt(),
                readingApps = values["reading_apps"] as? String ?: "",
                gamingApps = values["gaming_apps"] as? String ?: "",
                rainNotice = values["rain_notice"] as? Boolean ?: true,
                headphoneTrack = values["headphone_track"] as? Boolean ?: true,
                timerLine = values["timer_line"] as? Boolean ?: true,
                hourlyStar = values["hourly_star"] == true,
                chargeParticles = values["charge_particles"] as? Boolean ?: true,
                privacyLabels = values["privacy_labels"] as? Boolean ?: true,
                batteryPercentage = values["battery_estimate"] as? Boolean ?: true,
                chargingPower = values["charging_power"] as? Boolean ?: true,
                calendarCountdown = values["calendar_countdown"] as? Boolean ?: true,
                calendarTitle = values["calendar_title"] as? Boolean ?: true,
                rainDrops = values["rain_drops"] as? Boolean ?: true,
                chargeFinale = values["charge_finale"] as? Boolean ?: true,
                unreadDot = values["unread_dot"] as? Boolean ?: true,
            )
        }
    }
}

internal fun packageNames(value: String): Set<String> =
    value.split(Regex("[,，;；\\s]+")).filter(String::isNotBlank).toSet()

internal val sortableSlots = listOf("network_speed", "wifi", "mobile", "bluetooth", "battery")
