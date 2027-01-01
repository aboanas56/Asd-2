package com.example.records

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getInstance(this)

        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val tvResults = findViewById<TextView>(R.id.tvResults)

        val etCircularNumber = findViewById<EditText>(R.id.etCircularNumber)
        val etCircularDate = findViewById<EditText>(R.id.etCircularDate)
        val etEffectiveStartDate = findViewById<EditText>(R.id.etEffectiveStartDate)
        val etFinanceMemo = findViewById<EditText>(R.id.etFinanceMemo)
        val etMemoDate = findViewById<EditText>(R.id.etMemoDate)
        val etSubject = findViewById<EditText>(R.id.etSubject)
        val etItemName = findViewById<EditText>(R.id.etItemName)
        val etTariffCode = findViewById<EditText>(R.id.etTariffCode)
        val etDutyRate = findViewById<EditText>(R.id.etDutyRate)
        val etSalesTax = findViewById<EditText>(R.id.etSalesTax)
        val etVat = findViewById<EditText>(R.id.etVat)
        val etProfitTax = findViewById<EditText>(R.id.etProfitTax)
        val etAssessmentRatio = findViewById<EditText>(R.id.etAssessmentRatio)
        val etCalculationMethod = findViewById<EditText>(R.id.etCalculationMethod)
        val etExecutionPeriod = findViewById<EditText>(R.id.etExecutionPeriod)
        val etExemptionCode = findViewById<EditText>(R.id.etExemptionCode)
        val etFutureActions = findViewById<EditText>(R.id.etFutureActions)
        val etNote1 = findViewById<EditText>(R.id.etNote1)
        val etNote2 = findViewById<EditText>(R.id.etNote2)
        val etNote3 = findViewById<EditText>(R.id.etNote3)
        val etOther = findViewById<EditText>(R.id.etOther)

        val fields = listOf(
            etCircularNumber, etCircularDate, etEffectiveStartDate, etFinanceMemo, etMemoDate,
            etSubject, etItemName, etTariffCode, etDutyRate, etSalesTax, etVat, etProfitTax,
            etAssessmentRatio, etCalculationMethod, etExecutionPeriod, etExemptionCode,
            etFutureActions, etNote1, etNote2, etNote3, etOther
        )

        fun renderList(items: List<CircularEntity>) {
            if (items.isEmpty()) {
                tvResults.text = "لا توجد سجلات مطابقة."
                return
            }
            val text = items.joinToString("\n\n--------------------\n\n") { item ->
                """
                رقم التعميم: ${item.circularNumber} | التاريخ: ${item.circularDate}
                بدء السريان: ${item.effectiveStartDate} | فترة التنفيذ: ${item.executionPeriod}
                مذكرة المالية: ${item.financeMemo} (${item.memoDate})
                الموضوع: ${item.subject}
                السلعة: ${item.itemName} | البند: ${item.tariffCode}
                الرسم: ${item.dutyRate} | المبيعات: ${item.salesTax} | القيمة المضافة: ${item.vat} | الأرباح: ${item.profitTax}
                نسبة الترسيم: ${item.assessmentRatio} | آلية الاحتساب: ${item.calculationMethod}
                رمز الاستثناء: ${item.exemptionCode} | المستقبلية: ${item.futureActions}
                ملاحظات: ${item.note1} / ${item.note2} / ${item.note3} | أخرى: ${item.other}
                """.trimIndent()
            }
            tvResults.text = text
        }

        fun loadRecords(query: String = "") {
            CoroutineScope(Dispatchers.IO).launch {
                val list = if (query.isBlank()) {
                    db.circularDao().getAll()
                } else {
                    db.circularDao().search("%${query.trim()}%")
                }
                withContext(Dispatchers.Main) {
                    renderList(list)
                }
            }
        }

        btnSave.setOnClickListener {
            val record = CircularEntity(
                circularNumber = etCircularNumber.text.toString().trim(),
                circularDate = etCircularDate.text.toString().trim(),
                effectiveStartDate = etEffectiveStartDate.text.toString().trim(),
                financeMemo = etFinanceMemo.text.toString().trim(),
                memoDate = etMemoDate.text.toString().trim(),
                subject = etSubject.text.toString().trim(),
                itemName = etItemName.text.toString().trim(),
                tariffCode = etTariffCode.text.toString().trim(),
                dutyRate = etDutyRate.text.toString().trim(),
                salesTax = etSalesTax.text.toString().trim(),
                vat = etVat.text.toString().trim(),
                profitTax = etProfitTax.text.toString().trim(),
                assessmentRatio = etAssessmentRatio.text.toString().trim(),
                calculationMethod = etCalculationMethod.text.toString().trim(),
                executionPeriod = etExecutionPeriod.text.toString().trim(),
                exemptionCode = etExemptionCode.text.toString().trim(),
                futureActions = etFutureActions.text.toString().trim(),
                note1 = etNote1.text.toString().trim(),
                note2 = etNote2.text.toString().trim(),
                note3 = etNote3.text.toString().trim(),
                other = etOther.text.toString().trim()
            )

            CoroutineScope(Dispatchers.IO).launch {
                db.circularDao().insert(record)
                val updated = db.circularDao().getAll()
                withContext(Dispatchers.Main) {
                    fields.forEach { it.text.clear() }
                    renderList(updated)
                    Toast.makeText(this@MainActivity, "تم حفظ التعميم", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnSearch.setOnClickListener {
            loadRecords(etSearch.text.toString())
        }

        loadRecords()
    }
}

