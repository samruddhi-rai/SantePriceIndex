package com.example.santepriceindex.data

data class MandiItem(
    val name: String = "",
    val mandiPrice: Double = 0.0, // Price per kg at city Mandi
    val trend: String = "STABLE" // UP, DOWN, STABLE
)

data class VendorUser(
    val uid: String = "",
    val vendorName: String = "",
    val shopName: String = "",
    val marketLocation: String = "",
    val email: String = ""
)

object MockData {
    val items = listOf(
        MandiItem("Onion", 25.0, "UP"),
        MandiItem("Tomato", 40.0, "DOWN"),
        MandiItem("Potato", 18.0, "STABLE"),
        MandiItem("Garlic", 120.0, "UP"),
        MandiItem("Ginger", 80.0, "STABLE"),
        MandiItem("Carrot", 35.0, "UP"),
        MandiItem("Cabbage", 20.0, "STABLE"),
        MandiItem("Cauliflower", 45.0, "DOWN"),
        MandiItem("Spinach", 15.0, "UP"),
        MandiItem("Okra", 50.0, "STABLE"),
        MandiItem("Green Chili", 60.0, "UP"),
        MandiItem("Lemon", 100.0, "DOWN"),
        MandiItem("Brinjal", 30.0, "STABLE"),
        MandiItem("Cucumber", 25.0, "UP"),
        MandiItem("Capsicum", 70.0, "DOWN")
    )
}
