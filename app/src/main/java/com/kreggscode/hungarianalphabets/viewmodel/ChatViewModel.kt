package com.kreggscode.hungarianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.hungarianalphabets.data.api.ChatMessage
import com.kreggscode.hungarianalphabets.data.api.PollinationsAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun sendMessage(content: String) {
        if (content.isBlank()) return

        // Add user message
        _messages.value = _messages.value + ChatMessage("user", content)
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val response = aiService.sendMessage(content)
                _messages.value = _messages.value + ChatMessage("assistant", response)
            } catch (e: Exception) {
                _messages.value = _messages.value + ChatMessage(
                    "assistant",
                    "I apologize, but I encountered an error. Please try again."
                )
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearChat() {
        _messages.value = emptyList()
        aiService.clearHistory()
    }
}
