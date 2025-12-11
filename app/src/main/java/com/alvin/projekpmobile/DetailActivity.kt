package com.alvin.projekpmobile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.alvin.projekpmobile.databinding.ActivityDetailBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class DetailActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityDetailBinding
    private var googleMap: GoogleMap? = null

    private var facilityName: String = ""
    private var lat: Double = 0.0
    private var lng: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ambil data dari intent
        facilityName = intent.getStringExtra("name") ?: ""
        val location = intent.getStringExtra("location") ?: ""
        val type = intent.getStringExtra("type") ?: ""
        val rating = intent.getFloatExtra("rating", 0f)
        val image = intent.getIntExtra("image", 0)
        lat = intent.getDoubleExtra("lat", 0.0)
        lng = intent.getDoubleExtra("lng", 0.0)

        // set ke view
        binding.tvTitle.text = facilityName
        binding.tvLocation.text = location
        binding.tvType.text = when (type) {
            "rumahsakit" -> "Rumah Sakit"
            "puskesmas" -> "Puskesmas"
            "klinik" -> "Klinik / Apotek"
            else -> type
        }
        binding.ivPhoto.setImageResource(image)
        binding.ratingBarDetail.rating = rating

        // inisialisasi fragment peta (pakai safe cast supaya tidak crash)
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.mapFragment) as? SupportMapFragment
        mapFragment?.getMapAsync(this)

        // tombol buka di aplikasi Google Maps
        binding.btnOpenInMaps.setOnClickListener {
            val uri = Uri.parse("geo:$lat,$lng?q=${Uri.encode(facilityName)}")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        val pos = LatLng(lat, lng)
        googleMap?.apply {
            addMarker(MarkerOptions().position(pos).title(facilityName))
            moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f))
        }
    }
}
