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
/*import net.neoforged.fml.loading.FMLPaths
*//*?}*/

import java.nio.file.Path

object Path {
    fun getConfigDir(): Path {
        /*? if fabric {*/
        return FabricLoader.getInstance().configDir
        /*?} elif neoforge {*/
        /*return FMLPaths.CONFIGDIR.get()
        *//*?}*/
    }
}
