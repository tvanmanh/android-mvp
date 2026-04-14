package com.example.mvp.android.presentation.activity.auth.signUp

import com.example.mvp.android.presentation.activity.base.BaseActivity
import com.example.mvp.android.presentation.activity.base.BasePresenter

interface SignUpAbstraction {
    abstract class View: BaseActivity<Presenter>() {
        abstract fun navigateToSignIn()
        abstract fun showErrorMessage(message: String)
    }

    abstract class Presenter(view: View?): BasePresenter(view) {
        abstract fun onSignUpButtonClicked(email: String, password: String, confirmPwd: String)
    }
}