package com.example.santepriceindex.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.santepriceindex.data.VendorUser
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    
    private val _user = MutableStateFlow(auth.currentUser)
    val user = _user.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun signUp(
        vendorName: String,
        shopName: String,
        marketLocation: String,
        email: String,
        password: String
    ) {
        if (vendorName.isBlank() || shopName.isBlank() || marketLocation.isBlank() || email.isBlank() || password.isBlank()) {
            _error.value = "All fields are required"
            return
        }
        _isLoading.value = true
        _error.value = null
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val firebaseUser = auth.currentUser
                val vendorUser = VendorUser(
                    uid = firebaseUser?.uid ?: "",
                    vendorName = vendorName,
                    shopName = shopName,
                    marketLocation = marketLocation,
                    email = email
                )
                
                // Save additional details to Firestore
                firestore.collection("vendors").document(vendorUser.uid).set(vendorUser)
                    .addOnCompleteListener { firestoreTask ->
                        _isLoading.value = false
                        if (firestoreTask.isSuccessful) {
                            _user.value = firebaseUser
                            Log.d("Auth", "SignUp and Firestore Save Success")
                        } else {
                            handleError(firestoreTask.exception)
                        }
                    }
            } else {
                _isLoading.value = false
                handleError(task.exception)
            }
        }
    }

    fun signIn(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _error.value = "Email and password cannot be empty"
            return
        }
        _isLoading.value = true
        _error.value = null
        auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            _isLoading.value = false
            if (task.isSuccessful) {
                _user.value = auth.currentUser
                Log.d("Auth", "SignIn Success")
            } else {
                handleError(task.exception)
            }
        }
    }

    private fun handleError(exception: Exception?) {
        val errorMessage = when (exception) {
            is FirebaseAuthException -> "Firebase Error: ${exception.message}"
            else -> exception?.message ?: "Unknown Error"
        }
        _error.value = errorMessage
        Log.e("Auth", "Operation Failed", exception)
    }

    fun signOut() {
        auth.signOut()
        _user.value = null
    }
}
