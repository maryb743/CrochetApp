package com.example.crochetapp.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.fragment.app.FragmentActivity
import com.example.crochetapp.authentication.BiometricHelper
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.crochetapp.viewmodel.ProjectViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.res.stringResource
import com.example.crochetapp.R
// Colour imports
import com.example.crochetapp.ui.theme.Jasmine
import com.example.crochetapp.ui.theme.TeaRose
import com.example.crochetapp.ui.theme.Oleander
import com.example.crochetapp.ui.theme.Willow
import com.example.crochetapp.ui.theme.Primula

@Composable
fun ProfileScreen(projectViewModel: ProjectViewModel) {

    //current activity for biometric authentication
    val context = LocalContext.current
    val activity = context as FragmentActivity

    //creates the biometric helper
    val biometricHelper = remember { BiometricHelper() }

    //stores if the user has authenticated
    var isAuthenticated by remember { mutableStateOf(false) }

    //authentication error messages
    var errorMessage by remember { mutableStateOf("") }

    //saved crochet projects
    val projects = projectViewModel.allProjects.collectAsState(
        initial = emptyList()
    ).value

    //calculates project statistics
    val totalProjects = projects.size

    val completedProjects = projects.count {

        it.status == "Completed"

    }

    val inProgressProjects = projects.count {

        it.status == "In Progress"
    }

//average progress of all projects
    val progress = if (totalProjects > 0) {

        projects.map { project ->

            if (project.totalRows > 0) {

                (project.completedRows.toFloat() / project.totalRows)
                    .coerceIn(0f, 1f)

            } else if (project.status == "Completed") {

                1f

            } else {

                0f

            }

        }.average().toFloat()

    } else {

        0f

    }

    val progressPercentage = (progress * 100).toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Jasmine)
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        if (!isAuthenticated) {

            Text(stringResource(R.string.profile_locked))

            Button(

                onClick = {

                    biometricHelper.authenticate(
                        activity = activity,
                        onSuccess = {

                            isAuthenticated = true
                            errorMessage = ""

                        },

                        onError = { error ->
                            errorMessage = error

                        }
                    )
                }
            ) {

                Text(stringResource(R.string.unlock_profile))

            }

            Text(errorMessage)

        } else {

            Text(

                text = stringResource(R.string.crochet_journey),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold

            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = stringResource(R.string.journey_subtitle),
                fontSize = 14.sp

            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(

                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)

            ) {

                StatisticCard(

                    title = stringResource(R.string.total_projects),
                    number = totalProjects,
                    modifier = Modifier.weight(1f)

                )

                StatisticCard(

                    title = stringResource(R.string.completed),
                    number = completedProjects,
                    modifier = Modifier.weight(1f)

                )

                StatisticCard(

                    title = stringResource(R.string.in_progress),
                    number = inProgressProjects,
                    modifier = Modifier.weight(1f)

                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(

                text = stringResource(R.string.overall_progress),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(stringResource(

                R.string.progress_percentage,
                progressPercentage

            ))

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
                color = Willow,
                trackColor = Primula
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.profile_message),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        }

        }



// Reusable card for displaying project statistics
@Composable
fun StatisticCard(
    title: String,
    number: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Primula
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = number.toString(),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = title,
                fontSize = 12.sp
            )
        }
    }
}