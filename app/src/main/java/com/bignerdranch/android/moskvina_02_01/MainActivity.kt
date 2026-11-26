package com.bignerdranch.android.moskvina_02_01

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
       if(savedInstanceState==null){
           supportFragmentManager.beginTransaction()
               .replace(R.id.fragment_container, LoginFragment())
               .commit()
       }
    }
}