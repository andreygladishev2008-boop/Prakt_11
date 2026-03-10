enum class DaysOfWeek(val ruName: String) {
    MONDAY("Понедельник") {
        override fun getNextDay() = TUESDAY
        override fun getPrevDay() = SUNDAY
        override fun getDayNumber() = 1
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    },
    TUESDAY("Вторник") {
        override fun getNextDay() = WEDNESDAY
        override fun getPrevDay() = MONDAY
        override fun getDayNumber() = 2
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    },
    WEDNESDAY("Среда") {
        override fun getNextDay() = THURSDAY
        override fun getPrevDay() = TUESDAY
        override fun getDayNumber() = 3
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    },
    THURSDAY("Четверг") {
        override fun getNextDay() = FRIDAY
        override fun getPrevDay() = WEDNESDAY
        override fun getDayNumber() = 4
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    },
    FRIDAY("Пятница") {
        override fun getNextDay() = SATURDAY
        override fun getPrevDay() = THURSDAY
        override fun getDayNumber() = 5
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    },
    SATURDAY("Суббота") {
        override fun getNextDay() = SUNDAY
        override fun getPrevDay() = FRIDAY
        override fun getDayNumber() = 6
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    },
    SUNDAY("Воскресенье") {
        override fun getNextDay() = MONDAY
        override fun getPrevDay() = SATURDAY
        override fun getDayNumber() = 7
        override fun getType() = if (isWeekend()) "Выходной" else "Рабочий"
    };
    abstract fun getNextDay(): DaysOfWeek
    abstract fun getPrevDay(): DaysOfWeek
    abstract fun getDayNumber(): Int
    abstract fun getType(): String
    fun isWeekend(): Boolean {
        return this == SATURDAY || this == SUNDAY
    }
}