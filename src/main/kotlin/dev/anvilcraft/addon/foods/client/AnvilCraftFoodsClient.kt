package dev.anvilcraft.addon.foods.client

import dev.anvilcraft.addon.foods.AddonConfig
import dev.anvilcraft.addon.foods.AnvilCraftFoods
import me.shedaniel.autoconfig.AutoConfig
import net.minecraft.client.gui.screens.Screen
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.client.gui.IConfigScreenFactory

@Mod(value = AnvilCraftFoods.MOD_ID, dist = [Dist.CLIENT])
class AnvilCraftFoodsClient(modBus: IEventBus, container: ModContainer) {
    init {
        container.registerExtensionPoint<IConfigScreenFactory>(
            IConfigScreenFactory::class.java,
            IConfigScreenFactory { _: ModContainer, s: Screen ->
                AutoConfig.getConfigScreen<AddonConfig>(
                    AddonConfig::class.java,
                    s
                ).get()
            }
        )
    }
}