package dev.gliss.ui

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ContactsDirectoryTab(
    contacts: List<ContactDirectoryEntry>,
    contactPhotos: ContactNames?,
    hasPermission: Boolean,
    query: String,
    searching: Boolean,
    topPadding: Dp,
    compact: Boolean,
    permissionDescription: String,
    onRequestPermission: () -> Unit,
    onOpenContact: (ContactDirectoryEntry) -> Unit,
    trailingAction: (@Composable (ContactDirectoryEntry) -> Unit)? = null,
    listState: LazyListState = rememberLazyListState(),
) {
    val colours = MaterialTheme.colorScheme
    val type = MaterialTheme.typography

    val filtered = remember(contacts, query) {
        if (query.isBlank()) contacts
        else contacts.filter {
            it.name.contains(query, ignoreCase = true) || it.number.contains(query, ignoreCase = true)
        }
    }
    val grouped = remember(filtered) {
        filtered.groupBy { entry ->
            entry.name.firstOrNull()?.uppercaseChar()?.takeIf(Char::isLetter)?.toString() ?: "#"
        }.toSortedMap(compareBy<String> { if (it == "#") 1 else 0 }.thenBy { it })
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize().navigationBarsPadding(),
        contentPadding = PaddingValues(start = 21.dp, end = 21.dp, top = topPadding, bottom = 112.dp),
    ) {
        item(key = "contacts-heading") {
            Text(
                "Contacts",
                style = type.displaySmall,
                color = colours.onBackground,
                modifier = Modifier.padding(start = 3.dp, bottom = 22.dp).semantics { heading() },
            )
        }
        if (!hasPermission) {
            item(key = "contacts-permission") {
                Column(
                    Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(colours.surface.copy(alpha = 0.56f))
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text("Browse your contacts", style = type.titleMedium, color = colours.onBackground)
                    Text(
                        permissionDescription,
                        style = type.bodyMedium,
                        color = colours.onSurfaceVariant,
                    )
                    Button(onClick = onRequestPermission, shape = GlassPill) {
                        Text("Allow Contacts")
                    }
                }
            }
            return@LazyColumn
        }
        item(key = "contacts-count") {
            Row(
                Modifier.fillMaxWidth().padding(start = 7.dp, end = 7.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    if (searching) "Matching contacts" else "All contacts",
                    color = colours.onSurfaceVariant,
                    style = type.labelMedium,
                )
                Text(filtered.size.toString(), color = colours.onSurfaceVariant, style = type.labelMedium)
            }
        }
        if (filtered.isEmpty()) {
            item(key = "contacts-empty") {
                Text(
                    if (searching) "No matching contacts" else "No contacts found",
                    color = colours.onBackground,
                    style = type.titleMedium,
                    modifier = Modifier.padding(12.dp),
                )
            }
        } else {
            grouped.forEach { (section, entries) ->
                item(key = "section-$section") {
                    Text(
                        section,
                        color = colours.primary,
                        style = type.labelMedium,
                        modifier = Modifier.padding(start = 10.dp, top = 12.dp, bottom = 6.dp).semantics { heading() },
                    )
                }
                items(entries, key = { "${it.contactId}:${it.number}" }) { entry ->
                    val photo = key(contactPhotos, entry.photoUri) {
                        val loaded by produceState<Bitmap?>(null) {
                            value = entry.photoUri?.let { contactPhotos?.photo(it) }
                        }
                        loaded
                    }
                    GlissRowCard(
                        onClick = { onOpenContact(entry) },
                    ) {
                        AvatarCircle(
                            avatarKey = entry.number,
                            title = entry.name,
                            photo = photo,
                            modifier = Modifier.size(46.dp),
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                entry.name,
                                color = colours.onBackground,
                                style = type.titleMedium,
                                maxLines = if (compact) 2 else 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                entry.number,
                                color = colours.onSurfaceVariant,
                                style = type.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        if (trailingAction != null) {
                            Spacer(Modifier.width(8.dp))
                            trailingAction(entry)
                        }
                    }
                    Spacer(Modifier.height(5.dp))
                }
            }
        }
    }
}
