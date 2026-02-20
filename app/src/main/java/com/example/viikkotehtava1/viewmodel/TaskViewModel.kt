package com.example.viikkotehtava1.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.viikkotehtava1.data.repository.TaskRepository
import com.example.viikkotehtava1.data.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask: StateFlow<Task?> = _selectedTask

    val showAddScreen = MutableStateFlow<Boolean>(false)

    val allTasks: StateFlow<List<Task>> = repository.allTasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(task: Task){
        viewModelScope.launch {
            repository.insert(task)
        }
    }

    fun toggleDone(doneTask: Task){
        viewModelScope.launch {
            val updated = doneTask.copy(done = !doneTask.done)
            repository.update(updated)
        }
    }

    fun removeTask(taskToRemove: Task){
        viewModelScope.launch {
            repository.delete(taskToRemove)
        }
    }

    fun updateTask(updatedTask: Task?){
        if(updatedTask !== null){
            viewModelScope.launch {
                repository.update(updatedTask)
            }
        }
        _selectedTask.value = null
    }

    fun selectTask(task: Task){
        _selectedTask.value = task
    }

    fun closeDialog(){
        _selectedTask.value = null
    }
}