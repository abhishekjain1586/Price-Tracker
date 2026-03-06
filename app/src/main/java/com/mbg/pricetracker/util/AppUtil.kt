package com.mbg.pricetracker.util

import kotlinx.serialization.json.Json
import kotlin.random.Random

inline fun<reified T> encodeToJsonString(data: T): String {
    return Json.encodeToString(data)
}

inline fun<reified T> decodeFromJsonString(jsonStr: String): T {
    return Json.decodeFromString(jsonStr)
}

fun randomPrice(): Double {
    val randomValue = Random.nextDouble(100.00, 500.99)
    return "%.2f".format(randomValue).toDouble()
}