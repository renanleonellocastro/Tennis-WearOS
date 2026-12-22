package io.github.renanleonellocastro.tennis.phone.health

import android.content.Context
import androidx.activity.result.contract.ActivityResultContract
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.PermissionController
import androidx.health.connect.client.records.Record
import io.github.renanleonellocastro.tennis.phone.save.HealthStore

/** Health Connect on the phone: built into Android 14 and newer, an app from Google Play before. */
class HealthConnectStore(private val context: Context) : HealthStore {
    private val client: HealthConnectClient by lazy { HealthConnectClient.getOrCreate(context) }

    override val isAvailable: Boolean
        get() = HealthConnectClient.getSdkStatus(context) == HealthConnectClient.SDK_AVAILABLE

    override suspend fun grantedPermissions(): Set<String> = client.permissionController.getGrantedPermissions()

    override fun permissionRequest(): ActivityResultContract<Set<String>, Set<String>> =
        PermissionController.createRequestPermissionResultContract()

    override suspend fun insert(records: List<Record>) {
        client.insertRecords(records)
    }
}
