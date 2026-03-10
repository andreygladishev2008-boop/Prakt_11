enum class ColorType {
    RED {
        override fun colorName() = "Красный"
        override val rgb = "0xFF0000"
        override fun getComplementary() = GREEN
        override fun isWarm() = true
        override fun getBrightness() = "Темный"
        override fun getHexWithoutPrefix() = "FF0000"
    },
    BLUE {
        override fun colorName() = "Синий"
        override val rgb = "0x0000FF"
        override fun getComplementary() = YELLOW
        override fun isWarm() = false
        override fun getBrightness() = "Темный"
        override fun getHexWithoutPrefix() = "0000FF"
    },
    GREEN {
        override fun colorName() = "Зелёный"
        override val rgb = "0x00FF00"
        override fun getComplementary() = RED
        override fun isWarm() = false
        override fun getBrightness() = "Яркий"
        override fun getHexWithoutPrefix() = "00FF00"
    },
    YELLOW {
        override fun colorName() = "Жёлтый"
        override val rgb = "0xFFFF00"
        override fun getComplementary() = BLUE
        override fun isWarm() = true
        override fun getBrightness() = "Яркий"
        override fun getHexWithoutPrefix() = "FFFF00"
    },
    PURPLE {
        override fun colorName() = "Фиолетовый"
        override val rgb = "0x800080"
        override fun getComplementary() = YELLOW
        override fun isWarm() = false
        override fun getBrightness() = "Темный"
        override fun getHexWithoutPrefix() = "800080"
    },
    CYAN {
        override fun colorName() = "Голубой"
        override val rgb = "0x00FFFF"
        override fun getComplementary() = RED
        override fun isWarm() = false
        override fun getBrightness() = "Яркий"
        override fun getHexWithoutPrefix() = "00FFFF"
    };
    abstract fun colorName(): String
    abstract val rgb: String
    abstract fun getComplementary(): ColorType
    abstract fun isWarm(): Boolean
    abstract fun getBrightness(): String
    abstract fun getHexWithoutPrefix(): String
}