package com.example.viikkotehtava1.data.repository


import com.example.viikkotehtava1.data.local.TaskDao
import com.example.viikkotehtava1.data.model.Task
import kotlinx.coroutines.flow.Flow


class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    suspend fun insert(task: Task): Long {
        return taskDao.insert(task)
    }

    suspend fun update(task: Task) {
        taskDao.update(task)
    }

    suspend fun delete(task: Task) {
        taskDao.delete(task)
    }
}