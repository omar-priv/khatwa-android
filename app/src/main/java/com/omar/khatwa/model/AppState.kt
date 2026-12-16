package com.omar.khatwa.model

import java.util.LinkedHashSet

data class AppState(
    var goalId: String = "move",
    var draftGoalId: String = "move",
    var screen: String = "home",
    val doneByGoal: Map<String, MutableSet<String>> = mapOf(
        "move" to linkedSetOf("walk", "stretch", "water").toMutableSet(),
        "sleep" to linkedSetOf(),
        "water" to linkedSetOf(),
        "calm" to linkedSetOf()
    )
) {
    val currentGoal: Goal get() = Goals.byId(goalId)
    val currentDone: MutableSet<String> get() = doneByGoal[goalId] ?: linkedSetOf().toMutableSet()
    val currentDoneCount: Int get() = currentDone.size
    val allDone: Boolean get() = currentDone.size == currentGoal.habits.size
    val leadingDone: Int get() {
        var n = 0
        for (h in currentGoal.habits) {
            if (currentDone.contains(h.id)) n++ else break
        }
        return n
    }
}

private fun linkedSetOf(vararg elements: String): LinkedHashSet<String> =
    LinkedHashSet<String>().apply { addAll(elements) }
