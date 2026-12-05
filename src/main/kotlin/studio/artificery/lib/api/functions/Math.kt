/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.functions

import kotlin.random.Random

object Math {
    /**
     * A random [Long] between [min] and [max], inclusive.
     *
     * However, returns [min] if [max] is less than or equal to [min].
     */
    fun randBetween(min: Long, max: Long): Long {
        if (max <= min) return min
        return Random.nextLong(
            min, max + 1
        ).coerceIn(Long.MIN_VALUE, Long.MAX_VALUE)
    }

    /**
     * A random [Int] between [min] and [max], inclusive.
     *
     * However, returns [min] if [max] is less than or equal to [min].
     */
    fun randBetween(min: Int, max: Int): Int {
        if (max <= min) return min
        return Random.nextInt(
            min, max + 1
        ).coerceIn(Int.MIN_VALUE, Int.MAX_VALUE)
    }

    /**
     * A random [Byte] between [min] and [max], inclusive.
     *
     * However, returns [min] if [max] is less than or equal to [min].
     */
    fun randBetween(min: Byte, max: Byte): Byte {
        if (max <= min) return min
        return Random.nextInt(
            min.toInt(), max.toInt() + 1
        ).toByte().coerceIn(Byte.MIN_VALUE, Byte.MAX_VALUE)
    }
}
