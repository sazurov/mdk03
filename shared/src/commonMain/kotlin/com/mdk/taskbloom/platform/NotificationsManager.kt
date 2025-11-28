
package com.mdk.taskbloom.platform

expect class NotificationsManager {
    fun showNotification(
        title: String,
        description: String,
    )
}
