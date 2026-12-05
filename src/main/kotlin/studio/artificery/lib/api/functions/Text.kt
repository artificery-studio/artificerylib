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
    fun MutableComponent.red(): MutableComponent = this.withStyle(ChatFormatting.RED)
    fun red(text: String) = Component.literal(text).red()
    fun red(text: String, vararg args: Any) = Component.translatable(text, *args).red()
    fun red(text: Component) = text.copy().red()

    fun MutableComponent.green(): MutableComponent = this.withStyle(ChatFormatting.GREEN)
    fun green(text: String) = Component.literal(text).green()
    fun green(text: String, vararg args: Any) = Component.translatable(text, *args).green()
    fun green(text: Component) = text.copy().green()

    fun MutableComponent.gray(): MutableComponent = this.withStyle(ChatFormatting.GRAY)
    fun gray(text: String) = Component.literal(text).gray()
    fun gray(text: String, vararg args: Any) = Component.translatable(text, *args).gray()
    fun gray(text: Component) = text.copy().gray()

    fun MutableComponent.aqua(): MutableComponent = this.withStyle(ChatFormatting.AQUA)
    fun aqua(text: String) = Component.literal(text).aqua()
    fun aqua(text: String, vararg args: Any) = Component.translatable(text, *args).aqua()
    fun aqua(text: Component) = text.copy().aqua()

    fun MutableComponent.gold(): MutableComponent = this.withStyle(ChatFormatting.GOLD)
    fun gold(text: String) = Component.literal(text).gold()
    fun gold(text: String, vararg args: Any) = Component.translatable(text, *args).gold()
    fun gold(text: Component) = text.copy().gold()

    fun MutableComponent.yellow(): MutableComponent = this.withStyle(ChatFormatting.YELLOW)
    fun yellow(text: String) = Component.literal(text).yellow()
    fun yellow(text: String, vararg args: Any) = Component.translatable(text, *args).yellow()
    fun yellow(text: Component) = text.copy().yellow()

    fun MutableComponent.blue(): MutableComponent = this.withStyle(ChatFormatting.BLUE)
    fun blue(text: String) = Component.literal(text).blue()
    fun blue(text: String, vararg args: Any) = Component.translatable(text, *args).blue()
    fun blue(text: Component) = text.copy().blue()

    fun MutableComponent.lightPurple(): MutableComponent = this.withStyle(ChatFormatting.LIGHT_PURPLE)
    fun lightPurple(text: String) = Component.literal(text).lightPurple()
    fun lightPurple(text: String, vararg args: Any) = Component.translatable(text, *args).lightPurple()
    fun lightPurple(text: Component) = text.copy().lightPurple()

    fun MutableComponent.white(): MutableComponent = this.withStyle(ChatFormatting.WHITE)
    fun white(text: String) = Component.literal(text).white()
    fun white(text: String, vararg args: Any) = Component.translatable(text, *args).white()
    fun white(text: Component) = text.copy().white()

    fun MutableComponent.black(): MutableComponent = this.withStyle(ChatFormatting.BLACK)
    fun black(text: String) = Component.literal(text).black()
    fun black(text: String, vararg args: Any) = Component.translatable(text, *args).black()
    fun black(text: Component) = text.copy().black()

    fun MutableComponent.darkRed(): MutableComponent = this.withStyle(ChatFormatting.DARK_RED)
    fun darkRed(text: String) = Component.literal(text).darkRed()
    fun darkRed(text: String, vararg args: Any) = Component.translatable(text, *args).darkRed()
    fun darkRed(text: Component) = text.copy().darkRed()

    fun MutableComponent.darkGreen(): MutableComponent = this.withStyle(ChatFormatting.DARK_GREEN)
    fun darkGreen(text: String) = Component.literal(text).darkGreen()
    fun darkGreen(text: String, vararg args: Any) = Component.translatable(text, *args).darkGreen()
    fun darkGreen(text: Component) = text.copy().darkGreen()

    fun MutableComponent.darkGray(): MutableComponent = this.withStyle(ChatFormatting.DARK_GRAY)
    fun darkGray(text: String) = Component.literal(text).darkGray()
    fun darkGray(text: String, vararg args: Any) = Component.translatable(text, *args).darkGray()
    fun darkGray(text: Component) = text.copy().darkGray()

    fun MutableComponent.darkAqua(): MutableComponent = this.withStyle(ChatFormatting.DARK_AQUA)
    fun darkAqua(text: String) = Component.literal(text).darkAqua()
    fun darkAqua(text: String, vararg args: Any) = Component.translatable(text, *args).darkAqua()
    fun darkAqua(text: Component) = text.copy().darkAqua()

    fun MutableComponent.darkBlue(): MutableComponent = this.withStyle(ChatFormatting.DARK_BLUE)
    fun darkBlue(text: String) = Component.literal(text).darkBlue()
    fun darkBlue(text: String, vararg args: Any) = Component.translatable(text, *args).darkBlue()
    fun darkBlue(text: Component) = text.copy().darkBlue()

    fun MutableComponent.darkPurple(): MutableComponent = this.withStyle(ChatFormatting.DARK_PURPLE)
    fun darkPurple(text: String) = Component.literal(text).darkPurple()
    fun darkPurple(text: String, vararg args: Any) = Component.translatable(text, *args).darkPurple()
    fun darkPurple(text: Component) = text.copy().darkPurple()

    fun MutableComponent.bold(): MutableComponent = this.withStyle(ChatFormatting.BOLD)
    fun bold(text: String) = Component.literal(text).bold()
    fun bold(text: String, vararg args: Any) = Component.translatable(text, *args).bold()
    fun bold(text: Component) = text.copy().bold()

    fun MutableComponent.italic(): MutableComponent = this.withStyle(ChatFormatting.ITALIC)
    fun italic(text: String) = Component.literal(text).italic()
    fun italic(text: String, vararg args: Any) = Component.translatable(text, *args).italic()
    fun italic(text: Component) = text.copy().italic()

    fun MutableComponent.underline(): MutableComponent = this.withStyle(ChatFormatting.UNDERLINE)
    fun underline(text: String) = Component.literal(text).underline()
    fun underline(text: String, vararg args: Any) = Component.translatable(text, *args).underline()
    fun underline(text: Component) = text.copy().underline()

    fun MutableComponent.strikethrough(): MutableComponent = this.withStyle(ChatFormatting.STRIKETHROUGH)
    fun strikethrough(text: String) = Component.literal(text).strikethrough()
    fun strikethrough(text: String, vararg args: Any) = Component.translatable(text, *args).strikethrough()
    fun strikethrough(text: Component) = text.copy().strikethrough()

    fun MutableComponent.obfuscated(): MutableComponent = this.withStyle(ChatFormatting.OBFUSCATED)
    fun obfuscated(text: String) = Component.literal(text).obfuscated()
    fun obfuscated(text: String, vararg args: Any) = Component.translatable(text, *args).obfuscated()
    fun obfuscated(text: Component) = text.copy().obfuscated()

    fun MutableComponent.reset(): MutableComponent = this.withStyle(ChatFormatting.RESET)
    fun reset(text: String) = Component.literal(text).reset()
    fun reset(text: String, vararg args: Any) = Component.translatable(text, *args).reset()
    fun reset(text: Component) = text.copy().reset()
}
