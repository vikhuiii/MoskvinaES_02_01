package com.bignerdranch.android.moskvina_02_01

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import com.google.android.material.snackbar.Snackbar


class LoginFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val etLogin=view.findViewById<EditText>(R.id.etLogin)
        val etPassword=view.findViewById<EditText>(R.id.etPassword)
        val btnRegistry=view.findViewById<Button>(R.id.btnRegister)

        val prefs=requireContext().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val savedLogin=prefs.getString("login", "")
        val savedPass=prefs.getString("password", "")

        btnRegistry.setOnClickListener {
            val login=etLogin.text.toString().trim()
            val password=etPassword.text.toString().trim()

            if(login.isEmpty()||password.isEmpty()){
                val snackbar= Snackbar.make(view, "Введите логин и пароль", Snackbar.LENGTH_LONG)
                    .setAction("Ok"){}

            }
            else{
                if(savedLogin.isNullOrEmpty()){
                    prefs.edit().putString("login", login).putString("password", password).apply()
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, ShapeFragment())
                        .addToBackStack(null)
                        .commit()
                }

            }
        }
    }

}