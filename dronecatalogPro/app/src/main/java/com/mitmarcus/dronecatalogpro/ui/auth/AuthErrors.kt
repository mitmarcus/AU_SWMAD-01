package com.mitmarcus.dronecatalogpro.ui.auth

import com.google.firebase.FirebaseException
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

// Short messages for sign in / sign up errors.
// Weak password goes first, it is also an invalid credentials error.
fun authErrorMessage(e: FirebaseException): String = when (e) {
    is FirebaseAuthWeakPasswordException -> "Password is too weak. Use at least 6 characters"
    is FirebaseAuthUserCollisionException -> "An account with this email already exists"
    is FirebaseAuthInvalidCredentialsException ->
        if (e.errorCode == "ERROR_INVALID_EMAIL") "That email address is not valid"
        else "Wrong email or password"
    is FirebaseAuthInvalidUserException -> "No account found with this email"
    is FirebaseNetworkException -> "No internet connection. Check your connection and try again"
    is FirebaseTooManyRequestsException -> "Too many attempts. Wait a moment and try again"
    else -> "Something went wrong. Please try again"
}
