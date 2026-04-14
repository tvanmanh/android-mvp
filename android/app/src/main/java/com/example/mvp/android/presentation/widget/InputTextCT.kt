package com.example.mvp.android.presentation.widget

import android.content.Context
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.RelativeLayout
import android.widget.Toast
import com.example.mvp.android.R
import com.example.mvp.android.databinding.CustomInputTextBinding

class InputTextCT(context: Context, attrs: AttributeSet): RelativeLayout(context, attrs) {
    interface OnForgotListener {
        fun clickForgot(view: View)
    }

    enum class INPUT_VIEW_TYPE(value: Int) {
        NORMAL(0),
        EMAIL_ACTION(1),
        EMAIL_INPUT(2),
        PASSWORD_ACTION(3),
        PASSWORD_INPUT(4),
        PHONE(5)
    }

    private var isShowPass = false
    private lateinit var binding:CustomInputTextBinding

    /**
     * Custom input text view that allows for different types of input fields such as normal, email, password, and phone.
     * It provides functionality to show/hide password, set error messages, and handle input formatting.
     */
    init {
        binding = CustomInputTextBinding.inflate(LayoutInflater.from(context), this, true)
        context.theme.obtainStyledAttributes(attrs, R.styleable.InputTextCT, 0, 0).apply {
            try {
                initType(INPUT_VIEW_TYPE.entries[getInt(R.styleable.InputTextCT_type, 0)])
                setTitle(getString(R.styleable.InputTextCT_title))
                setHint(getString(R.styleable.InputTextCT_hint))
                setActionText(getString(R.styleable.InputTextCT_action_text))
                setErrorMessage(getString(R.styleable.InputTextCT_error_message))
            } finally {
                recycle()
            }
        }

        // Set IME options if specified
        context.theme.obtainStyledAttributes(attrs, R.styleable.ReturnActionEditText, 0, 0).apply {
            try {
                binding.edtInput.imeOptions = getInt(R.styleable.ReturnActionEditText_returnAction, 0)
            } finally {
                recycle()
            }
        }
        handleTextFocus();
    }

    private fun handleTextFocus() {
        binding.edtInput.setOnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                // Move focus to next EditText
                binding.edtInput.requestFocus()
                true // consume the action
            } else {
                false
            }
        }
    }

    /**
     * Initialize the input view type based on the provided INPUT_VIEW_TYPE enum.
     * This method sets the visibility of action buttons and configures the input field accordingly.
     */
    private fun initType(type: INPUT_VIEW_TYPE) {
        when (type) {
            INPUT_VIEW_TYPE.NORMAL -> {
                binding.btnAction.visibility = View.GONE
                binding.tvAction.visibility = View.GONE
            }
            INPUT_VIEW_TYPE.PASSWORD_ACTION -> {
                binding.edtInput.transformationMethod = PasswordTransformationMethod.getInstance();
                binding.tvAction.visibility = View.VISIBLE
                binding.btnAction.visibility = View.VISIBLE
                handleShowHidePass()
            }
            INPUT_VIEW_TYPE.PASSWORD_INPUT -> {
                binding.edtInput.transformationMethod = PasswordTransformationMethod.getInstance();
                binding.tvAction.visibility = View.GONE
                binding.btnAction.visibility = View.VISIBLE
                handleShowHidePass()
            }
            INPUT_VIEW_TYPE.EMAIL_ACTION -> {
                binding.btnAction.visibility = View.GONE
            }
            INPUT_VIEW_TYPE.EMAIL_INPUT -> {
                binding.tvAction.visibility = View.GONE
                binding.btnAction.visibility = View.GONE
            }
            INPUT_VIEW_TYPE.PHONE -> {
                handlePhoneNumberFormatter()
                binding.edtInput.inputType = InputType.TYPE_CLASS_NUMBER
                binding.btnAction.visibility = View.GONE
                binding.tvAction.visibility = View.GONE
            }
        }
    }

    private fun handleShowHidePass() {
//        btnAction.isEnabled = false
//        btnAction.visibility = View.GONE
        binding.btnAction.setOnClickListener {
            isShowPass = !isShowPass
            if (isShowPass) {
                binding.edtInput.transformationMethod = HideReturnsTransformationMethod.getInstance()
                binding.btnAction.setImageResource(R.drawable.ic_eye_vi)
            } else {
                binding.edtInput.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.btnAction.setImageResource(R.drawable.ic_eye_cross)
            }
            binding.edtInput.setSelection( binding.edtInput.text.length)
        }

        binding.edtInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun afterTextChanged(editable: Editable) {
                if ( binding.edtInput.getText().toString().isEmpty()) {
//                    btnAction.isEnabled = false
//                    btnAction.visibility = View.GONE
                } else {
                    binding.btnAction.isEnabled = true
                    binding.btnAction.visibility = View.VISIBLE
                }
            }
        })
    }

    private fun handlePhoneNumberFormatter() {
        binding.edtInput.addTextChangedListener(PhoneTextFormatter( binding.edtInput, "+1 (###) ###-####"))
    }

    fun setOnForgotListener(listener: OnForgotListener) {
        binding.tvAction.setOnClickListener {
            listener.clickForgot(it)
        }
    }

    fun setErrorMessage(msg: String?) {
        binding.tvError.visibility = View.INVISIBLE
        binding.edtInput.setBackgroundResource(R.drawable.shape_input_text)
        msg?.let {
            binding.tvError.visibility = View.VISIBLE
            binding.tvError.text = it
        }
        if (msg?.isNotEmpty() == true) {
            binding.edtInput.setBackgroundResource(R.drawable.shape_input_text_error)
        }
    }

    fun setErrorBackground(isError: Boolean) {
        if(isError) {
            binding.edtInput.setBackgroundResource(R.drawable.shape_input_text_error)
        } else {
            binding.edtInput.setBackgroundResource(R.drawable.shape_input_text)
        }
    }

    fun setHint(hint: String?) {
        hint?.let {
            binding.edtInput.hint = it
        }
    }

    fun setTitle(title: String?) {
        title?.let {
            binding.tvTitle.text = it
        }
    }

    fun setActionText(txt: String?) {
        txt?.let {
            binding.tvAction.text = it
        }
    }

    fun setText(text: String?) {
        text?.let {
            binding.edtInput.setText(it)
        }
    }

    fun getInputText(): String {
        return binding.edtInput.text.toString()
    }
}