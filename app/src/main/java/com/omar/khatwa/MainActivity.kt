package com.omar.khatwa

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.omar.khatwa.model.AppState
import com.omar.khatwa.model.Goals
import com.omar.khatwa.R

class MainActivity : AppCompatActivity() {

    private lateinit var container: FrameLayout
    private lateinit var bottomNav: BottomNavigationView
    private var state = AppState()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        container = findViewById(R.id.container)
        bottomNav = findViewById(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { setScreen("home"); true }
                R.id.nav_progress -> { setScreen("progress"); true }
                R.id.nav_plan -> { setScreen("plan"); true }
                else -> false
            }
        }

        setScreen("onboarding")
    }

    private fun setScreen(screen: String) {
        state.screen = screen
        when (screen) {
            "onboarding" -> bottomNav.visibility = View.GONE
            else -> bottomNav.visibility = View.VISIBLE
        }
        render()
    }

    private fun render() {
        container.removeAllViews()
        val view = when (state.screen) {
            "onboarding" -> buildOnboarding()
            "home" -> buildHome()
            "plan" -> buildPlan()
            "progress" -> buildProgress()
            "done" -> buildDone()
            else -> buildHome()
        }
        container.addView(view)
    }

    /* ========================================================================
       Onboarding
       ======================================================================== */
    private fun buildOnboarding(): View {
        val root = LayoutInflater.from(this).inflate(R.layout.screen_onboarding, container, false)
        val goalContainer: LinearLayout = root.findViewById(R.id.onboard_goal_list)
        val nextBtn: Button = root.findViewById(R.id.onboard_next)

        val goals = Goals.All
        var selected = state.draftGoalId

        fun refresh() {
            goalContainer.removeAllViews()
            for (g in goals) {
                val sel = selected == g.id
                val chip = LayoutInflater.from(this).inflate(R.layout.item_goal, goalContainer, false)
                chip.setOnClickListener { selected = g.id; refresh() }
                val ico = chip.findViewById<ImageView>(R.id.goal_ico)
                val title = chip.findViewById<TextView>(R.id.goal_title)
                val sub = chip.findViewById<TextView>(R.id.goal_sub)
                val check = chip.findViewById<ImageView>(R.id.goal_check)
                val res = when (g.id) {
                    "move" -> R.drawable.ic_walk; "sleep" -> R.drawable.ic_moon
                    "water" -> R.drawable.ic_drop; else -> R.drawable.ic_breath
                }
                ico.setImageResource(res)
                ico.setColorFilter(if (sel) android.graphics.Color.parseColor("#10261B") else android.graphics.Color.parseColor("#FFFFFF"))
                title.text = g.title
                sub.text = g.sub
                check.visibility = if (sel) View.VISIBLE else View.GONE
                chip.setBackgroundResource(if (sel) R.drawable.bg_goal_selected else R.drawable.bg_goal)
                goalContainer.addView(chip)
            }
            nextBtn.isEnabled = true
        }

        nextBtn.setOnClickListener {
            val remaining = state.doneByGoal.keys - state.goalId
            val newDoneByGoal = state.doneByGoal.toMutableMap().apply {
                this[selected] = mutableSetOf()
                for (k in remaining) this[k] = state.doneByGoal[k] ?: mutableSetOf()
            }
            state = AppState(
                goalId = selected,
                draftGoalId = selected,
                screen = "plan",
                doneByGoal = newDoneByGoal
            )
            setScreen("plan")
        }

        refresh()
        return root
    }

    /* ========================================================================
       Home
       ======================================================================== */
    private fun buildHome(): View {
        val root = LayoutInflater.from(this).inflate(R.layout.screen_home, container, false)
        val goal = state.currentGoal
        val done = state.currentDone
        val count = state.currentDoneCount
        val leading = state.leadingDone

        root.findViewById<TextView>(R.id.home_msg).text = when {
            count == 0 -> "ابدأ بخطوة صغيرة."
            count == goal.habits.size -> "أثرٌ كامل اليوم!"
            count == goal.habits.size - 1 -> "بقيت خطوة واحدة فقط."
            count == 1 -> "خطوة أولى، استمر."
            else -> "منتصف الطريق، أحسنت."
        }
        root.findViewById<TextView>(R.id.home_count).text = count.toString()
        root.findViewById<TextView>(R.id.home_status).text = "$count من ${goal.habits.size} مكتملة"

        val trace: com.omar.khatwa.ui.TraceView = root.findViewById(R.id.home_trace)
        trace.setProgress(leading, goal.habits.size)

        val habitContainer: LinearLayout = root.findViewById(R.id.home_habits)
        habitContainer.removeAllViews()
        for (h in goal.habits) {
            val isDone = done.contains(h.id)
            val row = LayoutInflater.from(this).inflate(R.layout.item_habit, habitContainer, false)
            row.setOnClickListener {
                val next = done.toMutableSet()
                if (next.contains(h.id)) next.remove(h.id) else next.add(h.id)
                state = AppState(
                    goalId = state.goalId,
                    draftGoalId = state.draftGoalId,
                    screen = state.screen,
                    doneByGoal = state.doneByGoal.toMutableMap().apply { this[state.goalId] = next }
                )
                render()
            }
            val ico = row.findViewById<ImageView>(R.id.habit_ico)
            val title = row.findViewById<TextView>(R.id.habit_title)
            val meta = row.findViewById<TextView>(R.id.habit_meta)
            val check = row.findViewById<ImageView>(R.id.habit_check)
            val res = when (h.icon) {
                "walk" -> R.drawable.ic_walk; "drop" -> R.drawable.ic_drop
                "stretch" -> R.drawable.ic_stretch; "moon" -> R.drawable.ic_moon
                "breath" -> R.drawable.ic_breath; "book" -> R.drawable.ic_book
                "pencil" -> R.drawable.ic_pencil; "phone-off" -> R.drawable.ic_phone_off
                "cup" -> R.drawable.ic_cup; else -> R.drawable.ic_walk
            }
            ico.setImageResource(res)
            title.text = h.title
            meta.text = h.meta
            check.visibility = if (isDone) View.VISIBLE else View.GONE
            row.setBackgroundResource(if (isDone) R.drawable.bg_habit_done else R.drawable.bg_habit)
            habitContainer.addView(row)
        }

        if (count == goal.habits.size) {
            root.postDelayed({ setScreen("done") }, 600)
        }
        return root
    }

    /* ========================================================================
       Plan
       ======================================================================== */
    private fun buildPlan(): View {
        val root = LayoutInflater.from(this).inflate(R.layout.screen_plan, container, false)
        val goal = state.currentGoal
        val count = state.currentDoneCount
        val total = goal.habits.size
        val pct = Math.round((count.toDouble() / total) * 100).toInt()

        root.findViewById<TextView>(R.id.plan_goal_title).text = goal.title
        root.findViewById<TextView>(R.id.plan_count).text = "$count / $total"
        root.findViewById<TextView>(R.id.plan_title).text = goal.planTitle

        val barFill: View = root.findViewById(R.id.plan_bar_fill)
        barFill.layoutParams.width = (resources.displayMetrics.widthPixels * pct / 100).coerceAtLeast(0)

        val nextBtn: Button = root.findViewById(R.id.plan_next)
        nextBtn.setOnClickListener { setScreen("home") }

        val habitContainer: LinearLayout = root.findViewById(R.id.plan_habit_list)
        habitContainer.removeAllViews()
        for (h in goal.habits) {
            val row = LayoutInflater.from(this).inflate(R.layout.item_plan_habit, habitContainer, false)
            val ico = row.findViewById<ImageView>(R.id.plan_habit_ico)
            val title = row.findViewById<TextView>(R.id.plan_habit_title)
            val meta = row.findViewById<TextView>(R.id.plan_habit_meta)
            val freq = row.findViewById<TextView>(R.id.plan_habit_freq)
            val res = when (h.icon) {
                "walk" -> R.drawable.ic_walk; "drop" -> R.drawable.ic_drop
                "stretch" -> R.drawable.ic_stretch; "moon" -> R.drawable.ic_moon
                "breath" -> R.drawable.ic_breath; "book" -> R.drawable.ic_book
                "pencil" -> R.drawable.ic_pencil; "phone-off" -> R.drawable.ic_phone_off
                "cup" -> R.drawable.ic_cup; else -> R.drawable.ic_walk
            }
            ico.setImageResource(res)
            title.text = h.title
            meta.text = h.planMeta
            freq.text = h.freq
            habitContainer.addView(row)
        }
        return root
    }

    /* ========================================================================
       Progress
       ======================================================================== */
    private fun buildProgress(): View {
        val root = LayoutInflater.from(this).inflate(R.layout.screen_progress, container, false)
        val goal = state.currentGoal
        val done = state.currentDone
        val count = state.currentDoneCount
        val total = goal.habits.size
        val all = count == total
        val prev = intArrayOf(4, 4, 3, 4)
        val prevSum = prev.sum()
        val goalTotal = 5 * total
        val doneTotal = prevSum + count
        val pct = Math.round((doneTotal.toDouble() / goalTotal) * 100).toInt()
        val streak = if (all) 13 else 12

        root.findViewById<TextView>(R.id.prog_pct).text = "$pct%"
        root.findViewById<TextView>(R.id.prog_frac).text = "$doneTotal من $goalTotal"
        root.findViewById<TextView>(R.id.prog_streak).text = "$streak يومًا متتاليًا"

        val barContainer: LinearLayout = root.findViewById(R.id.prog_bar_container)
        barContainer.removeAllViews()
        val days = intArrayOf(4, 4, 3, 4, count, 0, 0)
        val labels = arrayOf("س", "ح", "ن", "ث", "ر", "خ", "ج")
        val display = resources.displayMetrics
        for (i in days.indices) {
            val col = LayoutInflater.from(this).inflate(R.layout.item_progress_day, barContainer, false)
            val label = col.findViewById<TextView>(R.id.pday_label)
            val fill = col.findViewById<View>(R.id.pday_fill)
            val todayMark = col.findViewById<TextView>(R.id.pday_today)
            val isFuture = days[i] == 0 && i >= 4
            label.text = labels[i]
            val h = if (isFuture) 0f else (days[i].toFloat() / total) * 160f
            fill.layoutParams.height = h.toInt().coerceAtLeast(0)
            if (isFuture) {
                fill.setBackgroundColor(android.graphics.Color.parseColor("#C1CFC1"))
                fill.alpha = 0.15f
            } else if (i == 4) {
                fill.setBackgroundColor(android.graphics.Color.parseColor("#FB591D"))
                todayMark.visibility = View.VISIBLE
            } else {
                fill.setBackgroundColor(android.graphics.Color.parseColor("#10261B"))
            }
            barContainer.addView(col)
        }

        root.findViewById<TextView>(R.id.prog_streak).text = "$streak يومًا متتاليًا"

        val breakdown: LinearLayout = root.findViewById(R.id.prog_breakdown)
        breakdown.removeAllViews()
        for (h in goal.habits) {
            val row = LayoutInflater.from(this).inflate(R.layout.item_progress_habit, breakdown, false)
            row.findViewById<TextView>(R.id.pb_title).text = h.title
            row.findViewById<TextView>(R.id.pb_pct).text = "${h.pct}%"
            val fill = row.findViewById<View>(R.id.pb_fill)
            fill.layoutParams.width = (h.pct * 3).coerceAtMost(resources.displayMetrics.widthPixels - 120)
            breakdown.addView(row)
        }
        return root
    }

    /* ========================================================================
       Done
       ======================================================================== */
    private fun buildDone(): View {
        val root = LayoutInflater.from(this).inflate(R.layout.screen_done, container, false)
        val goal = state.currentGoal

        val trace: com.omar.khatwa.ui.TraceView = root.findViewById(R.id.done_trace)
        trace.setProgress(goal.habits.size, goal.habits.size)

        val backBtn: Button = root.findViewById(R.id.done_back)
        backBtn.setOnClickListener { setScreen("home") }
        val newDayBtn: Button = root.findViewById(R.id.done_new_day)
        newDayBtn.setOnClickListener {
            state = AppState(
                goalId = state.goalId,
                screen = "home",
                doneByGoal = state.doneByGoal.toMutableMap().apply { this[state.goalId] = mutableSetOf() }
            )
            setScreen("home")
        }
        return root
    }
}
