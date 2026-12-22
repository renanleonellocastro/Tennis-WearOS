package io.github.renanleonellocastro.tennis.core.share

/**
 * The share link of the web viewer (viewer/js/report/share.js of the Tennis
 * repository): the snapshot, the two names and the language as JSON, compressed
 * with raw deflate and written in base64url after #r=. The browser never sends
 * the part after # to a server, so the match travels only inside the link.
 */
object ShareLink {
    const val VIEWER_URL = "https://renanleonellocastro.github.io/Tennis/"
    const val FRAGMENT_PREFIX = "#r="

    /** Empty names let the viewer show its own default names, which the reader can then type over. */
    val UNNAMED = listOf("", "")

    fun payload(snapshot: Snapshot, names: List<String>, language: String): String {
        val packed = LinkedHashMap(snapshot.toMap())
        packed["hr"] = ColumnDeltas.of(snapshot.heartRows, HEART_COLUMNS)
        packed["track"] = snapshot.trackRows?.let { ColumnDeltas.of(it, TRACK_COLUMNS) }
        packed["names"] = names
        packed["lang"] = language
        return JsonText.of(packed)
    }

    fun fragment(payload: String): String = FRAGMENT_PREFIX + RawDeflate.pack(payload)

    fun url(snapshot: Snapshot, names: List<String>, language: String): String =
        VIEWER_URL + fragment(payload(snapshot, names, language))

    private const val HEART_COLUMNS = 2
    private const val TRACK_COLUMNS = 3
}
