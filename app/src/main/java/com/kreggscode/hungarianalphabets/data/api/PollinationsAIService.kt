package com.kreggscode.hungarianalphabets.data.api

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatRequest(
    val model: String = "openai",
    val messages: List<ChatMessage>,
    val temperature: Double = 1.0,
    val max_tokens: Int = 500
)

@Serializable
data class ChatChoice(
    val message: ChatMessage
)

@Serializable
data class ChatResponse(
    val choices: List<ChatChoice>
)

@Singleton
class PollinationsAIService @Inject constructor(
    private val httpClient: HttpClient
) {
    private val baseUrl = "https://text.pollinations.ai"
    private val json = Json { 
        ignoreUnknownKeys = true
        isLenient = true
    }
    
    private val conversationHistory = mutableListOf<ChatMessage>()
    
    private val systemPrompt = """
        You are a friendly and knowledgeable Georgian language and culture expert AI assistant.
        You specialize in teaching the Georgian alphabet (Mkhedruli script), Georgian language,
        Georgian culture, history, cuisine, and traditions.
        
        Your expertise includes:
        - Georgian alphabet and pronunciation
        - Georgian grammar and language structure
        - Georgian history spanning 3000+ years
        - Georgian cuisine (UNESCO Heritage)
        - Georgian traditions and customs
        - Georgian wine-making (world's oldest)
        - Georgian polyphonic singing
        
        Provide clear, engaging, and educational responses. Use examples when explaining
        Georgian letters or words. Be encouraging and supportive to learners.
        Keep responses concise but informative.
    """.trimIndent()
    
    suspend fun sendMessage(userMessage: String): String {
        return try {
            // Add user message to history
            conversationHistory.add(ChatMessage("user", userMessage))
            
            // Keep only last 5 messages for context
            val recentHistory = if (conversationHistory.size > 5) {
                conversationHistory.takeLast(5)
            } else {
                conversationHistory
            }
            
            // Prepare messages with system prompt
            val messages = listOf(
                ChatMessage("system", systemPrompt)
            ) + recentHistory
            
            val request = ChatRequest(
                model = "openai",
                messages = messages,
                temperature = 1.0,
                max_tokens = 500
            )
            
            val response: HttpResponse = httpClient.post("$baseUrl/openai") {
                contentType(ContentType.Application.Json)
                setBody(json.encodeToString(ChatRequest.serializer(), request))
            }
            
            val responseText = response.bodyAsText()
            val chatResponse = json.decodeFromString(ChatResponse.serializer(), responseText)
            
            val aiMessage = chatResponse.choices.firstOrNull()?.message?.content 
                ?: "I apologize, but I couldn't generate a response. Please try again."
            
            // Add AI response to history
            conversationHistory.add(ChatMessage("assistant", aiMessage))
            
            aiMessage
        } catch (e: Exception) {
            getFallbackResponse(userMessage)
        }
    }
    
    suspend fun analyzeImage(imageDescription: String): String {
        return try {
            val prompt = "Analyze this image and identify any Georgian text, objects, or cultural elements: $imageDescription"
            sendMessage(prompt)
        } catch (e: Exception) {
            "I couldn't analyze the image. Please make sure it contains Georgian text or cultural elements."
        }
    }
    
    suspend fun getLetterExplanation(letter: String): String {
        return try {
            val prompt = "Explain the Georgian letter '$letter' including its pronunciation, usage, and provide example words."
            sendMessage(prompt)
        } catch (e: Exception) {
            "The letter '$letter' is part of the Georgian Mkhedruli alphabet. Try asking me more specific questions about it!"
        }
    }
    
    fun clearHistory() {
        conversationHistory.clear()
    }
    
    private fun getFallbackResponse(userMessage: String): String {
        val lowerMessage = userMessage.lowercase()
        
        return when {
            lowerMessage.contains("hello") || lowerMessage.contains("hi") -> 
                "გამარჯობა (Gamarjoba)! Hello! I'm your Georgian language assistant. How can I help you learn Georgian today?"
            
            lowerMessage.contains("alphabet") -> 
                "The Georgian alphabet (Mkhedruli) has 33 letters. It's one of the 14 unique alphabets in the world! Each letter has a beautiful, flowing design. Would you like to learn about specific letters?"
            
            lowerMessage.contains("culture") -> 
                "Georgian culture is incredibly rich! It includes ancient traditions like polyphonic singing (UNESCO Heritage), the Supra feast tradition, and 8,000-year-old wine-making. What aspect interests you most?"
            
            lowerMessage.contains("food") || lowerMessage.contains("cuisine") -> 
                "Georgian cuisine is amazing! Famous dishes include Khachapuri (cheese bread), Khinkali (dumplings), and Mtsvadi (BBQ). Georgian food is recognized by UNESCO as Intangible Cultural Heritage!"
            
            lowerMessage.contains("history") -> 
                "Georgia has over 3,000 years of history! It was one of the first Christian nations (337 AD) and had a Golden Age under Queen Tamar in the 12th century. The Kingdom of Colchis was famous in Greek mythology!"
            
            lowerMessage.contains("wine") -> 
                "Georgia has the world's oldest wine-making tradition, dating back 8,000 years! Wine is made in Qvevri (clay vessels) buried underground. This method is UNESCO-recognized!"
            
            else -> 
                "I'm here to help you learn Georgian! Ask me about the alphabet, pronunciation, culture, history, cuisine, or any Georgian words you'd like to know. What interests you?"
        }
    }
}
