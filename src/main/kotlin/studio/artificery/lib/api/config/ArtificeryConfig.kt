/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.config

import com.google.gson.GsonBuilder
import org.apache.logging.log4j.Logger
import studio.artificery.lib.api.functions.Path.getConfigDir
import java.nio.file.Files
import java.nio.file.Path

/**
 * A generic config class for Artificery mods.
 */
abstract class ArtificeryConfig<T : Any>(
    private val type: Class<T>,
    private val modId: String,
    private val defaults: () -> T,
    protected val logger: Logger,
    private val fileName: String = "config.json"
) {
    companion object {
        private val gson = GsonBuilder()
            .setPrettyPrinting()
            .create()
    }

    // <minecraft>/config/<modId>/<fileName>
    private fun path(): Path =
        getConfigDir()
            .resolve(modId)
            .resolve(fileName)

    protected open fun validate(config: T): T = config

    fun load(): T {
        return try {
            val file = path().toFile()

            if (!file.exists())
                return save(defaults(), overwrite = false)

            val config = gson.fromJson(file.readText(), type)

            if (config == null) {
                logger.warn("Config file is empty or invalid, using defaults.")
                return defaults()
            }

            validate(config)
        } catch (e: Exception) {
            logger.error("Failed to load config, using defaults.", e)
            defaults()
        }
    }

    fun save(config: T, overwrite: Boolean = true): T {
        try {
            val path = path()

            Files.createDirectories(path.parent)

            val file = path.toFile()

            if (overwrite || !file.exists())
                file.writeText(gson.toJson(config))

        } catch (e: Exception) {
            logger.error("Failed to save config.", e)
        }

        return config
    }
}
