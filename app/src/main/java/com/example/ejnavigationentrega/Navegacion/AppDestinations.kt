package com.example.ejnavigationentrega.Navegacion

import android.net.Uri

sealed class AppDestinations(val route: String) {

    data object Screen01 : AppDestinations("screen01")

    data object Screen02 : AppDestinations("screen02")

    data object Screen03 : AppDestinations("screen03/{param}") {
        fun createRoute(param: String): String {
            return "screen03/${Uri.encode(param)}"
        }
    }

    data object Screen04 : AppDestinations("screen04/{url}") {
        fun createRoute(url: String): String {
            return "screen04/${Uri.encode(url)}"
        }
    }
}