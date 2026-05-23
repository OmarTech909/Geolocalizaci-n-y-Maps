package com.example.mapacajamarca

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    private var mostrarUbicacion = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_map)

        mostrarUbicacion =
            intent.getBooleanExtra("mi_ubicacion", false)

        val mapFragment =
            supportFragmentManager
                .findFragmentById(R.id.map)
                    as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {

        mMap = googleMap

        if (mostrarUbicacion) {
            obtenerUbicacion()
        } else {
            mostrarCajamarca()
        }
    }

    private fun mostrarCajamarca() {

        val plazaArmas =
            LatLng(-7.161746, -78.512785)

        mMap.addMarker(
            MarkerOptions()
                .position(plazaArmas)
                .title("Plaza de Armas")
        )

        mMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(
                plazaArmas,
                13f
            )
        )
    }

    private fun obtenerUbicacion() {

        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            mMap.isMyLocationEnabled = true

            val fusedLocationClient =
                LocationServices
                    .getFusedLocationProviderClient(this)

            fusedLocationClient.lastLocation
                .addOnSuccessListener { location ->

                    if (location != null) {

                        val miUbicacion =
                            LatLng(
                                location.latitude,
                                location.longitude
                            )

                        mMap.addMarker(
                            MarkerOptions()
                                .position(miUbicacion)
                                .title("Mi Ubicación")
                        )

                        mMap.moveCamera(
                            CameraUpdateFactory.newLatLngZoom(
                                miUbicacion,
                                13f
                            )
                        )
                    }
                }

        } else {

            requestPermissionLauncher.launch(
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }
    }

    private val requestPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                obtenerUbicacion()
            }
        }
}