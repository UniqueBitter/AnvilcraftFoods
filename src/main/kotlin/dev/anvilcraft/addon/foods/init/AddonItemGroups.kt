// 包声明：定义这个文件属于物品组初始化包
package dev.anvilcraft.addon.foods.init

// 导入需要的类和工具
import dev.anvilcraft.addon.foods.AnvilCraftFoods           // 主模组类
import dev.dubhe.anvilcraft.init.ModItemGroups              // AnvilCraft主模组的物品组
import net.minecraft.core.registries.Registries             // Minecraft的注册表
import net.minecraft.world.item.CreativeModeTab             // 创造模式标签页
import net.minecraft.world.item.CreativeModeTab.ItemDisplayParameters // 物品显示参数
import net.neoforged.bus.api.IEventBus                      // NeoForged事件总线
import net.neoforged.neoforge.registries.DeferredHolder     // 延迟持有者
import net.neoforged.neoforge.registries.DeferredRegister   // 延迟注册器
import java.util.function.Supplier                          // Java供应商接口

/**
 * 物品组注册类
 * 负责创建和注册创造模式中的物品分类标签页
 *
 * 什么是物品组？
 * 就是创造模式背包中的那些分类标签，比如"建筑方块"、"装饰性方块"等
 */
class AddonItemGroups {
    companion object {

        /**
         * 延迟注册器：用于注册创造模式标签页
         *
         * 为什么叫"延迟"？
         * 因为注册不是立即发生的，而是在合适的时机（游戏初始化时）才执行
         */
        val DEFERRED_REGISTER: DeferredRegister<CreativeModeTab?> = DeferredRegister.create<CreativeModeTab>(
            Registries.CREATIVE_MODE_TAB,  // 指定注册到创造模式标签页注册表中
            AnvilCraftFoods.MOD_ID         // 使用模组ID作为命名空间
        )

        /**
         * 模组物品标签页：定义一个新的创造模式标签页
         *
         * DeferredHolder：延迟持有者，持有将来会被注册的对象
         */
        val ADDON_ITEMS: DeferredHolder<CreativeModeTab?, CreativeModeTab?> =
            DEFERRED_REGISTER.register<CreativeModeTab?>(
                "addon_items",  // 标签页的注册名称
                Supplier {      // Supplier：提供创建标签页的逻辑

                    // 使用构建器模式创建创造模式标签页
                    CreativeModeTab.builder()

                        // 设置标签页图标：使用示例物品作为图标
                        .icon {
                            AddonItems.DUMPLING.asStack()  // 将物品转换为物品堆叠
                        }

                        // 设置标签页中要显示的物品
                        // 目前是空的lambda，意味着不额外添加物品
                        // 物品会通过注册时的默认标签页设置自动添加
                        .displayItems { _: ItemDisplayParameters, _: CreativeModeTab.Output ->
                            // 这里可以手动添加要在标签页中显示的物品
                            // 目前为空，依赖自动添加
                        }

                        // 设置标签页的显示名称
                        .title(
                            AnvilCraftFoods.REGISTRATE.addLang(
                                "itemGroup",                           // 语言键的类型
                                AnvilCraftFoods.of("addon_items"),    // 资源位置
                                "AnvilCraft: Foods"                   // 英文显示名称
                            )
                        )

                        // 设置标签页的位置：放在AnvilCraft主模组的建筑方块标签页之前
                        .withTabsBefore(ModItemGroups.ANVILCRAFT_BUILD_BLOCK.id)

                        // 构建并返回创造模式标签页
                        .build()
                }
            )

        /**
         * 注册函数：将延迟注册器注册到事件总线上
         *
         * @param modEventBus 模组事件总线，用于处理模组相关事件
         */
        fun register(modEventBus: IEventBus) {
            // 将延迟注册器注册到事件总线
            // 当游戏初始化到合适阶段时，注册器会自动执行注册逻辑
            DEFERRED_REGISTER.register(modEventBus)
        }
    }
}