package com.example.channapatnanammapride

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.*
import com.google.android.gms.maps.model.*

class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {

        val loc = LatLng(12.909, 77.5)
        map.addMarker(MarkerOptions().position(loc).title("Channapatna Workshop"))
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(loc, 10f))
    }
}