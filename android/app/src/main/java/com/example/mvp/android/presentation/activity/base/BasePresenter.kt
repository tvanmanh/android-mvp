package com.example.mvp.android.presentation.activity.base

import io.reactivex.disposables.CompositeDisposable

open class BasePresenter(private var view: BaseInterface.View?) : BaseInterface.Presenter {
    val compositeDisposable = CompositeDisposable()

    override fun attachView() {
        // Logic to attach the view
    }

    override fun detachView() {
        view = null
    }

    override fun onViewReady() {
        // Logic to handle when the view is ready
    }

    override fun onDestroy() {
        // Logic to handle when the presenter is destroyed
        detachView()
        compositeDisposable.clear()
    }
}