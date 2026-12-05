/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api

import studio.artificery.lib.api.config.ArtificeryConfig

/**
 * Extended [ArtificeryMod] that enforces a mod config to be used.
 */
abstract class ArtificeryModExt<T : Any>(
    modId: String,
    private val configFile: () -> ArtificeryConfig<T>
) : ArtificeryMod(modId) {
    lateinit var config: T
        private set

    fun reloadConfig(): T {
        config = configFile().load()
        return config
    }

    fun saveConfig(): T =
        configFile().save(config)

    final override fun initialize() {
        reloadConfig()
        onInitialize()
    }

    protected abstract fun onInitialize()
}
