package dev.anvilcraft.addon.foods.init

import com.tterrag.registrate.providers.RegistrateRecipeProvider
import com.tterrag.registrate.util.entry.ItemEntry
import dev.anvilcraft.addon.foods.AnvilCraftFoods.Companion.REGISTRATE
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items

class AddonItems {


    @Suppress("NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
    companion object {

        init {
            REGISTRATE.defaultCreativeTab(AddonItemGroups.ADDON_ITEMS.key)
        }

        val DUMPLING: ItemEntry<Item> = REGISTRATE
            .item("dumpling") {
                Item(
                    it.food(
                        FoodProperties.Builder()
                            .nutrition(6)
                            .build()
                    )
                )
            }
            .register()


        val TOOL: ItemEntry<Item> = REGISTRATE
            .item("tool") { Item(it) }
            .register()



        /**
         * 注册函数：供主类调用，用于触发物品注册
         * 目前是空的，因为物品注册是通过上面的静态初始化完成的
         *
         * 注意：由于Kotlin的特性，当这个companion object被首次访问时，
         * 上面定义的EXAMPLE_ITEM会自动被注册到游戏中
         */
        fun register() {
            // 这个函数目前是空的，但它的存在很重要：
            // 1. 当主类调用这个函数时，会触发companion object的加载
            // 2. companion object加载时会执行上面的物品注册代码
            // 3. 这确保了所有物品都被正确注册到游戏中

            // 如果将来需要额外的注册逻辑，可以在这里添加
        }
    }
}