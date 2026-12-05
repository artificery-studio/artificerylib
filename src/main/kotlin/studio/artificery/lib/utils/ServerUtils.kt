/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.utils

import net.minecraft.server.MinecraftServer

object ServerUtils {
    var SERVER: MinecraftServer? = null

    /**
     * @return The currently active [MinecraftServer] instance.
     */
    fun currentServer(): MinecraftServer? {
        return SERVER
    }
}
