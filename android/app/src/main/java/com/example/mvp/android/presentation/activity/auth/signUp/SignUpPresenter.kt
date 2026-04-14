package com.example.mvp.android.presentation.activity.auth.signUp

import com.example.mvp.android.model.repository.AuthRepository
import com.example.mvp.android.presentation.adapter.AuthAdapter
import javax.inject.Inject

class SignUpPresenter @Inject constructor(val view: SignUpAbstraction.View,
                      private  val authRepository: AuthRepository
): SignUpAbstraction.Presenter(view) {
    override fun onSignUpButtonClicked(email: String, password: String, confirmPwd: String) {
        if (email.isEmpty() || password.isEmpty() || confirmPwd.isEmpty()) {
            view.showErrorMessage("All fields are required")
            return
        }

        if (password != confirmPwd) {
            view.showErrorMessage("Passwords do not match")
            return
        }

        // Sign Up
        val signUpRequest = AuthAdapter.toSignUpRequest(email, email, password)
        val disposable = authRepository.signUp(signUpRequest,
            onSuccess = {
                view.navigateToSignIn()
            },
            onError = { error ->
                view.showErrorMessage(error.message ?: "Sign Up failed")
            }
        )

        disposable?.let {
            compositeDisposable.add(disposable)
        }
    }
}