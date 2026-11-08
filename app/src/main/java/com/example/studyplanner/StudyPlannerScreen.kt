package com.example.studyplanner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun StudyPlannerRoute(viewModel: StudyPlannerViewModel = viewModel()) {
    var draft by rememberSaveable { mutableStateOf("") }

    StudyPlannerScreen(
        uiState = viewModel.uiState,
        draft = draft,
        onDraftChange = { draft = it },
        onAddTask = {
            viewModel.addTask(draft)
            draft = ""
        },
        onTaskClick = { taskId ->

            println("Tapped task ID: $taskId")
        },
        onDoneChange = { taskId, isDone ->
            viewModel.onDoneChange(taskId, isDone)
        }
    )
}

@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {

        val doneCount = uiState.tasks.count { it.isDone }
        val totalCount = uiState.tasks.size

        Text(
            text = "Today",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Progress: $doneCount of $totalCount done",
            style = MaterialTheme.typography.bodyMedium
        )


        AddTaskRow(
            text = draft,
            onTextChange = onDraftChange,
            onAdd = onAddTask
        )


        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(items = uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "TaskItem Not Done")
@Composable
fun TaskItemPreviewNotDone() {
    TaskItem(
        task = StudyTask(1, "Read Chapter 11", "Mobile Apps", false),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@Preview(showBackground = true, name = "TaskItem Done")
@Composable
fun TaskItemPreviewDone() {
    TaskItem(
        task = StudyTask(2, "Lab 8 report", "Mobile Apps", true),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@Preview(showBackground = true, name = "Planner Home with 5 tasks")
@Composable
fun PlannerHomePreview() {
    StudyPlannerScreen(
        uiState = StudyPlannerUiState(
            tasks = listOf(
                StudyTask(1, "Task 1", "Course A", false),
                StudyTask(2, "Task 2", "Course B", true),
                StudyTask(3, "Task 3", "Course C", false),
                StudyTask(4, "Task 4", "Course D", false),
                StudyTask(5, "Task 5", "Course E", false)
            )
        ),
        draft = "",
        onDraftChange = {},
        onAddTask = {},
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}