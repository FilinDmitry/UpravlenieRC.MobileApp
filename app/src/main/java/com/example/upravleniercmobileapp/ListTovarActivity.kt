package com.example.upravleniercmobileapp
import androidx.lifecycle.lifecycleScope
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import android.widget.Button
import com.example.upravleniercmobileapp.DTO.MoveTovarDTO
import kotlinx.coroutines.launch
import android.content.Intent
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.async


class ListTovarActivity : AppCompatActivity() {
    private lateinit var adapter: MoveTovarAdapter
    private lateinit var tvTitle: TextView
    private lateinit var btn: Button
    private var isArrivals = true
    private var arrivals: List<MoveTovarDTO> = emptyList()
    private var outbounds: List<MoveTovarDTO> = emptyList()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list_tovar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rvTovar)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        adapter = MoveTovarAdapter(::openDetails)
        tvTitle = findViewById<TextView>(R.id.tvTitle)

        val rv = findViewById<RecyclerView>(R.id.rvTovar)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
        btn = findViewById<Button>(R.id.btnSwitch)
        load()
    }

    public fun OnSwitchClicked(view: View)
    {
        isArrivals = !isArrivals
        if (isArrivals) {
            tvTitle.text = "Поступления"
            btn.text = "Показать отгрузки"
            adapter.submitList(arrivals)
        } else {
            tvTitle.text = "Отгрузки"
            btn.text = "Показать поступления"
            adapter.submitList(outbounds)
        }
    }

    private fun load()
    {
        lifecycleScope.launch {
            try {
                val arrivalsDeferred = lifecycleScope.async { RetrofitClient.apiService.getMoveTovarArrival() }
                val outboundsDeferred = lifecycleScope.async { RetrofitClient.apiService.getMoveTovarOutbound() }

                arrivals = arrivalsDeferred.await()
                outbounds = outboundsDeferred.await()

                adapter.submitList(arrivals)
            } catch (e: Exception) {

                Toast.makeText(this@ListTovarActivity, "Ошибка сервера", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun openDetails(item: MoveTovarDTO) {
        val intent = Intent(this, TovarInfo::class.java).apply {
            putExtra("id", item.id)
            putExtra("name", item.name)
            putExtra("batchNumber", item.batchNumber)
            putExtra("category", item.category)
            putExtra("units", item.units)
            putExtra("manufacturer", item.manufacturer)
            putExtra("amount", item.amount)
            putExtra("cellNumber", item.cellNumber)
            putExtra("isArrival", isArrivals)
        }
        detailsLauncher.launch(intent)
    }

    private val detailsLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            load()
        }
    }

}
