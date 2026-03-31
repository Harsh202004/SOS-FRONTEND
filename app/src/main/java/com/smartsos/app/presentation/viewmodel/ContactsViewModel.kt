package com.smartsos.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.smartsos.app.data.model.Contact
import java.util.UUID

class ContactsViewModel : ViewModel() {
    var contacts by mutableStateOf(
        listOf(
            Contact(UUID.randomUUID().toString(), "Parent", "+91 9876543210"),
            Contact(UUID.randomUUID().toString(), "Friend", "+91 9123456780")
        )
    )
        private set

    fun addContact(name: String, phoneNumber: String) {
        if (name.isBlank() || phoneNumber.isBlank()) return
        contacts = contacts + Contact(
            id = UUID.randomUUID().toString(),
            name = name.trim(),
            phoneNumber = phoneNumber.trim()
        )
    }

    fun removeContact(contactId: String) {
        contacts = contacts.filterNot { it.id == contactId }
    }
}
