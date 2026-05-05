package com.example.cinema;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        // Add markers for film festivals
        LatLng cannes = new LatLng(43.5513, 7.0128);
        mMap.addMarker(new MarkerOptions().position(cannes).title("Cannes Film Festival"));

        LatLng berlinale = new LatLng(52.5075, 13.3764);
        mMap.addMarker(new MarkerOptions().position(berlinale).title("Berlin International Film Festival"));

        LatLng venice = new LatLng(45.4057, 12.3667);
        mMap.addMarker(new MarkerOptions().position(venice).title("Venice Film Festival"));

        LatLng tiffCluj = new LatLng(46.7712, 23.5897);
        mMap.addMarker(new MarkerOptions().position(tiffCluj).title("TIFF - Cluj-Napoca"));

        // Move camera to Europe
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(48.0, 15.0), 4));
    }
}
