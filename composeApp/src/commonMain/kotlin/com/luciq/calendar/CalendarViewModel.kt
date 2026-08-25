package com.luciq.calendar

import androidx.lifecycle.ViewModel
import com.luciq.calendar.model.Event
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Calendar

data class CalendarUiState(
    val displayYear: Int,
    val displayMonth: Int,         // 1-based
    val selectedDay: Int? = null,
    val events: Map<Triple<Int, Int, Int>, List<Event>> = emptyMap(),  // (year, month, day) -> events
    val showDaySheet: Boolean = false,
    val showAddEventDialog: Boolean = false
)

class CalendarViewModel : ViewModel() {

    private val calendar: Calendar = Calendar.getInstance()

    private val _uiState = MutableStateFlow(
        CalendarUiState(
            displayYear = calendar.get(Calendar.YEAR),
            displayMonth = calendar.get(Calendar.MONTH) + 1  // Calendar.MONTH is 0-based
        )
    )
    val uiState: StateFlow<CalendarUiState> = _uiState.asStateFlow()

    fun previousMonth() {
        _uiState.update { state ->
            val (year, month) = if (state.displayMonth == 1) {
                Pair(state.displayYear - 1, 12)
            } else {
                Pair(state.displayYear, state.displayMonth - 1)
            }
            state.copy(displayYear = year, displayMonth = month, selectedDay = null, showDaySheet = false)
        }
    }

    fun nextMonth() {
        _uiState.update { state ->
            val (year, month) = if (state.displayMonth == 12) {
                Pair(state.displayYear + 1, 1)
            } else {
                Pair(state.displayYear, state.displayMonth + 1)
            }
            state.copy(displayYear = year, displayMonth = month, selectedDay = null, showDaySheet = false)
        }
    }

    fun selectDay(day: Int) {
        _uiState.update { it.copy(selectedDay = day, showDaySheet = true) }
    }

    fun dismissDaySheet() {
        _uiState.update { it.copy(showDaySheet = false, selectedDay = null) }
    }

    fun openAddEventDialog() {
        _uiState.update { it.copy(showAddEventDialog = true) }
    }

    fun dismissAddEventDialog() {
        _uiState.update { it.copy(showAddEventDialog = false) }
    }

    fun addEvent(title: String) {
        val state = _uiState.value
        val day = state.selectedDay ?: return
        if (title.isBlank()) return

        val event = Event(
            title = title.trim(),
            year = state.displayYear,
            month = state.displayMonth,
            day = day
        )
        val key = Triple(state.displayYear, state.displayMonth, day)
        _uiState.update { current ->
            val updatedMap = current.events.toMutableMap()
            updatedMap[key] = (updatedMap[key] ?: emptyList()) + event
            current.copy(events = updatedMap, showAddEventDialog = false)
        }
    }

    fun deleteEvent(event: Event) {
        val key = Triple(event.year, event.month, event.day)
        _uiState.update { current ->
            val updatedMap = current.events.toMutableMap()
            val updated = (updatedMap[key] ?: emptyList()).filter { it.id != event.id }
            if (updated.isEmpty()) updatedMap.remove(key) else updatedMap[key] = updated
            current.copy(events = updatedMap)
        }
    }

    fun eventsForDay(year: Int, month: Int, day: Int): List<Event> {
        return _uiState.value.events[Triple(year, month, day)] ?: emptyList()
    }
}
