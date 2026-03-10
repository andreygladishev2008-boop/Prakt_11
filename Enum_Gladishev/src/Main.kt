fun main() {
    println("ДНИ НЕДЕЛИ:")
    DaysOfWeek.values().forEach { day ->
        println("${day.ruName}:")
        println("  Номер дня: ${day.getDayNumber()}")
        println("  Тип: ${day.getType()}")
        println("  Следующий: ${day.getNextDay().ruName}")
        println("  Предыдущий: ${day.getPrevDay().ruName}")
        println()
    }
    println("\nЦВЕТА:")
    ColorType.values().forEach { color ->
        println("${color.colorName()}:")
        println("  RGB: ${color.rgb}")
        println("  HEX без префикса: ${color.getHexWithoutPrefix()}")
        println("  Дополнительный цвет: ${color.getComplementary().colorName()}")
        println("  Теплый: ${color.isWarm()}")
        println("  Яркость: ${color.getBrightness()}")
        println()
    }
    println("\nСТАТУСЫ:")
    ActivityStatus.values().forEach { status ->
        println("${status.description}:")
        println("  Категория: ${status.getCategory()}")
        println("  Тратит энергии: ${status.getEnergyCost()}")
        println("  Активный: ${status.isActive()}")
        println("  Рекомендуется часов: ${status.getRecommendedHours()}")
        println()
    }
}