package com.atta.expensetracker.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.google.accompanist.permissions.*

@Composable
fun PermissionHandler(
    permission: String,
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit = {}
) {
    val context = LocalContext.current
    var showRationale by remember { mutableStateOf(false) }

    val permissionState = rememberPermissionState(permission) { isGranted ->
        if (isGranted) {
            onPermissionGranted()
        } else {
            onPermissionDenied()
        }
    }

    LaunchedEffect(Unit) {
        if (!permissionState.status.isGranted) {
            permissionState.launchPermissionRequest()
        }
    }

    if (showRationale) {
        AlertDialog(
            onDismissRequest = { showRationale = false },
            title = { Text("Permission Required") },
            text = { 
                Text(
                    when (permission) {
                        android.Manifest.permission.RECORD_AUDIO -> 
                            "Microphone permission is required for voice input functionality."
                        android.Manifest.permission.READ_SMS -> 
                            "SMS permission is required to automatically detect bank transactions."
                        else -> "This permission is required for the app to function properly."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showRationale = false
                        permissionState.launchPermissionRequest()
                    }
                ) {
                    Text("Grant Permission")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRationale = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun MultiplePermissionsHandler(
    permissions: List<String>,
    onAllPermissionsGranted: () -> Unit,
    onPermissionDenied: () -> Unit = {}
) {
    val context = LocalContext.current
    var showRationale by remember { mutableStateOf(false) }

    val permissionState = rememberMultiplePermissionsState(permissions) { permissionResults ->
        val allGranted = permissionResults.values.all { it }
        if (allGranted) {
            onAllPermissionsGranted()
        } else {
            onPermissionDenied()
        }
    }

    LaunchedEffect(Unit) {
        if (!permissionState.allPermissionsGranted) {
            permissionState.launchMultiplePermissionRequest()
        }
    }

    if (showRationale) {
        AlertDialog(
            onDismissRequest = { showRationale = false },
            title = { Text("Permissions Required") },
            text = { 
                Text("This app requires microphone and SMS permissions to provide voice input and automatic expense detection features.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showRationale = false
                        permissionState.launchMultiplePermissionRequest()
                    }
                ) {
                    Text("Grant Permissions")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRationale = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}