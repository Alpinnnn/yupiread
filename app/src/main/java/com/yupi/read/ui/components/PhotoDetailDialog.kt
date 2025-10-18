package com.yupi.read.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.yupi.read.R
import com.yupi.read.data.models.Photo
import com.yupi.read.ui.theme.tokens.SemanticTokens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoDetailDialog(
    photo: Photo,
    availableTags: List<String>,
    onDismiss: () -> Unit,
    onSave: (title: String, tags: List<String>) -> Unit
) {
    var title by remember { mutableStateOf(photo.title) }
    var selectedTags by remember { mutableStateOf(photo.tags.toSet()) }
    var showTagInput by remember { mutableStateOf(false) }
    var newTag by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = SemanticTokens.Colors.surfacePrimary,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Edit Photo Details",
                        style = MaterialTheme.typography.headlineSmall,
                        color = SemanticTokens.Colors.textPrimary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = SemanticTokens.Colors.textSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Title input
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SemanticTokens.Colors.accentPrimary,
                        focusedLabelColor = SemanticTokens.Colors.accentPrimary
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Tags section
                Text(
                    text = "Tags",
                    style = MaterialTheme.typography.titleMedium,
                    color = SemanticTokens.Colors.textPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Selected tags
                if (selectedTags.isNotEmpty()) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(selectedTags.toList()) { tag ->
                            FilterChip(
                                selected = true,
                                onClick = { selectedTags = selectedTags - tag },
                                label = { Text(tag) },
                                trailingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Remove tag",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Available tags
                if (availableTags.isNotEmpty()) {
                    Text(
                        text = "Available Tags",
                        style = MaterialTheme.typography.bodySmall,
                        color = SemanticTokens.Colors.textSecondary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(availableTags.filter { it !in selectedTags }) { tag ->
                            FilterChip(
                                selected = false,
                                onClick = { selectedTags = selectedTags + tag },
                                label = { Text(tag) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add tag",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Add new tag
                if (showTagInput) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = newTag,
                            onValueChange = { newTag = it },
                            label = { Text("New Tag") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        IconButton(
                            onClick = {
                                if (newTag.isNotBlank()) {
                                    selectedTags = selectedTags + newTag.trim()
                                    newTag = ""
                                    showTagInput = false
                                }
                            }
                        ) {
                            Icon(Icons.Default.Check, "Add")
                        }
                        IconButton(onClick = { showTagInput = false; newTag = "" }) {
                            Icon(Icons.Default.Close, "Cancel")
                        }
                    }
                } else {
                    TextButton(
                        onClick = { showTagInput = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Create New Tag")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { onSave(title, selectedTags.toList()) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SemanticTokens.Colors.accentPrimary
                        )
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }
}
