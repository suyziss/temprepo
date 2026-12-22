package com.suyziss.network.domain.model

data class NetworkSnapshot(
    val connected: Boolean,
    val validated: Boolean,
    val transport: NetworkTransport,
    val isMetered: Boolean,
    val isRoaming: Boolean = false
)

enum class NetworkTransport {
    WIFI, CELLULAR, ETHERNET, VPN, OTHER, NONE
}
