package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
 * 컬렉션 연산 실습에 쓰는 예시 작업 데이터.
 * 실습 화면에서 filter, map, groupBy를 적용해 보는 대상임.
 */
private data class SampleTask(
    val title: String,
    val tag: String,
    val priority: Int,
)

/** 실습용 고정 작업 목록. 태그별로 묶이도록 UI, 네트워크, 테스트 작업을 섞어 둠. */
private val SAMPLE_TASKS = listOf(
    SampleTask("로그인 화면 구현", "UI", 3),
    SampleTask("API 예외 처리", "네트워크", 5),
    SampleTask("다크 모드 적용", "UI", 2),
    SampleTask("토큰 갱신 로직", "네트워크", 4),
    SampleTask("단위 테스트 작성", "테스트", 4),
)

/** 화면 상단 "Java 비교" 팝오버 내용. stream()/collect()와 Kotlin 컬렉션 함수 비교. */
private val OVERVIEW_TIP = JavaCompareTip(
    title = "Kotlin 컬렉션 vs Java Stream",
    diffSummary = "Kotlin은 stream()이나 collect(Collectors.toList()) 없이 List에서 바로 filter/map/groupBy를 체이닝합니다.",
    kotlinCode = """
        tasks
            .filter { it.priority >= 3 }
            .map { it.title }
    """,
    javaCode = """
        tasks.stream()
            .filter(t -> t.getPriority() >= 3)
            .map(Task::getTitle)
            .collect(Collectors.toList());
    """,
)

/** groupBy 카드의 Java 비교 팝오버 내용. Collectors.groupingBy와 비교. */
private val GROUP_BY_TIP = JavaCompareTip(
    title = "groupBy 한 줄 vs Collectors.groupingBy",
    diffSummary = "키를 뽑는 람다만 넘기면 Map<K, List<V>>로 즉시 묶어 줍니다.",
    kotlinCode = "val byTag = tasks.groupBy { it.tag }",
    javaCode = """
        Map<String, List<Task>> byTag = tasks.stream()
            .collect(Collectors.groupingBy(Task::getTag));
    """,
)

/**
 * 컬렉션 연산 실습 화면. 태그를 골라 filter, map, groupBy 결과가 바로 바뀌는 걸 확인한다.
 *
 * Kotlin 포인트: List에 바로 filter, map을 이어 붙인다. Java처럼 stream()으로 바꾸고
 * collect()로 되돌릴 필요가 없음.
 *
 * @param onBack 뒤로 가기 버튼을 눌렀을 때 호출된다.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CollectionPractice(onBack: () -> Unit) {
    var minPriority by remember { mutableFloatStateOf(2f) }
    var selectedTag by remember { mutableStateOf("전체") }
    val tags = listOf("전체", "UI", "네트워크", "테스트")

    val filtered = SAMPLE_TASKS
        .filter { selectedTag == "전체" || it.tag == selectedTag }
        .filter { it.priority >= minPriority.toInt() }
    val titles = filtered.map { "${it.title}(P${it.priority})" }
    val grouped = filtered.groupBy { it.tag }

    PracticeScaffold(
        title = "컬렉션 연산",
        summary = "태그와 최소 우선순위를 조절하며 filter, map, groupBy가 즉시 계산되는 과정을 확인해 보세요.",
        tags = listOf("filter", "map", "groupBy", "it"),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "필터 조건",
            subtitle = "최소 우선순위: P${minPriority.toInt()} 이상",
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                tags.forEach { tag ->
                    FilterChip(
                        selected = selectedTag == tag,
                        onClick = { selectedTag = tag },
                        label = { Text(tag) },
                    )
                }
            }
            Slider(
                value = minPriority,
                onValueChange = { minPriority = it },
                valueRange = 1f..5f,
                steps = 3,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = "원본 ${SAMPLE_TASKS.size}건 → 필터 결과 ${filtered.size}건",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        PracticeCard(
            title = "연산 결과",
            subtitle = "stream() / collect() 없이 바로 체이닝",
        ) {
            ResultRow(
                expression = "filtered.map { it.title }",
                result = if (titles.isEmpty()) "(조건에 맞는 항목 없음)" else titles.joinToString(", "),
                javaTip = OVERVIEW_TIP,
            )
            ResultRow(
                expression = "filtered.groupBy { it.tag }",
                result = if (grouped.isEmpty()) {
                    "{}"
                } else {
                    grouped.entries.joinToString("\n") { (k, v) -> "$k: ${v.size}건 (${v.joinToString { it.title }})" }
                },
                javaTip = GROUP_BY_TIP,
            )
        }
    }
}
