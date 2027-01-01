package com.example.records

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "circulars")
data class CircularEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val circularNumber: String,
    val circularDate: String,
    val effectiveStartDate: String,
    val financeMemo: String,
    val memoDate: String,
    val subject: String,
    val itemName: String,
    val tariffCode: String,
    val dutyRate: String,
    val salesTax: String,
    val vat: String,
    val profitTax: String,
    val assessmentRatio: String,
    val calculationMethod: String,
    val executionPeriod: String,
    val exemptionCode: String,
    val futureActions: String,
    val note1: String,
    val note2: String,
    val note3: String,
    val other: String
)

