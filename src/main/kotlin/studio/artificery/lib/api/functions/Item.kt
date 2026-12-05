/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.functions

import net.minecraft.world.item.ItemStack

object Item {
    /**
     * Checks if the [ItemStack] can be increased by the amount specified without exceeding it's maximum stack size
     */
    fun canIncreaseStackBy(stack: ItemStack,by: Int): Boolean {
        return stack.isStackable && stack.count + by <= stack.maxStackSize
    }
}
