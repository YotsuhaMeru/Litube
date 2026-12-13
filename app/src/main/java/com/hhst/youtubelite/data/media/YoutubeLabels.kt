package com.hhst.youtubelite.data.media

import com.liskovsoft.youtubeapi.videoinfo.V2.BrowseTab
import com.liskovsoft.youtubeapi.videoinfo.V2.RequestContext
import okio.ByteString.Companion.decodeBase64

// Only directory shelves and intermediate filter panels require a known
// label set. Regular home, search results and watch pages use the device language.
internal fun RequestContext.forNavigationLabels(): RequestContext =
    if (language == "ja" || language == "en") this else copy(language = "en")

internal fun BrowseTab.matchesChannelTab(label: String): Boolean {
    if (title.matchesYoutubeLabel(label)) return true
    // WEB tab parameters commonly start with a length-delimited ASCII route
    // (field 2). Inspect that prefix only. Send the original opaque params as-is.
    val route = when (label) {
        "Videos" -> "videos"
        "Shorts" -> "shorts"
        "Live" -> "streams"
        "Playlists" -> "playlists"
        "Posts" -> "posts"
        "Community" -> "community"
        else -> return false
    }
    val encoded = params?.takeIf { it.length <= 4096 } ?: return false
    val bytes = encoded.replace("%3D", "=", ignoreCase = true).decodeBase64() ?: return false
    return bytes.size >= route.length + 2 && bytes[0].toInt() == 0x12 &&
        bytes[1].toInt() == route.length && bytes.substring(2, route.length + 2).utf8() == route
}

// Some YouTube navigation endpoints are identified only by their display label.
// Match those labels in either language without rewriting user-facing text.
internal fun String?.matchesYoutubeLabel(label: String): Boolean {
    if (equals(label, ignoreCase = true)) return true
    return when (label) {
        "Trending videos" -> this == "急上昇動画"
        "Trending" -> this == "急上昇"
        "Top news" -> this == "トップニュース"
        "Top charts" -> this == "人気ランキング"
        "Type" -> this == "タイプ"
        "Upload date" -> this == "アップロード日"
        "All" -> this == "すべて"
        "Anytime" -> this == "指定なし"
        "Today" -> this == "今日"
        "This week" -> this == "今週"
        "This month" -> this == "今月"
        "This year" -> this == "今年"
        "Channel" -> this == "チャンネル"
        "Playlist", "Playlists" -> this == "再生リスト"
        "Videos" -> this == "動画"
        "Shorts" -> this == "ショート" || this == "ショート動画"
        "Live" -> this == "ライブ" || this == "ライブ配信"
        "Posts" -> this == "投稿"
        "Community" -> this == "コミュニティ"
        else -> false
    }
}

internal fun String?.isNewestCommentSort(): Boolean =
    this == "新しい順" || this == "最新順" || this?.contains("newest", ignoreCase = true) == true
