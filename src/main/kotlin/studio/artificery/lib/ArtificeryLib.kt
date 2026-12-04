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

/*? if fabric {*/
import net.fabricmc.api.ModInitializer
import net.fabricmc.loader.api.FabricLoader
/*?} elif neoforge {*/
/*import net.neoforged.fml.common.Mod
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
        initialize()
    }
    /*?} elif neoforge{*/
    /*init {
        initialize()
    }
    *//*?}*/
}
