package com.example.vayntra.public_ui.landing.explore

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.vayntra.R
import com.example.vayntra.public_ui.landing.explore.adapter.RoomInventoryAdapter
import com.example.vayntra.public_ui.landing.explore.model.RoomInventoryItem
import com.google.android.material.button.MaterialButton

class RoomDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room_detail)

        // 1. Root & Window Insets
        val root = findViewById<View>(R.id.root)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, 0, 0, systemBars.bottom)
            insets
        }

        // 2. Initialize Core Views
        val tvPgName = findViewById<TextView>(R.id.tvPgName)
        val tvFullAddress = findViewById<TextView>(R.id.tvFullAddress)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val vpGallery = findViewById<ViewPager2>(R.id.vpGallery)
        val rvInventory = findViewById<RecyclerView>(R.id.rvRoomInventory)
        val btnBook = findViewById<MaterialButton>(R.id.btnBookRequest)

        // 3. Bind Header Data
        tvPgName.text = intent.getStringExtra("title") ?: "Vayntra Executive PG"
        tvFullAddress.text = intent.getStringExtra("location") ?: "Verified Location"
        toolbar.setNavigationOnClickListener { finish() }

        // 4. Setup Image Gallery
        setupGallery(vpGallery)

        // 5. Setup Inventory List
        val dummyInventory = listOf(
            RoomInventoryItem("Single Sharing", "12,000", 1, listOf("Attached Washroom")),
            RoomInventoryItem("Double Sharing", "8,500", 2, listOf("Attached Washroom", "Balcony")),
            RoomInventoryItem("Triple Sharing", "6,500", 0, listOf("Common Washroom"))
        )
        rvInventory.layoutManager = LinearLayoutManager(this)
        rvInventory.adapter = RoomInventoryAdapter(dummyInventory)

        // 6. Navigation to Success
        btnBook.setOnClickListener {
            startActivity(Intent(this, BookingSuccessActivity::class.java))
            finish()
        }
    }

    private fun setupGallery(viewPager: ViewPager2) {
        val imageRes = intent.getIntExtra("image", R.drawable.room_sample)
        viewPager.adapter = object : RecyclerView.Adapter<GalleryVH>() {
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GalleryVH {
                val v = LayoutInflater.from(parent.context).inflate(R.layout.item_gallery_image, parent, false)
                return GalleryVH(v)
            }
            override fun onBindViewHolder(h: GalleryVH, p: Int) { h.img.setImageResource(imageRes) }
            override fun getItemCount() = 1
        }
    }

    class GalleryVH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.ivGalleryItem)
    }
}