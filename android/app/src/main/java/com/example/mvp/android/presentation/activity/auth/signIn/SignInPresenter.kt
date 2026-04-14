package com.example.mvp.android.presentation.activity.auth.signIn

import com.example.mvp.android.model.model.CredentialUser
import com.example.mvp.android.model.repository.AuthRepository
import com.example.mvp.android.model.repository.KeyValueDBRepository
import com.example.mvp.android.presentation.adapter.AuthAdapter
import com.example.mvp.android.presentation.adapter.CredentialUserAdapter
import javax.inject.Inject

class SignInPresenter @Inject constructor(private val view: SignInAbstraction.View,
                                          private val keyValueRepository: KeyValueDBRepository,
                                          private val authRepository: AuthRepository
): SignInAbstraction.Presenter(view) {
    override fun onSignInButtonClicked(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            view.showErrorMessage("Email and password are required")
            return
        }

        val context = view.applicationContext

        // Sign In
        val loginRequest = AuthAdapter.toLoginRequest(email, password)
        val disposable = authRepository.login(loginRequest,
            onSuccess = { response ->
                // Save user credentials
                val credentials = CredentialUserAdapter.toCredentialUser(
                    email,
                    response.userId,
                    response.token
                )
                keyValueRepository.saveUserCredentials(
                    context,
                   credentials
                )
                view.navigateToHome()
            },
            onError = { error ->
                view.showErrorMessage(error.message ?: "Sign In failed")
            }
        )
        disposable?.let {
            compositeDisposable.add(disposable)
        }
    }
}