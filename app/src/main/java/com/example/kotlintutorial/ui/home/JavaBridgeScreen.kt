package com.example.kotlintutorial.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.AppFooter
import com.example.kotlintutorial.ui.components.JavaCompareChip
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.theme.CodeTextStyle

private data class BridgeItem(
    val topic: String,
    val javaWay: String,
    val kotlinWay: String,
    val tip: JavaCompareTip,
)

private val BRIDGE_ITEMS = listOf(
    BridgeItem(
        topic = "Null 체크",
        javaWay = "if (x != null) x.len() else 0",
        kotlinWay = "x?.length ?: 0",
        tip = JavaCompareTip(
            title = "Null 안전 호출 & 엘비스",
            diffSummary = "중첩 if문 없이 한 줄로 null 안전 접근과 기본값 지정을 끝냅니다.",
            kotlinCode = "val len = name?.length ?: 0",
            javaCode = "int len = (name != null) ? name.length() : 0;",
        ),
    ),
    BridgeItem(
        topic = "모델 클래스",
        javaWay = "POJO + getter/equals/toString",
        kotlinWay = "data class User(val name: String)",
        tip = JavaCompareTip(
            title = "data class 한 줄 선언",
            diffSummary = "생성자, getter, equals, hashCode, toString, copy까지 컴파일러가 자동 생성합니다.",
            kotlinCode = "data class User(val id: Long, val name: String)",
            javaCode = """
                public final class User {
                    private final long id;
                    private final String name;
                    // 생성자, getter, equals, hashCode 직접 작성
                }
            """,
        ),
    ),
    BridgeItem(
        topic = "유틸 메서드",
        javaWay = "StringUtils.isEmail(str)",
        kotlinWay = "str.isEmail()",
        tip = JavaCompareTip(
            title = "확장 함수 vs *Utils 클래스",
            diffSummary = "정적 유틸 클래스 대신 기존 타입의 메서드처럼 자연스럽게 호출합니다.",
            kotlinCode = "fun String.isEmail() = contains(\"@\")\nval ok = text.isEmail()",
            javaCode = "boolean ok = StringUtils.isEmail(text);",
        ),
    ),
    BridgeItem(
        topic = "객체 초기화",
        javaWay = "intent.putExtra(...) 반복",
        kotlinWay = "Intent(...).apply { putExtra(...) }",
        tip = JavaCompareTip(
            title = "apply 스코프 함수",
            diffSummary = "안드로이드 Intent·View 초기화 시 변수명을 반복하지 않고 블록으로 묶습니다.",
            kotlinCode = """
                val intent = Intent(ctx, Next::class.java).apply {
                    putExtra("id", 1)
                }
            """,
            javaCode = """
                Intent intent = new Intent(ctx, Next.class);
                intent.putExtra("id", 1);
            """,
        ),
    ),
    BridgeItem(
        topic = "비동기 처리",
        javaWay = "Executor + Handler 콜백",
        kotlinWay = "suspend fun + launch / async",
        tip = JavaCompareTip(
            title = "코루틴 vs 스레드·콜백",
            diffSummary = "비동기 로직을 위에서 아래로 읽히게 쓰고, 화면 종료 시 자동 취소합니다.",
            kotlinCode = """
                scope.launch {
                    val data = fetchData() // suspend
                    render(data)
                }
            """,
            javaCode = """
                executor.execute(() -> {
                    Data data = fetchData();
                    mainHandler.post(() -> render(data));
                });
            """,
        ),
    ),
)

/**
 * Java 안드로이드 관용 표현을 Kotlin으로 빠르게 대응해 보는 미니 치트시트 탭.
 */
@Composable
fun JavaBridgeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(key = "header") {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Java → Kotlin 한눈에 치트시트",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "각 항목의 '코드 비교'를 누르면 짧은 툴팁으로 바로 비교할 수 있습니다.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        items(BRIDGE_ITEMS, key = { it.topic }) { item ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = item.topic,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        JavaCompareChip(tip = item.tip, label = "코드 비교")
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "Java   : ${item.javaWay}",
                                style = CodeTextStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = "Kotlin : ${item.kotlinWay}",
                                style = CodeTextStyle,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }
        }

        item(key = "footer") {
            AppFooter()
        }
    }
}
