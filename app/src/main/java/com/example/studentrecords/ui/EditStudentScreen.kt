package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    var student by remember { mutableStateOf<Student?>(null) }
    var loading by remember { mutableStateOf(true) }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Load the record once, then prefill the fields
    LaunchedEffect(studentId) {
        val loaded = viewModel.getStudent(studentId)
        student = loaded
        if (loaded != null) {
            name = loaded.name
            course = loaded.course
            yearText = loaded.yearLevel.toString()
        }
        loading = false
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Edit Student") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when {
                loading -> CircularProgressIndicator()

                student == null -> {
                    Text("Student not found.")
                    OutlinedButton(onClick = onDone) { Text("Back") }
                }

                else -> {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = course,
                        onValueChange = { course = it },
                        label = { Text("Course") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = yearText,
                        onValueChange = { yearText = it },
                        label = { Text("Year level (1-5)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    error?.let {
                        Text(text = it, color = Color.Red)
                    }

                    Button(
                        onClick = {
                            val message = validateStudent(name, course, yearText)
                            if (message != null) {
                                error = message
                            } else {
                                viewModel.updateStudent(
                                    student!!.copy(
                                        name = name.trim(),
                                        course = course.trim(),
                                        yearLevel = yearText.trim().toInt()
                                    )
                                )
                                onDone()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Save") }

                    OutlinedButton(
                        onClick = onDone,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Cancel") }

                    Button(
                        onClick = { showDeleteDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Delete") }
                }
            }
        }
    }

    if (showDeleteDialog) {
        DeleteConfirmDialog(
            studentName = student?.name ?: name,
            onConfirm = {
                student?.let { viewModel.deleteStudent(it) }
                showDeleteDialog = false
                onDone()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}