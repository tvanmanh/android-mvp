package com.example.mvp.android.model.services.rest.task

import com.example.mvp.android.model.services.rest.RestAPIClient
import io.reactivex.Completable
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import retrofit2.Retrofit

open abstract class BaseRestCompletable {
    private val TAG = "BaseRestCompletable"

    fun run(): Completable? {
        return getAPI(RestAPIClient.getClient())
            ?.subscribeOn(Schedulers.io())
            ?.observeOn(AndroidSchedulers.mainThread())
    }

    abstract fun getAPI(retrofit: Retrofit?): Completable?

}