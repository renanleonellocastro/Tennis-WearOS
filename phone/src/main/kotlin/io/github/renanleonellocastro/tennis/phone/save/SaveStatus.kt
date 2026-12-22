package io.github.renanleonellocastro.tennis.phone.save

import io.github.renanleonellocastro.tennis.phone.R

/** What the save screen says, with the text it shows. */
enum class SaveStatus(val text: Int) {
    HOW_TO(R.string.status_how_to),
    SAVING(R.string.status_saving),
    SAVED(R.string.status_saved),
    UNAVAILABLE(R.string.status_unavailable),
    DENIED(R.string.status_denied),
    FAILED(R.string.status_failed),
}
