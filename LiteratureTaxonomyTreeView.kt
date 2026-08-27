package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.LiteratureTreeNode
import com.example.data.model.TreeNodeType
import com.example.ui.theme.PolishCardLight
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate50
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900

@Composable
fun LiteratureTaxonomyTreeView(
    rootNode: LiteratureTreeNode,
    language: AppLanguage,
    onSelectWork: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isTa = language == AppLanguage.TA
    var searchQuery by remember { mutableStateOf("") }
    
    // Track expanded state for node IDs. Expand root and main branches by default
    val expandedMap = remember {
        mutableStateMapOf<String, Boolean>().apply {
            put(rootNode.id, true)
            rootNode.children.forEach { branch ->
                put(branch.id, true)
                branch.children.forEach { sub ->
                    // For Ettuthokai and Pathupattu, keep expanded initially
                    put(sub.id, true)
                }
            }
        }
    }

    val expandAll = {
        fun expandRec(node: LiteratureTreeNode) {
            expandedMap[node.id] = true
            node.children.forEach { expandRec(it) }
        }
        expandRec(rootNode)
    }

    val collapseAll = {
        expandedMap.clear()
        expandedMap[rootNode.id] = true
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("literature_taxonomy_tree")
    ) {
        // Hierarchy Banner & Controls Header
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PolishSlate900),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(PolishGold.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoStories,
                            contentDescription = null,
                            tint = PolishGold,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = AppStrings.tr(language, "tree_view_title"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = AppStrings.tr(language, "tree_view_subtitle"),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Search inside tree
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            AppStrings.tr(language, "tree_search_placeholder"),
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 13.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search tree",
                            tint = PolishGold,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Clear",
                                    tint = Color.White.copy(alpha = 0.7f),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White.copy(alpha = 0.08f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.05f),
                        focusedBorderColor = PolishGold,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.15f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Expand / Collapse All Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = expandAll) {
                        Icon(
                            imageVector = Icons.Default.ExpandMore,
                            contentDescription = null,
                            tint = PolishGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = AppStrings.tr(language, "expand_all"),
                            color = PolishGold,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    TextButton(onClick = collapseAll) {
                        Icon(
                            imageVector = Icons.Default.ExpandLess,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.7f),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = AppStrings.tr(language, "collapse_all"),
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Render Tree Branches
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            rootNode.children.forEach { branch ->
                TaxonomyBranchNode(
                    node = branch,
                    level = 1,
                    language = language,
                    searchQuery = searchQuery,
                    expandedMap = expandedMap,
                    onToggleExpand = { id ->
                        expandedMap[id] = !(expandedMap[id] ?: false)
                    },
                    onSelectWork = onSelectWork
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun TaxonomyBranchNode(
    node: LiteratureTreeNode,
    level: Int,
    language: AppLanguage,
    searchQuery: String,
    expandedMap: Map<String, Boolean>,
    onToggleExpand: (String) -> Unit,
    onSelectWork: (String) -> Unit
) {
    val isTa = language == AppLanguage.TA
    val isExpanded = expandedMap[node.id] ?: true
    val matchesSearch = searchQuery.isBlank() ||
            node.titleTa.contains(searchQuery, ignoreCase = true) ||
            node.titleEn.contains(searchQuery, ignoreCase = true) ||
            node.descriptionTa.contains(searchQuery, ignoreCase = true) ||
            node.descriptionEn.contains(searchQuery, ignoreCase = true) ||
            node.children.any { child ->
                child.titleTa.contains(searchQuery, ignoreCase = true) ||
                child.titleEn.contains(searchQuery, ignoreCase = true) ||
                child.children.any { grand ->
                    grand.titleTa.contains(searchQuery, ignoreCase = true) ||
                    grand.titleEn.contains(searchQuery, ignoreCase = true)
                }
            }

    if (!matchesSearch && searchQuery.isNotBlank()) {
        return
    }

    val iconVector: ImageVector = when (node.iconName) {
        "auto_stories" -> Icons.Default.AutoStories
        "library_books" -> Icons.Default.LibraryBooks
        "balance" -> Icons.Default.Balance
        "account_balance" -> Icons.Default.AccountBalance
        "temple_hindu" -> Icons.Default.TempleHindu
        else -> Icons.Default.MenuBook
    }

    val branchColor = Color(node.colorHex)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (level == 1) PolishSlate50 else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (level == 1) 2.dp else 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (level == 1) 1.5.dp else 1.dp,
                color = if (level == 1) branchColor.copy(alpha = 0.35f) else PolishSlate400.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Branch Header Clickable Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpand(node.id) }
                    .padding(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(branchColor.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconVector,
                        contentDescription = null,
                        tint = branchColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isTa) node.titleTa else node.titleEn,
                            style = if (level == 1) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )

                        // Pill badge with count info
                        val countLabel = if (isTa) node.countInfoTa else node.countInfoEn
                        if (countLabel.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = branchColor.copy(alpha = 0.1f)
                            ) {
                                Text(
                                    text = countLabel,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = branchColor,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    val desc = if (isTa) node.descriptionTa else node.descriptionEn
                    if (desc.isNotBlank()) {
                        Text(
                            text = desc,
                            style = MaterialTheme.typography.bodySmall,
                            color = PolishSlate700,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                val rotation by animateFloatAsState(targetValue = if (isExpanded) 180f else 0f)
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = branchColor,
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(rotation)
                )
            }

            // Children list animated
            AnimatedVisibility(
                visible = isExpanded || searchQuery.isNotBlank(),
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = if (level == 1) 16.dp else 12.dp, end = 12.dp, bottom = 12.dp)
                ) {
                    node.children.forEach { child ->
                        if (child.nodeType == TreeNodeType.WORK) {
                            TaxonomyWorkLeaf(
                                workNode = child,
                                language = language,
                                onSelectWork = onSelectWork
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                        } else {
                            TaxonomyBranchNode(
                                node = child,
                                level = level + 1,
                                language = language,
                                searchQuery = searchQuery,
                                expandedMap = expandedMap,
                                onToggleExpand = onToggleExpand,
                                onSelectWork = onSelectWork
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TaxonomyWorkLeaf(
    workNode: LiteratureTreeNode,
    language: AppLanguage,
    onSelectWork: (String) -> Unit
) {
    val isTa = language == AppLanguage.TA
    val workId = workNode.workId ?: return

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = PolishCardLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelectWork(workId) }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(PolishCrimson)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isTa) workNode.titleTa else workNode.titleEn,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate900
                )

                val countInfo = if (isTa) workNode.countInfoTa else workNode.countInfoEn
                if (countInfo.isNotBlank()) {
                    Text(
                        text = countInfo,
                        style = MaterialTheme.typography.bodySmall,
                        color = PolishSlate700,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(6.dp),
                color = PolishCrimson.copy(alpha = 0.08f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = AppStrings.tr(language, "explore_work"),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishCrimson
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = PolishCrimson,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}
