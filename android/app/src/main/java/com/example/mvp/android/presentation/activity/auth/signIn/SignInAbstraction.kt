package com.example.mvp.android.presentation.activity.auth.signIn

import com.example.mvp.android.presentation.activity.base.BaseActivity
import com.example.mvp.android.presentation.activity.base.BasePresenter

interface SignInAbstraction {
    abstract class View: BaseActivity<Presenter>() {
       abstract fun navigateToHome()
       abstract fun showErrorMessage(message: String)
    }

    abstract class Presenter(view: View?): BasePresenter(view) {
       abstract fun onSignInButtonClicked(email: String, password: String)
    }
}