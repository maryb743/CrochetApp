package com.example.crochetapp.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.crochetapp.data.local.ProjectEntity
import com.example.crochetapp.ui.theme.Jasmine
import com.example.crochetapp.ui.theme.Willow
import androidx.compose.ui.res.stringResource
import com.example.crochetapp.R
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
@Composable
fun AddProjectForm(
    existingProject: ProjectEntity? = null,
    onDismiss: () -> Unit,
    onSave: (ProjectEntity) -> Unit,
    onDelete: () -> Unit = {}
) {

//stores new or existing project details
    var name by remember {

        mutableStateOf(existingProject?.name ?: "")

    }

    var description by remember {

        mutableStateOf(existingProject?.description ?: "")

    }

    var yarn by remember {

        mutableStateOf(existingProject?.yarn ?: "")

    }

    var hookSize by remember {

        mutableStateOf(existingProject?.hookSize ?: "")
    }

    var status by remember {

        mutableStateOf(existingProject?.status ?: "In Progress")
    }

    //stores the row progress
    var completedRows by remember {

        mutableStateOf(existingProject?.completedRows?.toString() ?: "0")

    }

    var totalRows by remember {

        mutableStateOf(existingProject?.totalRows?.toString() ?: "0")

    }

//converts the row values to integers
    val completed = completedRows.toIntOrNull() ?: 0
    val total = totalRows.toIntOrNull() ?: 0

//calculates the project progress
    val progress = if (total > 0) {
        (completed.toFloat() / total).coerceIn(0f, 1f)
    } else {
        0f
    }

    val progressPercentage = (progress * 100).toInt()

    AlertDialog(

        onDismissRequest = onDismiss,
        containerColor = Jasmine,

        title = {
            Text(
                if (existingProject == null)
                    stringResource(R.string.new_crochet_project)
                else
                    stringResource(R.string.edit_crochet_project)
            )
        },
        text = {
            Column(

                modifier = Modifier.verticalScroll(
                    rememberScrollState()

                ),

                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {

                OutlinedTextField(

                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(R.string.project_name)) }

                )

                OutlinedTextField(

                    value = description,
                    onValueChange = { description = it },
                    label = { Text(stringResource(R.string.description)) }

                )

                OutlinedTextField(

                    value = yarn,
                    onValueChange = { yarn = it },
                    label = { Text(stringResource(R.string.yarn)) }

                )

                OutlinedTextField(

                    value = hookSize,
                    onValueChange = { hookSize = it },
                    label = { Text(stringResource(R.string.hook_size)) }

                )

                OutlinedTextField(

                    value = status,
                    onValueChange = { status = it },
                    label = { Text(stringResource(R.string.status)) }

                )

                //input for the total number of rows
                OutlinedTextField(

                    value = totalRows,
                    onValueChange = { totalRows = it },
                    label = { Text(stringResource(R.string.total_rows)) },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )

                )

                //number of completed rows
                OutlinedTextField(

                    value = completedRows,
                    onValueChange = { completedRows = it },
                    label = { Text(stringResource(R.string.completed_rows)) },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )

                )

                //current project progress
                Text(
                    stringResource(
                        R.string.progress_percentage,
                        progressPercentage
                    )
                )

                LinearProgressIndicator(

                    progress = { progress },
                    modifier = Modifier.fillMaxWidth(),
                    color = Willow

                )
            }
        },

        confirmButton = {

            Button(

                enabled = name.isNotBlank() &&
                        totalRows.toIntOrNull() != null &&
                        completedRows.toIntOrNull() != null &&
                        total >= 0 &&
                        completed >= 0 &&
                        completed <= total,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Willow

                ),
                onClick = {

                    onSave(

                        ProjectEntity(

                            id = existingProject?.id ?: 0,
                            name = name.trim(),
                            description = description,
                            yarn = yarn,
                            hookSize = hookSize,

                            //reference: GenAi see prompt(s) (06) in report
                            status = if (total > 0) {

                                if (completed == total) "Completed"
                                else "In Progress"

                            } else {

                                status

                            },

                            completedRows = completed,
                            totalRows = total

                        )
                    )
                }
            ) {

                Text(stringResource(R.string.save_project))
            }
        },

        dismissButton = {
            Row {

                //only displays delete button when editing
                if (existingProject != null) {
                    TextButton(onClick = onDelete) {
                        Text(
                            stringResource(R.string.delete),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                TextButton(onClick = onDismiss) {
                    Text(stringResource(R.string.cancel))
                }
            }
        }
    )
}