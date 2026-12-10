package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P1.3: كلاس الحالة بقيم افتراضية
data class PlannerUiState(
    val greeting: String = "Welcome, Buthainah",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0
)

// P1.4: الشاشة الأساسية (Stateless)
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isAllDone = uiState.completedTasks >= uiState.totalTasks

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} done",
            style = MaterialTheme.typography.titleMedium
        )

        Button(
            onClick = onCompleteTask,
            enabled = !isAllDone
        ) {
            Text(if (isAllDone) "All Tasks Done!" else "Mark Task Done")
        }
    }
}

// P1.6: الـ Route الذي يملك الحالة ويحدثها بـ copy
@Composable
fun PlannerHomeRoute() {
    var uiState by remember {
        mutableStateOf(PlannerUiState(completedTasks = 3, totalTasks = 7))
    }

    PlannerHomeScreen(
        uiState = uiState,
        onCompleteTask = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        }
    )
}

// P1.5: المعاينة الأولى (لم يُنجز شيء بعد)
@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerEmptyPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 0, totalTasks = 7),
            onCompleteTask = {}
        )
    }
}

// P1.5: المعاينة الثانية (تم إنجاز كل المهام)
@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 7, totalTasks = 7),
            onCompleteTask = {}
        )
    }
}

