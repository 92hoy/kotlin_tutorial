package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.components.PracticeCard
import com.example.kotlintutorial.ui.components.PracticeScaffold
import com.example.kotlintutorial.ui.components.ResultRow
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val OVERVIEW_TIP = JavaCompareTip(
    title = "코루틴 suspend vs Java 콜백/Executor",
    diffSummary = "비동기 코드를 콜백 중첩 없이 동기 코드처럼 위에서 아래로 읽히게 작성하며, 화면 종료 시 자동 취소됩니다.",
    kotlinCode = """
        scope.launch {
            val user = fetchUser() // suspend
            val posts = fetchPosts(user.id)
            showUi(posts) // 메인 스레드 안전
        }
    """,
    javaCode = """
        executor.execute(() -> {
            User user = fetchUser();
            List<Post> posts = fetchPosts(user.getId());
            mainHandler.post(() -> showUi(posts));
        });
    """,
)

private val PARALLEL_TIP = JavaCompareTip(
    title = "async/await 병렬 실행 vs CompletableFuture",
    diffSummary = "두 API를 동시에 호출해 소요 시간을 절반으로 줄이고, 하나가 취소되면 나머지 작업도 함께 정리됩니다.",
    kotlinCode = """
        coroutineScope {
            val a = async { fetchA() } // 700ms
            val b = async { fetchB() } // 700ms
            a.await() + b.await()      // 총 ~700ms
        }
    """,
    javaCode = """
        CompletableFuture<String> a = CompletableFuture.supplyAsync(this::fetchA);
        CompletableFuture<String> b = CompletableFuture.supplyAsync(this::fetchB);
        String result = a.thenCombine(b, (x, y) -> x + y).join();
    """,
)

@Composable
fun CoroutinePractice(onBack: () -> Unit) {
    val scope = rememberCoroutineScope()
    var activeJob by remember { mutableStateOf<Job?>(null) }
    var status by remember { mutableStateOf("버튼을 눌러 순차 실행과 병렬 실행의 시간 차이를 비교해 보세요.") }
    var elapsedText by remember { mutableStateOf("-") }
    val isRunning = activeJob?.isActive == true

    fun runTask(mode: String, block: suspend () -> String) {
        activeJob?.cancel()
        activeJob = scope.launch {
            val start = System.currentTimeMillis()
            status = "$mode 실행 중..."
            elapsedText = "측정 중..."
            try {
                val result = block()
                val elapsed = System.currentTimeMillis() - start
                status = "$mode 완료: $result"
                elapsedText = "${elapsed}ms"
            } catch (_: CancellationException) {
                status = "$mode 취소됨 (리소스 안전 정리)"
                elapsedText = "취소됨"
            } finally {
                activeJob = null
            }
        }
    }

    PracticeScaffold(
        title = "코루틴 기초",
        summary = "700ms 작업 2개를 순차 실행과 async 병렬 실행으로 돌려 보고, 중간 취소까지 직접 테스트해 보세요.",
        tags = listOf("suspend", "launch", "async / await", "Job.cancel()"),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "순차 vs 병렬 실행 테스트",
            subtitle = "각 작업 700ms 소요 · 순차는 ~1400ms, 병렬은 ~700ms",
            javaTip = PARALLEL_TIP,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FilledTonalButton(
                    onClick = {
                        runTask("순차 실행") {
                            delay(700)
                            val a = "프로필"
                            delay(700)
                            val b = "알림"
                            "$a + $b"
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) { Text("순차 실행") }

                Button(
                    onClick = {
                        runTask("async 병렬") {
                            coroutineScope {
                                val a = async { delay(700); "프로필" }
                                val b = async { delay(700); "알림" }
                                "${a.await()} + ${b.await()}"
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) { Text("병렬 실행") }
            }

            OutlinedButton(
                onClick = { activeJob?.cancel() },
                enabled = isRunning,
                modifier = Modifier.fillMaxWidth(),
            ) { Text("실행 중인 작업 취소 (job.cancel())") }

            if (isRunning) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
        }

        PracticeCard(
            title = "실행 상태",
            subtitle = "UI 스레드를 멈추지 않고 비동기 작업 진행",
        ) {
            ResultRow(expression = "상태", result = status)
            ResultRow(expression = "소요 시간", result = elapsedText)
        }
    }
}
