package dev.anvilcraft.addon.foods

import com.mojang.logging.LogUtils
import com.tterrag.registrate.Registrate
import dev.anvilcraft.addon.foods.data.ModDatagen
import dev.anvilcraft.addon.foods.init.AddonBlocks
import dev.anvilcraft.addon.foods.init.AddonItemGroups
import dev.anvilcraft.addon.foods.init.AddonItems
import me.shedaniel.autoconfig.AutoConfig
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer
import net.minecraft.resources.ResourceLocation
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import org.jetbrains.annotations.NotNull
import org.slf4j.Logger

@Mod(AnvilCraftFoods.MOD_ID)
class AnvilCraftFoods(
    modEventBus: IEventBus, modContainer: ModContainer
) {
    companion object {
        const val MOD_ID: String = "anvilcraft_foods"

        val LOGGER: Logger = LogUtils.getLogger()

        val config: AddonConfig = AutoConfig.register(AddonConfig::class.java) { v1, v2 ->
            JanksonConfigSerializer(v1, v2)  // 使用Jankson作为JSON序列化器
        }.getConfig()

        val REGISTRATE: Registrate = Registrate.create(MOD_ID)

        @NotNull
        fun of(path: String): ResourceLocation {
            return ResourceLocation.fromNamespaceAndPath(MOD_ID, path)
        }
    }


    init {
        AddonItemGroups.register(modEventBus)
        AddonBlocks.register()
        AddonItems.register()
        ModDatagen.init()
    }
}