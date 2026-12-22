package io.github.renanleonellocastro.tennis.phone.save

import androidx.activity.result.contract.ActivityResultContract
import androidx.health.connect.client.records.Record

/** Where the workout is saved: Health Connect on a real phone. */
interface HealthStore {
    val isAvailable: Boolean

    suspend fun grantedPermissions(): Set<String>

    /** The screen of the store that asks the user for permissions and returns the granted ones. */
    fun permissionRequest(): ActivityResultContract<Set<String>, Set<String>>

    suspend fun insert(records: List<Record>)
}
