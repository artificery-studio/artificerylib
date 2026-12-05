/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.functions

/*? if fabric {*/
import net.fabricmc.loader.api.FabricLoader
/*?} elif neoforge {*/
/*import net.neoforged.fml.ModList
*//*?}*/

object Compat {
    /**
     * Checks if a mod by ID is loaded.
     * @return `true`/`false`
     * @sample isLoaded
     */
    fun isLoaded(modId: String): Boolean {
        /*? if fabric {*/
        return FabricLoader.getInstance().isModLoaded(modId)
        /*?} else if neoforge {*/
        /*return ModList.get().isLoaded(modId)
        *//*?}*/
    }

    /**
     * Runs the given action if the specified mod is loaded.
     * Optionally, runs another action if the mod is not loaded.
     *
     * @param modId The ID of the mod to check
     * @param action The action to run if the mod is loaded
     * @param otherwise The action to run if the mod is not loaded (optional)
     */
    fun runIfLoaded(
        modId: String,
        action: () -> Unit, otherwise: (() -> Unit)? = null
    ) {
        if (isLoaded(modId)) {
            action()
        } else {
            otherwise?.invoke()
        }
    }

    /**
     * Attempts to get the version of a mod by its ID.
     * @return The version string, or `null` if the mod is not loaded
     */
    fun getModVersion(modId: String): String? {
        /*? if fabric {*/
        return FabricLoader.getInstance().getModContainer(modId).map { it.metadata.version.toString() }.orElse(null)
        /*?} else if neoforge {*/
        /*return ModList.get().getModContainerById(modId).map { it.modInfo.version.toString() }.orElse(null)
        *//*?}*/
    }
}
