package com.example.tiendarecycler

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tiendarecycler.adapter.ProductAdapter
import com.example.tiendarecycler.databinding.ActivityMainBinding
import com.example.tiendarecycler.model.Product
import org.intellij.lang.annotations.JdkConstants

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        instances()
        initGUI()
    }

    private fun initGUI() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Tienda Recycler"
        binding.recyclerProductos.adapter = productAdapter
        if (resources.configuration.orientation == 1) {
            binding.recyclerProductos.layoutManager =
                LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        } else {
            binding.recyclerProductos.layoutManager =
                GridLayoutManager(this, 2, GridLayoutManager.VERTICAL, false)
        }

    }

    private fun instances() {
        var list = arrayListOf(
            Product(
                1,
                "Camiseta",
                10.5,
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS6vhHZOkngop0hbxulN07lx274x2QG66v36AxJ3CjATg&s=10"
            ),
            Product(
                2,
                "Pantalón",
                12.29,
                "https://m.media-amazon.com/images/I/81M8CDPQbHL._AC_UY1000_.jpg"
            ),
            Product(
                3,
                "Jersey",
                25.99,
                "https://m.media-amazon.com/images/I/715CON2qssL._AC_UY1000_.jpg"
            ),
            Product(
                4,
                "Botas",
                193.85,
                "https://dam.elcorteingles.es/producto/www-001097885400222-00.jpg?impolicy=frontWeb&width=1200"
            ),
            Product(
                5,
                "Tenis",
                88.08,
                "https://assets.adidas.com/images/h_2000,f_auto,q_auto,fl_lossy,c_fill,g_auto/a9564afac81e423489b5e03c0d5ace4f_9366/VL_Court_Classic_Shoes_Burgundy_JH5062_01_standard.jpg"
            ),
            Product(
                6,
                "Vaqueros",
                38.28,
                "https://m.media-amazon.com/images/I/81mhbJjsk7L._AC_AIweblab1392912,T3_FMavif_SF1318,1758_PQ60_.jpg?aicid=detailPage-mediaBlock"
            ),
            Product(
                7,
                "Polo",
                15.02,
                "https://m.media-amazon.com/images/I/719e1hI8jKL._AC_AIweblab1392912,T3_FMavif_SF1358,1358_PQ60_.jpg?aicid=detailPage-mediaBlock"
            )
        )
        productAdapter = ProductAdapter(list, this)
    }
}