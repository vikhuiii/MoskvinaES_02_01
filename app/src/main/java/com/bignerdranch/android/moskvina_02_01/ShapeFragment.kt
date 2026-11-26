package com.bignerdranch.android.moskvina_02_01

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import kotlin.math.PI
import kotlin.math.sqrt

class ShapeFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_shape, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinner=view.findViewById<Spinner>(R.id.spinnerShape)
        val ivShape=view.findViewById<ImageView>(R.id.ivShape)
        val layoutTriangle=view.findViewById<LinearLayout>(R.id.layoutTriangle)
        val layoutCircle=view.findViewById<LinearLayout>(R.id.layoutCircle)
        val btnCalculate=view.findViewById<Button>(R.id.btnCalculate)

        val shapes=arrayOf("Треугольник", "Круг")
        val adapter= ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, shapes)
        spinner.adapter=adapter

        spinner.onItemSelectedListener=object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if(position==0) {
                    layoutTriangle.visibility = View.VISIBLE
                    layoutCircle.visibility = View.GONE
                }
                else{
                    layoutTriangle.visibility = View.GONE
                    layoutCircle.visibility = View.VISIBLE
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }
        }
        btnCalculate.setOnClickListener {
            var resultText=""
            if(spinner.selectedItemPosition==0){
                val a =view.findViewById<EditText>(R.id.etSideA).text.toString().toDoubleOrNull()
                val b =view.findViewById<EditText>(R.id.etSideB).text.toString().toDoubleOrNull()
                val c =view.findViewById<EditText>(R.id.etSideC).text.toString().toDoubleOrNull()

                if(a!=null&&b!=null&&c!=null){
                    val p=a+b+c
                    resultText="Результат = $p"
                }
                else{
                    Toast.makeText(requireContext(), "Заполните все поля", Toast.LENGTH_LONG).show()

                }
            }
            else{
                val s=view.findViewById<EditText>(R.id.etArea).text.toString().toDoubleOrNull()

                if(s!=null){
                    var r= sqrt(s/ PI)
                    resultText="Результат = $r"
                }
                else{
                    Toast.makeText(requireContext(), "Заполните все поля", Toast.LENGTH_LONG).show()

                }

                val resultFragment= ResultFragment()
                val bandle= Bundle()
                bandle.putString("result", resultText)
                resultFragment.arguments=bandle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, resultFragment)
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}