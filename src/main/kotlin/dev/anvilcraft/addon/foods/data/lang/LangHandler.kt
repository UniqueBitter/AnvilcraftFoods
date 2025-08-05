package dev.anvilcraft.addon.foods.data.lang

import com.tterrag.registrate.providers.RegistrateLangProvider

class LangHandler {
    companion object {
        /**
         * 语言文件初始化
         *
         * @param provider 提供器
         */
        fun init(provider: RegistrateLangProvider) {
            ConfigScreenLang.init(provider)
        }
    }
}