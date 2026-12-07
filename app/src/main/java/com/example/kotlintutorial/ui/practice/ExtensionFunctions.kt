package com.example.kotlintutorial.ui.practice

import java.util.Locale

private val EMAIL_REGEX = Regex("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")

/** 이메일 형식인지 검사한다. 예: `"a@b.com".isEmail()` */
fun String.isEmail(): Boolean = matches(EMAIL_REGEX)

/** 앞뒤 [visible]글자만 남기고 가운데를 `*`로 가린다. */
fun String.maskMiddle(visible: Int = 2): String =
    if (length <= visible * 2) "*".repeat(length)
    else take(visible) + "*".repeat(length - visible * 2) + takeLast(visible)

/** 천 단위 쉼표를 붙인 원화 문자열로 바꾼다. 예: `12000.toWon()` -> `12,000원` */
fun Int.toWon(): String = String.format(Locale.KOREA, "%,d원", this)

/** 단어 수 확장 프로퍼티. 연속된 공백은 하나로 묶어 센다. */
val String.wordCount: Int
    get() = trim().split(Regex("\\s+")).count { it.isNotEmpty() }

/** 두 번째 원소를 돌려준다. 없으면 null. */
fun <T> List<T>.secondOrNull(): T? = getOrNull(1)

/** null이거나 공백뿐이면 `-`, 아니면 자기 자신을 돌려준다. */
fun String?.orDash(): String = this?.takeIf { it.isNotBlank() } ?: "-"
