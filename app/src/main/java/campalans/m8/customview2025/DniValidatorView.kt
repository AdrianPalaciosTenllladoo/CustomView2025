package campalans.m8.customview2025

import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern


class DniValidatorView(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs),
    TextWatcher {


    var successColor: Int
    var errorColor: Int

    lateinit var tvErrorCode: TextView
    lateinit var etDni: EditText

    lateinit var CustomView:View

    init {
        inflate(context, R.layout.password_validator, this)

        tvErrorCode = findViewById<TextView>(R.id.tvErrorCode)
        etDni = findViewById<EditText>(R.id.etDni)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DniValidator)
        tvErrorCode.text = attributes.getString(R.styleable.DniValidator_textError)
        errorColor = attributes.getColor(R.styleable.DniValidator_underlineErrorColor, ContextCompat.getColor(context, R.color.green))
        successColor = attributes.getColor(R.styleable.DniValidator_underlineSuccessColor, ContextCompat.getColor(context, R.color.red))
        attributes.recycle()
        etDni.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {


        val pattern = Pattern.compile("\\b[0-9]{8}+[A-Za-z]\\b")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()
        val letras = "TRWAGMYFPDXBNJZSQVHLCKE"

        if (valid &&  letras[s.toString().take(8).toInt() % 23] == s.toString().last().uppercaseChar()) {
            tvErrorCode.visibility = View.INVISIBLE
            etDni.background.setColorFilter(successColor, PorterDuff.Mode.SRC_IN)
        } else {
            tvErrorCode.visibility = View.VISIBLE
            etDni.background.setColorFilter(errorColor, PorterDuff.Mode.SRC_IN)
        }
    }
}