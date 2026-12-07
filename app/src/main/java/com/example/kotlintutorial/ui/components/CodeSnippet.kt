package com.example.kotlintutorial.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlintutorial.ui.theme.CodeBackground
import com.example.kotlintutorial.ui.theme.CodeBorder
import com.example.kotlintutorial.ui.theme.CodeComment
import com.example.kotlintutorial.ui.theme.CodeDefault
import com.example.kotlintutorial.ui.theme.CodeKeyword
import com.example.kotlintutorial.ui.theme.CodeNumber
import com.example.kotlintutorial.ui.theme.CodeString
import com.example.kotlintutorial.ui.theme.CodeTextStyle
import com.example.kotlintutorial.ui.theme.CodeType
import com.example.kotlintutorial.ui.theme.JavaCoralLight
import com.example.kotlintutorial.ui.theme.KotlinVioletLight

enum class CodeLanguage(val label: String, val badgeColor: Color) {
    KOTLIN("Kotlin", KotlinVioletLight),
    JAVA("Java", JavaCoralLight),
}

private val TOKEN_REGEX = Regex(
    "//[^\\n]*|\"(?:\\\\.|[^\"\\\\])*\"|\\b(?:val|var|fun|data|class|object|sealed|interface|enum|when|if|else|return|null|true|false|suspend|async|await|launch|try|catch|final|public|private|static|void|new|throws|boolean|int|this|super|is|in|by|it)\\b|\\b[A-Z][A-Za-z0-9_]*\\b|\\b\\d+\\b",
)

private val KEYWORDS = setOf(
    "val", "var", "fun", "data", "class", "object", "sealed", "interface", "enum",
    "when", "if", "else", "return", "null", "true", "false", "suspend", "async",
    "await", "launch", "try", "catch", "final", "public", "private", "static",
    "void", "new", "throws", "boolean", "int", "this", "super", "is", "in", "by", "it",
)

private fun highlightCode(code: String): AnnotatedString = buildAnnotatedString {
    append(code)
    TOKEN_REGEX.findAll(code).forEach { match ->
        val token = match.value
        val color = when {
            token.startsWith("//") -> CodeComment
            token.startsWith("\"") -> CodeString
            token in KEYWORDS -> CodeKeyword
            token.first().isDigit() -> CodeNumber
            token.first().isUpperCase() -> CodeType
            else -> null
        }
        if (color != null) {
            addStyle(SpanStyle(color = color), match.range.first, match.range.last + 1)
        }
    }
}

/**
 * 언어 배지와 간단한 구문 강조를 포함한 컴팩트 코드 블록.
 */
@Composable
fun CodeSnippet(
    code: String,
    language: CodeLanguage,
    modifier: Modifier = Modifier,
) {
    val trimmed = remember(code) { code.trimIndent() }
    val highlighted = remember(trimmed) { highlightCode(trimmed) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = CodeBackground,
        border = BorderStroke(1.dp, CodeBorder),
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = language.badgeColor.copy(alpha = 0.16f),
                ) {
                    Text(
                        text = language.label,
                        color = language.badgeColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    )
                }
            }
            Text(
                text = highlighted,
                style = CodeTextStyle,
                color = CodeDefault,
                modifier = Modifier.horizontalScroll(rememberScrollState()),
            )
        }
    }
}
