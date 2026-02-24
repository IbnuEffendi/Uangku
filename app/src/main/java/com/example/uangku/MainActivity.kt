package com.example.uangku

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uangku.databinding.ActivityMainBinding
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var saldo: Double = 0.0
    private val transactionList: MutableList<Transaction> = mutableListOf()
    private lateinit var adapter: TransactionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()
        setupRecyclerView()
        updateSaldo()

        binding.btnTambah.setOnClickListener {
            tambahTransaksi()
        }
    }

    private fun setupSpinner() {
        val types = listOf("Pemasukan", "Pengeluaran")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTipe.adapter = spinnerAdapter
    }

    private fun setupRecyclerView() {
        adapter = TransactionAdapter(transactionList)
        binding.rvTransaksi.layoutManager = LinearLayoutManager(this)
        binding.rvTransaksi.adapter = adapter
    }

    private fun tambahTransaksi() {
        val nominalStr = binding.etNominal.text.toString().trim()
        if (nominalStr.isEmpty()) {
            Toast.makeText(this, "Masukkan nominal terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        val nominal = nominalStr.toDoubleOrNull()
        if (nominal == null || nominal <= 0) {
            Toast.makeText(this, "Nominal tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        val tipe = binding.spinnerTipe.selectedItem.toString()

        if (tipe == "Pemasukan") {
            saldo += nominal
        } else {
            saldo -= nominal
        }

        transactionList.add(0, Transaction(nominal, tipe))
        adapter.notifyItemInserted(0)
        binding.rvTransaksi.scrollToPosition(0)

        updateSaldo()
        binding.etNominal.setText("")
    }

    private fun updateSaldo() {
        val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        binding.tvSaldo.text = formatter.format(saldo)
    }
}
