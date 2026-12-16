package com.omar.khatwa.model

data class Habit(
    val id: String,
    val title: String,
    val meta: String,
    val planMeta: String,
    val icon: String,
    val tone: String,
    val freq: String,
    val daily: Boolean,
    val pct: Int
)

data class Goal(
    val id: String,
    val title: String,
    val sub: String,
    val icon: String,
    val tone: String,
    val planTitle: String,
    val minutes: String,
    val habits: List<Habit>
)

object Goals {
    private val walk = Habit("walk", "امشِ ٢٠ دقيقة", "بعد الغداء · ٢٠ دقيقة", "س · ح · ن · ث · ر", "walk", "orange", "٥ أيام", false, 91)
    private val stretch = Habit("stretch", "تمدّد ٥ دقائق", "عند الاستيقاظ · ٥ دقائق", "يوميًا", "stretch", "lime", "يوميًا", true, 82)
    private val water = Habit("water", "اشرب ٨ أكواب", "طوال اليوم · ٨ أكواب", "يوميًا", "drop", "sky", "يوميًا", true, 75)
    private val sleepEarly = Habit("sleep", "نَم قبل ١١", "قبل النوم · ٧–٨ ساعات", "س · ح · ن · ث · ر · خ", "moon", "neutral", "٦ أيام", false, 68)

    private val noCaffeine = Habit("no-caffeine", "لا كافيين بعد ٤ م", "بعد الغداء · حتى ٤ مساءً", "س · ح · ن · ث · ر · خ", "cup", "orange", "٦ أيام", false, 74)
    private val windDown = Habit("wind-down", "اقرأ ١٠ دقائق", "قبل النوم · ١٠ دقائق", "يوميًا", "book", "lime", "يوميًا", true, 80)
    private val screensOff = Habit("screens-off", "أطفئ الشاشات ١٠:٣٠", "قبل النوم · ٣٠ دقيقة", "يوميًا", "phone-off", "neutral", "يوميًا", true, 66)
    private val sleepEarly2 = Habit("sleep-early", "نَم قبل ١١", "قبل النوم · ٧–٨ ساعات", "س · ح · ن · ث · ر", "moon", "sky", "٥ أيام", false, 62)

    private val morning = Habit("morning", "كوب ماء عند الاستيقاظ", "صباحًا · كوب واحد", "يوميًا", "drop", "sky", "يوميًا", true, 88)
    private val withMeals = Habit("with-meals", "زجاجة مع كل وجبة", "مع الوجبات · ٣ مرات", "يوميًا", "bottle", "lime", "يوميًا", true, 79)
    private val beforeNoon = Habit("before-noon", "٣ أكواب قبل الغداء", "قبل الغداء · ٣ أكواب", "س · ح · ن · ث · ر", "cup", "orange", "٥ أيام", false, 70)
    private val evening = Habit("evening", "كوب قبل النوم", "مساءً · كوب واحد", "يوميًا", "drop", "neutral", "يوميًا", true, 64)

    private val breathe = Habit("breathe", "تنفّس ٣ دقائق", "في أي وقت · ٣ دقائق", "يوميًا", "breath", "lime", "يوميًا", true, 86)
    private val walkOut = Habit("walk-out", "امشِ ١٠ دقائق بلا هاتف", "after العمل · ١٠ دقائق", "س · ح · ن · ث · ر", "walk", "orange", "٥ أيام", false, 77)
    private val journal = Habit("journal", "اكتب ٣ أسطر", "before النوم · ٣ أسطر", "يوميًا", "pencil", "sky", "يوميًا", true, 72)
    private val pause = Habit("pause", "١٥ دقيقة بلا هاتف", "after العشاء · ١٥ دقيقة", "س · ح · ن · ث · ر · خ", "phone-off", "neutral", "٦ أيام", false, 63)

    val Move = Goal("move", "أتحرك أكثر", "حركة خفيفة تدخل في يومك", "walk", "orange", "٤ عادات صغيرة تصنع فرقًا", "١٥–٢٠ دقيقة يوميًا", listOf(walk, stretch, water, sleepEarly))
    val Sleep = Goal("sleep", "أنام أفضل", "روتين هادئ يسبق النوم", "moon", "lime", "٤ عادات ترسم نومًا أهدأ", "٢٠–٣٠ دقيقة قبل النوم", listOf(noCaffeine, windDown, screensOff, sleepEarly2))
    val Water = Goal("water", "أشرب ماءً أكثر", "ترطيب بسيط موزّع على اليوم", "drop", "sky", "٤ محطات ماء في يومك", "٦–٨ أكواب يوميًا", listOf(morning, withMeals, beforeNoon, evening))
    val Calm = Goal("calm", "أهدأ يوميًا", "لحظات صغيرة تبعِد التوتر", "breath", "neutral", "٤ وقفات هادئة في يومك", "٢٠–٣٠ دقيقة موزّعة", listOf(breathe, walkOut, journal, pause))

    val All = listOf(Move, Sleep, Water, Calm)

    fun byId(id: String): Goal = All.first { it.id == id }
}
