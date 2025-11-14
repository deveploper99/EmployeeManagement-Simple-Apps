package com.example.em

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class EmViewModel(private val repository: EmRepository): ViewModel() {
    val employees = repository.getAllEmployee.asLiveData()

     fun addEmployee(employee: Employee){
         viewModelScope.launch {
             repository.addEmployee(employee)
         }
     }

    fun updateEmployee(employee: Employee){
        viewModelScope.launch {
            repository.updateEmployee(employee)
        }
    }

    fun deleteEmployee(employee: Employee){
        viewModelScope.launch {
            repository.deleteEmployee(employee)
        }
    }
}