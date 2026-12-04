/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib

import studio.artificery.lib.api.ArtificeryMod
import studio.artificery.lib.utils.CompatUtils.getModVersion
import studio.artificery.lib.utils.ServerUtils

/*? if fabric {*/
import net.fabricmc.api.ModInitializer
import net.fabricmc.loader.api.FabricLoader
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
/*?} elif neoforge {*/
/*import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.common.NeoForge
import net.neoforged.neoforge.event.server.ServerStartingEvent
import net.neoforged.neoforge.event.server.ServerStoppedEvent
*//*?}*/

const val MOD_ID = "artificerylib"

/*? if neoforge {*/
/*@Mod(MOD_ID)
*//*?}*/
class ArtificeryLib : ArtificeryMod(MOD_ID)/*? if fabric {*/, ModInitializer /*?}*/ {
    override fun initialize() {
        logger.info("The Artificery Library v${getModVersion(MOD_ID)} has been initialized - Happy crafting!")
    }

    /*? if fabric{*/
    override fun onInitialize() {
        ServerLifecycleEvents.SERVER_STARTING.register { server -> ServerUtils.SERVER = server }
        ServerLifecycleEvents.SERVER_STOPPED.register { _ -> ServerUtils.SERVER = null }

        initialize()
    }
    /*?} elif neoforge{*/
    /*init {
        NeoForge.EVENT_BUS.addListener { event: ServerStartingEvent -> ServerUtils.SERVER = event.server }
        NeoForge.EVENT_BUS.addListener { _: ServerStoppedEvent -> ServerUtils.SERVER = null }

        initialize()
    }
    *//*?}*/
}
