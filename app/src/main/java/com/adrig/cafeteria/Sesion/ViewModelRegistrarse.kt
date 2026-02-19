package com.adrig.cafeteria.Sesion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class ViewModelRegistrarse : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    private val _authState = MutableStateFlow<AuthenticationState>(AuthenticationState.Idle)
    val authState: StateFlow<AuthenticationState> = _authState

    fun registrarse(email: String, password: String) {
        viewModelScope.launch {
            try {
                _authState.value = AuthenticationState.Loading
                auth.createUserWithEmailAndPassword(email, password).await()
                _authState.value = AuthenticationState.Success
            } catch (e: Exception) {
                _authState.value = AuthenticationState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun iniciarSesion(email: String, password: String) {
        viewModelScope.launch {
            try {
                _authState.value = AuthenticationState.Loading
                auth.signInWithEmailAndPassword(email, password).await()
                _authState.value = AuthenticationState.Success
            } catch (e: Exception) {
                _authState.value = AuthenticationState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}

sealed class AuthenticationState {
    object Idle : AuthenticationState()
    object Loading : AuthenticationState()
    object Success : AuthenticationState()
    data class Error(val message: String) : AuthenticationState()
}