package com.example.studyplanner

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class StudyPlannerUiState(
    val tasks: List<StudyTask> = emptyList()
)

class StudyPlannerViewModel : ViewModel() {
    var uiState by mutableStateOf(StudyPlannerUiState())
        private set


    fun addTask(title: String) {
        if (title.isNotBlank()) {
            val newTask = StudyTask(
                id = (uiState.tasks.maxOfOrNull { it.id } ?: 0) + 1,
                title = title.trim(),
                course = "Mobile Apps"
            )
            uiState = uiState.copy(tasks = uiState.tasks + newTask)
        }
    }


    fun onDoneChange(taskId: Int, isDone: Boolean) {
        uiState = uiState.copy(
            tasks = uiState.tasks.map { task ->
                if (task.id == taskId) task.copy(isDone = isDone) else task
            }
        )
    }
}