package com.example.em

import kotlinx.coroutines.flow.Flow

class EmRepository(private val dao : EmployeeDao) {

    val getAllEmployee: Flow<List<Employee>> = dao.getEmployee()

    suspend fun addEmployee(employee: Employee){
        dao.addEmployee(employee)
    }

    suspend fun updateEmployee(employee: Employee){
        dao.updateEmployee(employee)
    }

    suspend fun deleteEmployee(employee: Employee){
        dao.updateEmployee(employee)
    }
}