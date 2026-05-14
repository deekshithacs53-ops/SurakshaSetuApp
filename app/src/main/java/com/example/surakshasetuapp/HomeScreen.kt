package com.example.surakshasetuapp.ui.theme

import android.Manifest
import android.content.Intent
import android.location.Location
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.surakshasetuapp.LocationHelper
import com.example.surakshasetuapp.SafeCircleActivity
import com.example.surakshasetuapp.VolunteerActivity

// MAP IMPORTS
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun HomeScreen() {

    val context = LocalContext.current

    var latitude by remember {
        mutableStateOf(12.9716)
    }

    var longitude by remember {
        mutableStateOf(77.5946)
    }

    var locationText by remember {
        mutableStateOf("Fetching Location...")
    }

    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {

                val helper = LocationHelper(context)

                helper.getCurrentLocation { location ->

                    if (location != null) {

                        latitude = location.latitude
                        longitude = location.longitude

                        locationText =
                            "Lat: ${location.latitude}\nLng: ${location.longitude}"

                        // SAFE LOCATION
                        val safeLatitude = 12.9716
                        val safeLongitude = 77.5946

                        // DISTANCE ARRAY
                        val distance = FloatArray(1)

                        // DISTANCE CHECK
                        Location.distanceBetween(
                            latitude,
                            longitude,
                            safeLatitude,
                            safeLongitude,
                            distance
                        )

                        // 500M ALERT
                        if (distance[0] > 500) {

                            Toast.makeText(
                                context,
                                "⚠️ You moved beyond 500 meters!",
                                Toast.LENGTH_LONG
                            ).show()
                        }

                    } else {

                        locationText = "Unable to fetch location"
                    }
                }

            } else {

                Toast.makeText(
                    context,
                    "Location Permission Denied",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    LaunchedEffect(Unit) {

        locationPermissionLauncher.launch(
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    }

    val currentLocation =
        LatLng(latitude, longitude)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF5F5))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "SURAKSHA SETU",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(30.dp))

        // BIG SOS BUTTON
        Button(
            onClick = {

                Toast.makeText(
                    context,
                    "🚨 SOS ALERT SENT",
                    Toast.LENGTH_LONG
                ).show()
            },

            modifier = Modifier.size(220.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red
            )
        ) {

            Text(
                text = "SOS",
                fontSize = 42.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // LOCATION TEXT
        Text(
            text = locationText,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // LIVE GPS MAP
        GoogleMap(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),

            cameraPositionState =
                rememberCameraPositionState {

                    position =
                        CameraPosition.fromLatLngZoom(
                            currentLocation,
                            15f
                        )
                }
        ) {

            Marker(
                state = MarkerState(
                    position = currentLocation
                ),

                title = "Your Location"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // EMERGENCY CALL BUTTON
        Button(
            onClick = {

                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:112")
                )

                context.startActivity(intent)
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Emergency Call")
        }

        Spacer(modifier = Modifier.height(15.dp))

        // SAFE CIRCLE
        Button(
            onClick = {

                context.startActivity(
                    Intent(
                        context,
                        SafeCircleActivity::class.java
                    )
                )
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Safe Circle")
        }

        Spacer(modifier = Modifier.height(15.dp))

        // VOLUNTEER MODE
        Button(
            onClick = {

                context.startActivity(
                    Intent(
                        context,
                        VolunteerActivity::class.java
                    )
                )
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Volunteer Mode")
        }
    }
}