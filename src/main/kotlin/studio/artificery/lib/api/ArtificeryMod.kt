/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api

//? if <1.21.11 {
import net.minecraft.resources.ResourceLocation as Identifier
//?} else {
/*import net.minecraft.resources.Identifier
*///?}

import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger

/**
 * A `common` Mod Class.
 *
 * Enforces an instantiation of a [logger] & [modId].
 * Use [ArtificeryModExt] to enforce a config file to be used.
 */
abstract class ArtificeryMod(protected val modId: String) {
    protected val logger: Logger by lazy {
        LogManager.getLogger(modId)
    }

    abstract fun initialize()

    companion object {
        /**
         * [Identifier] of the given namespace and path.
         */
        fun Identifier.of(namespace: String, path: String): Identifier =
            Identifier.fromNamespaceAndPath(namespace, path)
    }
}
