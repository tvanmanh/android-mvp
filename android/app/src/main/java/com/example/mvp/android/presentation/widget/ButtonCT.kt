package com.example.mvp.android.presentation.widget

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.AttributeSet
import android.util.TypedValue
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.AppCompatButton
import com.example.mvp.android.R

@RequiresApi(Build.VERSION_CODES.O)
class ButtonCT(
    context: Context,
    attrs: AttributeSet? = null,
) : AppCompatButton(context, attrs) {

    init {
        // Set background drawable
        background = context.getDrawable(R.drawable.shape_button)

        // Set text size in SP
        this.setTextSize(TypedValue.COMPLEX_UNIT_PX, resources.getDimension(R.dimen.d16_sp))
        // Note: getDimension returns pixels, so you might prefer setTextSize in SP using getDimensionPixelSize, or specify in `sp`

        // Set text color
        setTextColor(context.getColor(R.color.blue_main))

        // Set font typeface
        this.typeface = resources.getFont(R.font.lato_bold)
    }
}