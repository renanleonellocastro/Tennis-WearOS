package io.github.renanleonellocastro.tennis.phone.support

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import androidx.health.connect.client.records.Record
import io.github.renanleonellocastro.tennis.phone.save.HealthStore

/** A Health Connect that answers at once and keeps what was written. */
class FakeHealthStore : HealthStore {
    var isReady = true
    var granted = emptySet<String>()
    var grantedOnRequest = emptySet<String>()
    var isRefusing = false
    val inserted = mutableListOf<Record>()
    val requests = mutableListOf<Set<String>>()

    override val isAvailable: Boolean get() = isReady

    override suspend fun grantedPermissions(): Set<String> = granted

    override fun permissionRequest(): ActivityResultContract<Set<String>, Set<String>> = Request()

    override suspend fun insert(records: List<Record>) {
        check(!isRefusing) { "Health Connect refused the records" }
        inserted += records
    }

    private inner class Request : ActivityResultContract<Set<String>, Set<String>>() {
        override fun createIntent(context: Context, input: Set<String>): Intent = Intent(ACTION)

        override fun parseResult(resultCode: Int, intent: Intent?): Set<String> = emptySet()

        override fun getSynchronousResult(context: Context, input: Set<String>): SynchronousResult<Set<String>> {
            requests += input
            return SynchronousResult(grantedOnRequest)
        }
    }

    private companion object {
        const val ACTION = "test.REQUEST_HEALTH_PERMISSIONS"
    }
}
