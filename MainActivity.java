package com.example.gramawastetracke;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gramawastetracke.ReportActivity;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;
import com.google.firebase.database.*;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    GoogleMap mMap;
    Marker marker;
    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button btn = findViewById(R.id.reportBtn);
        btn.setOnClickListener(v ->
                startActivity(new Intent(this, ReportActivity.class)));

        ref = FirebaseDatabase.getInstance().getReference("tractor");

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                Double lat = snapshot.child("lat").getValue(Double.class);
                Double lng = snapshot.child("lng").getValue(Double.class);

                if (lat == null || lng == null) return;

                LatLng pos = new LatLng(lat, lng);

                if (marker == null) {
                    marker = mMap.addMarker(new MarkerOptions().position(pos).title("🚜 Tractor"));
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15));
                } else {
                    marker.setPosition(pos);
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {}
        });
    }
}