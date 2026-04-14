package com.example.mvp.android.presentation.activity.auth.signIn

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import com.example.mvp.android.presentation.activity.main.MainActivity
import com.example.mvp.android.databinding.ActivitySignInBinding
import com.example.mvp.android.model.dagger.DaggerSignInComponent
import com.example.mvp.android.presentation.activity.auth.signUp.SignUpActivity
import com.example.mvp.android.presentation.extension.hideKeyboard
import com.example.mvp.android.presentation.extension.showToast

class SignInActivity : SignInAbstraction.View() {
    private lateinit var binding: ActivitySignInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Inject presenter
        val component  = DaggerSignInComponent.builder().view(this).build()
        component.inject(this)

        registerViewListeners()

        super.onCreate(savedInstanceState)
    }

    override fun navigateToHome() {
        startActivity(
            Intent(this, MainActivity::class.java)
        )
        finish()
    }

    override fun showErrorMessage(message: String) {
        showToast(message)
    }

    private fun registerViewListeners() {
        // Sign In button click listener
        didClickSignInButton()

        // Sign Up text click listener
        didClickSignUpText()
    }

    private fun didClickSignInButton() {
        //hide keyboard
        binding.btnSignIn.setOnClickListener {
            hideKeyboard(it)
            val email = binding.edtEmail.getInputText().trim()
            val password = binding.edtPassword.getInputText().trim()
            presenter?.onSignInButtonClicked(email, password)
        }
    }

    private fun didClickSignUpText() {
        binding.tvSignUp.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}