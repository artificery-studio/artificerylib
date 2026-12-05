/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.functions

import net.minecraft.server.MinecraftServer
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.Level
import net.minecraft.world.level.storage.LevelResource
import java.nio.file.Path
import java.util.Locale

object Server {
    var SERVER: MinecraftServer? = null

    /**
     * @return The currently active [MinecraftServer] instance.
     */
    fun currentServer(): MinecraftServer? = SERVER


    // World Functions
    fun getWorldPath(serverLevel: ServerLevel): Path =
        getWorldPath(serverLevel.server)

    fun getWorldPath(server: MinecraftServer): Path =
        server.getWorldPath(LevelResource.ROOT)

    // Dimension Functions
    fun getWorldDimensionName(level: Level): String {
        val dimension = level.dimension()
        /*? if <1.21.11 {*/
        return dimension.location().toString()
        /*?} else {*/
        /*return dimension.identifier().toString()
        *//*?}*/
    }
    fun isOverworld(level: Level): Boolean =
        getWorldDimensionName(level)
            .lowercase(Locale.getDefault())
            .endsWith("overworld")
    fun isNether(level: Level): Boolean =
        getWorldDimensionName(level)
            .lowercase(Locale.getDefault())
            .endsWith("nether")
    fun isEnd(level: Level): Boolean =
        getWorldDimensionName(level)
            .lowercase(Locale.getDefault())
            .endsWith("end")
}
