// 包声明：定义这个配置文件属于哪个包
package dev.anvilcraft.addon.foods

// 导入配置相关的库和注解
import me.shedaniel.autoconfig.ConfigData
import me.shedaniel.autoconfig.annotation.Config
import me.shedaniel.autoconfig.annotation.ConfigEntry
import me.shedaniel.autoconfig.annotation.ConfigEntry.BoundedDiscrete
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment
import net.minecraft.world.item.Item


@Config(name = AnvilCraftFoods.MOD_ID)
class AddonConfig : ConfigData {
    @Comment("是否在通用设置中记录泥土方块信息")
    @ConfigEntry.Gui.Tooltip
    var logDirtBlock: Boolean = false


    @Comment("一个魔法数字")
    @ConfigEntry.Gui.Tooltip
    @BoundedDiscrete(max = 24, min = 2)
    var magicNumber: Int = 2


    @Comment("魔法数字的介绍信息文本")
    @ConfigEntry.Gui.Tooltip
    var magicNumberIntroduction: String = ""


    @Comment("要在通用设置中记录的物品列表")
    @ConfigEntry.Gui.Tooltip
    var items: MutableSet<Item> = mutableSetOf()
}