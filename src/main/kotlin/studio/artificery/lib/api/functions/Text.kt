/*
 * Copyright (C) 2026 Artificery Studio
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package studio.artificery.lib.api.functions

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent

/**
 * A utility object for [Component] texts & styling
 */
@Suppress("unused")
object Text {
    fun MutableComponent.red() = this.withStyle(ChatFormatting.RED)
    fun red(text: String) = Component.translatable(text).red()
    fun red(text: Component) = text.copy().red()

    fun MutableComponent.green() = this.withStyle(ChatFormatting.GREEN)
    fun green(text: String) = Component.translatable(text).green()
    fun green(text: Component) = text.copy().green()

    fun MutableComponent.gray() = this.withStyle(ChatFormatting.GRAY)
    fun gray(text: String) = Component.translatable(text).gray()
    fun gray(text: Component) = text.copy().gray()

    fun MutableComponent.aqua() = this.withStyle(ChatFormatting.AQUA)
    fun aqua(text: String) = Component.translatable(text).aqua()
    fun aqua(text: Component) = text.copy().aqua()

    fun MutableComponent.gold() = this.withStyle(ChatFormatting.GOLD)
    fun gold(text: String) = Component.translatable(text).gold()
    fun gold(text: Component) = text.copy().gold()

    fun MutableComponent.yellow() = this.withStyle(ChatFormatting.YELLOW)
    fun yellow(text: String) = Component.translatable(text).yellow()
    fun yellow(text: Component) = text.copy().yellow()

    fun MutableComponent.blue() = this.withStyle(ChatFormatting.BLUE)
    fun blue(text: String) = Component.translatable(text).blue()
    fun blue(text: Component) = text.copy().blue()

    fun MutableComponent.lightPurple() = this.withStyle(ChatFormatting.LIGHT_PURPLE)
    fun lightPurple(text: String) = Component.translatable(text).lightPurple()
    fun lightPurple(text: Component) = text.copy().lightPurple()

    fun MutableComponent.white() = this.withStyle(ChatFormatting.WHITE)
    fun white(text: String) = Component.translatable(text).white()
    fun white(text: Component) = text.copy().white()

    fun MutableComponent.black() = this.withStyle(ChatFormatting.BLACK)
    fun black(text: String) = Component.translatable(text).black()
    fun black(text: Component) = text.copy().black()

    fun MutableComponent.darkRed() = this.withStyle(ChatFormatting.DARK_RED)
    fun darkRed(text: String) = Component.translatable(text).darkRed()
    fun darkRed(text: Component) = text.copy().darkRed()

    fun MutableComponent.darkGreen() = this.withStyle(ChatFormatting.DARK_GREEN)
    fun darkGreen(text: String) = Component.translatable(text).darkGreen()
    fun darkGreen(text: Component) = text.copy().darkGreen()

    fun MutableComponent.darkGray() = this.withStyle(ChatFormatting.DARK_GRAY)
    fun darkGray(text: String) = Component.translatable(text).darkGray()
    fun darkGray(text: Component) = text.copy().darkGray()

    fun MutableComponent.darkAqua() = this.withStyle(ChatFormatting.DARK_AQUA)
    fun darkAqua(text: String) = Component.translatable(text).darkAqua()
    fun darkAqua(text: Component) = text.copy().darkAqua()

    fun MutableComponent.darkBlue() = this.withStyle(ChatFormatting.DARK_BLUE)
    fun darkBlue(text: String) = Component.translatable(text).darkBlue()
    fun darkBlue(text: Component) = text.copy().darkBlue()

    fun MutableComponent.darkPurple() = this.withStyle(ChatFormatting.DARK_PURPLE)
    fun darkPurple(text: String) = Component.translatable(text).darkPurple()
    fun darkPurple(text: Component) = text.copy().darkPurple()

    fun MutableComponent.bold() = this.withStyle(ChatFormatting.BOLD)
    fun bold(text: String) = Component.translatable(text).bold()
    fun bold(text: Component) = text.copy().bold()

    fun MutableComponent.italic() = this.withStyle(ChatFormatting.ITALIC)
    fun italic(text: String) = Component.translatable(text).italic()
    fun italic(text: Component) = text.copy().italic()

    fun MutableComponent.underline() = this.withStyle(ChatFormatting.UNDERLINE)
    fun underline(text: String) = Component.translatable(text).underline()
    fun underline(text: Component) = text.copy().underline()

    fun MutableComponent.strikethrough() = this.withStyle(ChatFormatting.STRIKETHROUGH)
    fun strikethrough(text: String) = Component.translatable(text).strikethrough()
    fun strikethrough(text: Component) = text.copy().strikethrough()

    fun MutableComponent.obfuscated() = this.withStyle(ChatFormatting.OBFUSCATED)
    fun obfuscated(text: String) = Component.translatable(text).obfuscated()
    fun obfuscated(text: Component) = text.copy().obfuscated()

    fun MutableComponent.reset() = this.withStyle(ChatFormatting.RESET)
    fun reset(text: String) = Component.translatable(text).reset()
    fun reset(text: Component) = text.copy().reset()
}
