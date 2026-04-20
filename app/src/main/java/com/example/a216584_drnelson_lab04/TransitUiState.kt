package com.example.a216584_drnelson_lab04

data class TransitUiState(
    val destination: String = "",
    val selectedTerminal: String = "",
    val estimatedTime: String = "",
    val estimatedDistance: String = ""
)