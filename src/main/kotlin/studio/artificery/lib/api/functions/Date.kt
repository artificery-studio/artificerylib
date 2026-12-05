/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.functions

import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date

object Date {
    fun ymdhisToReadable(ymdhis: String): String {
        val ymdhisformat: DateFormat = SimpleDateFormat("yyyyMMddHHmmss")
        val readableformat: DateFormat = SimpleDateFormat("yyyy/MM/dd, HH:mm:ss")
        return try {
            readableformat.format(ymdhisformat.parse(ymdhis))
        } catch (e: ParseException) {
            ymdhis
        }
    }
    fun getNowInYmdhis(): String {
        val now = Date()
        return SimpleDateFormat("yyyyMMddHHmmss")
            .format(now)
    }
}
