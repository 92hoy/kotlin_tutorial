package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.components.PracticeCard
import com.example.kotlintutorial.ui.components.PracticeScaffold
import com.example.kotlintutorial.ui.components.ResultRow

/**
 * data class 실습에 쓰는 사용자 모델.
 *
 * Kotlin 포인트: 한 줄 선언으로 equals, hashCode, toString, copy, componentN이 생긴다.
 */
data class UserProfile(
    val name: String,
    val level: Int,
    val role: String,
)

/** 화면 상단 "Java 비교" 팝오버 내용. POJO와 data class 비교. */
private val OVERVIEW_TIP = JavaCompareTip(
    title = "data class vs Java POJO",
    diffSummary = "data class 한 줄이면 getter, equals, hashCode, toString, copy까지 컴파일러가 자동 생성합니다. Java는 수십 줄 보일러플레이트가 필요합니다.",
    kotlinCode = """
        data class UserProfile(
            val name: String,
            val level: Int,
            val role: String,
        )
    """,
    javaCode = """
        public final class UserProfile {
            private final String name;
            private final int level;
            // 생성자, getter, equals, hashCode, toString 직접 작성
        }
    """,
)

/** copy 카드의 Java 비교 팝오버 내용. */
private val COPY_TIP = JavaCompareTip(
    title = "불변 객체 copy() vs 새 객체 생성",
    diffSummary = "원본을 수정하지 않고 바꾸고 싶은 프로퍼티만 이름 인자로 지정해 새 인스턴스를 만듭니다.",
    kotlinCode = "val next = user.copy(level = user.level + 1)",
    javaCode = "UserProfile next = new UserProfile(user.getName(), user.getLevel() + 1, user.getRole());",
)

/** 구조 분해 카드의 Java 비교 팝오버 내용. */
private val DESTRUCTURE_TIP = JavaCompareTip(
    title = "구조 분해 선언 vs getter 나열",
    diffSummary = "프로퍼티를 선언 순서대로 여러 변수에 한 번에 꺼낼 수 있습니다.",
    kotlinCode = "val (name, level, role) = user",
    javaCode = """
        String name = user.getName();
        int level = user.getLevel();
        String role = user.getRole();
    """,
)

/** == 와 === 비교 카드의 Java 비교 팝오버 내용. */
private val EQUALS_TIP = JavaCompareTip(
    title = "== 값 비교 vs Java equals()",
    diffSummary = "Kotlin의 ==는 내부적으로 equals()를 호출합니다. 참조 주소 비교는 ===를 씁니다.",
    kotlinCode = """
        val sameValue = (origin == copied) // true (equals)
        val sameRef = (origin === copied)  // false (참조)
    """,
    javaCode = """
        boolean sameValue = origin.equals(copied); // true
        boolean sameRef = (origin == copied);      // false
    """,
)

/**
 * data class 실습 화면. copy로 값을 바꾸고 구조 분해, ==, === 결과를 비교한다.
 *
 * @param onBack 뒤로 가기 버튼을 눌렀을 때 호출된다.
 */
@Composable
fun DataClassPractice(onBack: () -> Unit) {
    val origin = remember { UserProfile(name = "민수", level = 1, role = "Android") }
    var current by remember { mutableStateOf(origin) }
    var nameInput by remember { mutableStateOf(origin.name) }

    val (name, level, role) = current

    PracticeScaffold(
        title = "Data Class",
        summary = "원본 객체를 유지한 채 copy()로 값을 바꾸고, 구조 분해와 == 값 비교를 직접 확인해 보세요.",
        tags = listOf("data class", "copy()", "구조 분해", "== vs ==="),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "copy()로 불변 상태 업데이트",
            subtitle = "이름을 바꾸거나 레벨을 올려도 원본은 그대로 유지됩니다",
            javaTip = COPY_TIP,
        ) {
            OutlinedTextField(
                value = nameInput,
                onValueChange = {
                    nameInput = it
                    current = current.copy(name = it)
                },
                label = { Text("이름 (name)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = { current = current.copy(level = current.level + 1) },
                    modifier = Modifier.weight(1f),
                ) { Text("레벨 +1") }
                FilledTonalButton(
                    onClick = {
                        current = origin
                        nameInput = origin.name
                    },
                    modifier = Modifier.weight(1f),
                ) { Text("초기화") }
            }
        }

        PracticeCard(
            title = "자동 생성 기능 확인",
            subtitle = "toString · 구조 분해 · 값/참조 비교",
        ) {
            ResultRow(
                expression = "origin.toString()",
                result = origin.toString(),
            )
            ResultRow(
                expression = "current.toString()",
                result = current.toString(),
            )
            ResultRow(
                expression = "val (name, level, role) = current",
                result = "name=$name, level=$level, role=$role",
                javaTip = DESTRUCTURE_TIP,
            )
            ResultRow(
                expression = "origin == current / origin === current",
                result = "값 비교(==): ${origin == current}  |  참조(===): ${origin === current}",
                javaTip = EQUALS_TIP,
            )
        }
    }
}
