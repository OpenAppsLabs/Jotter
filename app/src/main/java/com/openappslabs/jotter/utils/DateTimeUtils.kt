/*
 * Copyright (c) 2026 Open Apps Labs
 *
 * This file is part of Jotter
 *
 * Jotter is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *
 * Jotter is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with Jotter.
 * If not, see <https://www.gnu.org/licenses/>.
 */

package com.openappslabs.jotter.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateTimeUtils {
    fun formatDate(timeMillis: Long, dateFormat: String = "dd MMM"): String {
        val date = Date(timeMillis)
        val datePattern = if (dateFormat.contains("/")) "$dateFormat/yyyy" else "$dateFormat yyyy"
        return SimpleDateFormat(datePattern, Locale.getDefault()).format(date)
    }

    fun formatTime(timeMillis: Long, is24HourFormat: Boolean): String {
        val date = Date(timeMillis)
        val pattern = if (is24HourFormat) "HH:mm" else "h:mm a"
        return SimpleDateFormat(pattern, Locale.getDefault()).format(date)
    }

    fun formatDateTime(timeMillis: Long, is24HourFormat: Boolean): String {
        return "${formatDate(timeMillis)} ${formatTime(timeMillis, is24HourFormat)}"
    }

    fun formatCombined(timeMillis: Long, dateFormat: String, is24HourFormat: Boolean): String {
        val date = Date(timeMillis)
        val datePattern = if (dateFormat.contains("/")) "$dateFormat/yyyy" else "$dateFormat yyyy"
        val timePattern = if (is24HourFormat) "HH:mm" else "hh:mm a"
        val pattern = "$datePattern, $timePattern"
        return SimpleDateFormat(pattern, Locale.getDefault()).format(date)
    }

    fun formatForFile(): String {
        val date = Date()
        return SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(date)
    }

    fun getCardDateFormatter(
        dateFormat: String,
        isGridView: Boolean,
        locale: Locale = Locale.getDefault()
    ): SimpleDateFormat {
        val format = if (!isGridView) {
            if (dateFormat.contains("/")) "$dateFormat/yyyy"
            else "$dateFormat yyyy"
        } else {
            dateFormat
        }
        return SimpleDateFormat(format, locale)
    }

    fun formatPattern(
        pattern: String,
        timeMillis: Long = System.currentTimeMillis(),
        locale: Locale = Locale.getDefault()
    ): String {
        return SimpleDateFormat(pattern, locale).format(Date(timeMillis))
    }
}