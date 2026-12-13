package com.hhst.youtubelite.data.media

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
