enum class ActivityStatus(val description: String) {
    SLEEPING("спит") {
        override fun getEnergyCost() = -50
        override fun getCategory() = "Отдых"
        override fun isActive() = false
        override fun getRecommendedHours() = 8
    },
    WALKING("гуляет") {
        override fun getEnergyCost() = 30
        override fun getCategory() = "Активность"
        override fun isActive() = true
        override fun getRecommendedHours() = 1
    },
    WORKING("работает") {
        override fun getEnergyCost() = 100
        override fun getCategory() = "Работа"
        override fun isActive() = true
        override fun getRecommendedHours() = 8
    },
    STUDYING("занимается") {
        override fun getEnergyCost() = 80
        override fun getCategory() = "Обучение"
        override fun isActive() = true
        override fun getRecommendedHours() = 4
    },
    EATING("ест") {
        override fun getEnergyCost() = 10
        override fun getCategory() = "Прием пищи"
        override fun isActive() = false
        override fun getRecommendedHours() = 1
    },
    RELAXING("отдыхает") {
        override fun getEnergyCost() = -20
        override fun getCategory() = "Отдых"
        override fun isActive() = false
        override fun getRecommendedHours() = 2
    },
    SPORTING("тренируется") {
        override fun getEnergyCost() = 150
        override fun getCategory() = "Спорт"
        override fun isActive() = true
        override fun getRecommendedHours() = 1
    };
    abstract fun getEnergyCost(): Int
    abstract fun getCategory(): String
    abstract fun isActive(): Boolean
    abstract fun getRecommendedHours(): Int
}