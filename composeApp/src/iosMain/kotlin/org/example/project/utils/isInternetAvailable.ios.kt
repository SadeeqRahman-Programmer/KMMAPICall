package org.example.project.utils

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import platform.Foundation.NSLog
import platform.SystemConfiguration.SCNetworkReachabilityCreateWithName
import platform.SystemConfiguration.SCNetworkReachabilityFlagsVar
import platform.SystemConfiguration.SCNetworkReachabilityGetFlags


@OptIn(ExperimentalForeignApi::class)
actual fun isInternetAvailable(): Boolean {
    val reachability = SCNetworkReachabilityCreateWithName(null, "www.google.com")
    if (reachability == null) {
        NSLog("Reachability is null")
        return false
    }

    memScoped {
        val flags = alloc<SCNetworkReachabilityFlagsVar>()
        if (!SCNetworkReachabilityGetFlags(reachability, flags.ptr)) {
            NSLog("Failed to get reachability flags")
            return false
        }

        val isReachable = (flags.value.toInt() and 0x2) != 0 // kSCNetworkReachabilityFlagsReachable
        val needsConnection = (flags.value.toInt() and 0x4) != 0 // kSCNetworkReachabilityFlagsConnectionRequired

        return isReachable && !needsConnection
    }
}
