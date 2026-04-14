package com.example.mvp.android.presentation.activity.auth.signUp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import com.example.mvp.android.databinding.ActivitySignUpBinding
import com.example.mvp.android.model.dagger.DaggerSignUpComponent
import com.example.mvp.android.presentation.activity.auth.signIn.SignInActivity
import com.example.mvp.android.presentation.extension.hideKeyboard
import com.example.mvp.android.presentation.extension.showToast

class SignUpActivity : SignUpAbstraction.View() {
    private lateinit var binding: ActivitySignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        didClickSignUpButton()
        didClickOutSide()

        //Inject presenter
        val component  = DaggerSignUpComponent.builder().view(this).build()
        component.inject(this)
    }

    override fun navigateToSignIn() {
        val intent = Intent(this, SignInActivity::class.java)
        this.startActivity(intent)
        this.finish()
    }

    override fun showErrorMessage(message: String) {
        showToast(message)
    }

    private fun didClickSignUpButton() {
        binding.btnSignUp.setOnClickListener {
            hideKeyboard(it)
            val email = binding.edtEmail.getInputText().trim()
            val password = binding.edtPwd.getInputText().trim()
            val confirmPwd = binding.edtConfirmedPwd.getInputText().trim()
            (presenter as SignUpPresenter).onSignUpButtonClicked(email, password, confirmPwd)
        }
    }

    private fun didClickOutSide() {
        binding.main.setOnClickListener {
            hideKeyboard(it)
        }
    }
}