package com.example.em

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employee_name")
data class Employee(
    @PrimaryKey(autoGenerate = true)
    val id :Int = 0,
    val name :String,
    val email : String,
    val phone :String,
    val salary :String,
    val joinDate :String
)
