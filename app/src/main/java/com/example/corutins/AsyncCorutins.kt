//package com.example.corutins
//
//import kotlinx.coroutines.*
//
//fun main() {
//    runBlocking {
//        println("Weather forecast")
//        val forecast: Deferred<String> = async {
//            getForecast()
//        }
//        val temperature: Deferred<String> = async {
//            getTemperature()
//        }
//        println("${forecast.await()} ${temperature.await()}")
//        println("Have a good day!")
//    }
//}
//
//suspend fun getForecast(): String {
//    delay(1000)
//    return "Sunny"
//}
//
//suspend fun getTemperature(): String {
//    delay(1000)
//    return "30\u00b0C"
//}
