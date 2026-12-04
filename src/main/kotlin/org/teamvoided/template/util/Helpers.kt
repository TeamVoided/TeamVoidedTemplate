@file:Suppress("unused")

package org.teamvoided.template.util

import net.minecraft.core.Holder
import net.minecraft.core.Registry
import org.teamvoided.template.Template.MODID
import org.teamvoided.voidlib.util.isDev
import org.teamvoided.voidlib.util.listElements

fun <T : Any> isModHolder(holder: Holder<T>) = holder.`is` { it.location().namespace == MODID }

// .holders() -> .listElements()
fun <T : Any> getModHolders(registry: Registry<T>): List<Holder.Reference<T>> = registry.listElements()
    .filter(::isModHolder)
    .toList()

fun <T : Any> getModEntries(registry: Registry<T>): List<T> = registry.listElements()
    .filter(::isModHolder)
    .map(Holder<T>::value)
    .toList()

var x = isDev()
/*
// User Voidlib
fun isDev() = FabricLoader.getInstance().isDevelopmentEnvironment

fun <V : Any, T : V> Registry<V>.register(id: ResourceLocation, entry: T): T = Registry.register(this, id, entry)
fun <V : Any, T : V> Registry<T>.registerHolder(id: ResourceLocation, entry: T): Holder.Reference<T> =
    Registry.registerForHolder(this, id, entry)

fun <T : Any, R : Registry<T>> ResourceKey<R>.tag(id: ResourceLocation): TagKey<T> = TagKey.create(this, id)
fun <T : Any, R : Registry<T>> ResourceKey<R>.key(id: ResourceLocation): ResourceKey<T> = ResourceKey.create(this, id)
*/
