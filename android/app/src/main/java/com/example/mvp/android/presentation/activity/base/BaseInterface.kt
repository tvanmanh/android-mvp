package com.example.mvp.android.presentation.activity.base

interface BaseInterface {
    interface View {
        fun showLoading()
        fun hideLoading()
        fun showError(message: String)
        fun showMessage(message: String)
    }

    interface Presenter {
        fun attachView()
        fun detachView()
        fun onViewReady()
        fun onDestroy()
    }
}