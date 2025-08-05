package dev.anvilcraft.addon.foods.data

import com.tterrag.registrate.providers.ProviderType
import com.tterrag.registrate.providers.RegistrateLangProvider
import com.tterrag.registrate.util.nullness.NonNullConsumer
import dev.anvilcraft.addon.foods.AnvilCraftFoods
import dev.anvilcraft.addon.foods.data.lang.LangHandler
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.data.event.GatherDataEvent

@EventBusSubscriber(modid = AnvilCraftFoods.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
class ModDatagen {
    companion object {
        @SubscribeEvent
        @JvmStatic
        fun gatherData(event: GatherDataEvent) {
        }

        /**
         * 初始化生成器
         */
        fun init() {
            AnvilCraftFoods.REGISTRATE.addDataGenerator(
                ProviderType.LANG,
                NonNullConsumer { provider: RegistrateLangProvider ->
                    LangHandler.init(provider)
                }
            )
        }
    }
}