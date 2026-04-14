package com.example.uberclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UberMainApp()
        }
    }
}

@Composable
fun UberMainApp() {
    var isRegistered by remember { mutableStateOf(false) }
    var isLoggedIn by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Black
    ) {
        when {
            !isRegistered -> RegisterScreen {
                isRegistered = true
            }

            !isLoggedIn -> LoginScreen {
                isLoggedIn = true
            }

            else -> UberCloneApp()
        }
    }
}

@Composable
fun darkFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedBorderColor = Color.White,
    unfocusedBorderColor = Color.Gray,
    focusedLabelColor = Color.White,
    unfocusedLabelColor = Color.Gray,
    cursorColor = Color.White
)

@Composable
fun RegisterScreen(onRegister: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Uber Register",
            fontSize = 28.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            colors = darkFieldColors()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            colors = darkFieldColors()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onRegister,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            )
        ) {
            Text("Register", color = Color.Black)
        }
    }
}

@Composable
fun LoginScreen(onLogin: () -> Unit) {
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Uber Login",
            fontSize = 28.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            colors = darkFieldColors()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            colors = darkFieldColors()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            )
        ) {
            Text("Login", color = Color.Black)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UberCloneApp() {
    var pickup by remember { mutableStateOf("") }
    var drop by remember { mutableStateOf("") }
    var selectedCab by remember { mutableStateOf("Mini") }
    var fare by remember { mutableStateOf("₹120") }
    var eta by remember { mutableStateOf("5 mins") }
    var payment by remember { mutableStateOf("") }
    var booked by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            TopAppBar(
                title = {
                    Text("Uber", color = Color.White)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .background(Color.Black)
        ) {

            Text(
                "Book Your Ride",
                fontSize = 24.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.DarkGray
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🔥 30% OFF", color = Color.White)
                    Text("Use code: UBER30", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = pickup,
                onValueChange = { pickup = it },
                label = { Text("Pickup Location") },
                modifier = Modifier.fillMaxWidth(),
                colors = darkFieldColors()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = drop,
                onValueChange = { drop = it },
                label = { Text("Drop Location") },
                modifier = Modifier.fillMaxWidth(),
                colors = darkFieldColors()
            )

            Spacer(modifier = Modifier.height(16.dp))

            CabCard("Mini", "₹120", "5 mins") {
                selectedCab = "Mini"
                fare = "₹120"
                eta = "5 mins"
            }

            CabCard("Sedan", "₹180", "7 mins") {
                selectedCab = "Sedan"
                fare = "₹180"
                eta = "7 mins"
            }

            CabCard("SUV", "₹250", "10 mins") {
                selectedCab = "SUV"
                fare = "₹250"
                eta = "10 mins"
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Cab: $selectedCab", color = Color.White)
            Text("Fare: $fare", color = Color.White)
            Text("ETA: $eta", color = Color.White)

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                Button(
                    onClick = { payment = "Cash" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    )
                ) {
                    Text("Cash", color = Color.Black)
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = { payment = "UPI" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    )
                ) {
                    Text("UPI", color = Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (payment.isNotEmpty()) {
                Text("Payment: $payment", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { booked = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                )
            ) {
                Text("Book Ride", color = Color.Black)
            }

            if (booked) {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Ride Booked 🚕", color = Color.White)
                Text("Driver: Rahul Sharma", color = Color.White)
                Text("Car: MH 01 AB 1234", color = Color.White)
                Text("ETA: $eta", color = Color.White)
            }
        }
    }
}

@Composable
fun CabCard(
    name: String,
    price: String,
    eta: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color.DarkGray
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(name, fontSize = 20.sp, color = Color.White)
            Text("Fare: $price", color = Color.White)
            Text("ETA: $eta", color = Color.White)
        }
    }
}