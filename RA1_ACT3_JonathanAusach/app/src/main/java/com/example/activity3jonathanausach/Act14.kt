package com.example.activity3jonathanausach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Act14 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act14res)

        val calculadora = Calc();

        val MyTexto = findViewById<TextView>(R.id.MyTextCalc)
        val MyNumer0 = findViewById<Button>(R.id.number0)
        val MyNumer1 = findViewById<Button>(R.id.number1)
        val MyNumer2 = findViewById<Button>(R.id.number2)
        val MyNumer3 = findViewById<Button>(R.id.number3)
        val MyNumer4 = findViewById<Button>(R.id.number4)
        val MyNumer5 = findViewById<Button>(R.id.number5)
        val MyNumer6 = findViewById<Button>(R.id.number6)
        val MyNumer7 = findViewById<Button>(R.id.Number7)
        val MyNumer8 = findViewById<Button>(R.id.Number8)
        val MyNumer9 = findViewById<Button>(R.id.number9)
        val MyDivison = findViewById<Button>(R.id.CaracterDivison)
        val MyMult = findViewById<Button>(R.id.CaracterMulti)
        val MyResta = findViewById<Button>(R.id.CaracterResta)
        val MySuma = findViewById<Button>(R.id.CaracterSuma)
        val MyComa = findViewById<Button>(R.id.CaracterComa)
        val Result = findViewById<Button>(R.id.CaracterIgual)

        val Delete = findViewById<ImageButton>(R.id.DeleteCaracter)
        val Clear = findViewById<Button>(R.id.ResetValors)

        MyNumer0.setOnClickListener { MyTexto.append(MyNumer0.text)}
        MyNumer1.setOnClickListener { MyTexto.append(MyNumer1.text)}
        MyNumer2.setOnClickListener { MyTexto.append(MyNumer2.text)}
        MyNumer3.setOnClickListener { MyTexto.append(MyNumer3.text)}
        MyNumer4.setOnClickListener { MyTexto.append(MyNumer4.text)}
        MyNumer5.setOnClickListener { MyTexto.append(MyNumer5.text) }
        MyNumer6.setOnClickListener { MyTexto.append(MyNumer6.text) }
        MyNumer7.setOnClickListener { MyTexto.append(MyNumer7.text) }
        MyNumer8.setOnClickListener { MyTexto.append(MyNumer8.text) }
        MyNumer9.setOnClickListener { MyTexto.append(MyNumer9.text) }
        //condicones especiales para que el usario no la lie
        MyDivison.setOnClickListener {
            if (calculadora.ComprobarCaracter(MyTexto.text.toString()))
                MyTexto.append(MyDivison.text)
        }
        MyMult.setOnClickListener {
            if (calculadora.ComprobarCaracter(MyTexto.text.toString()))
                MyTexto.append(MyMult.text)
        }
        MyResta.setOnClickListener {
            if (calculadora.ComprobarCaracter(MyTexto.text.toString()))
                MyTexto.append(MyResta.text)
        }
        MySuma.setOnClickListener {
            if (calculadora.ComprobarCaracter(MyTexto.text.toString()))
                MyTexto.append(MySuma.text)
        }
        MyComa.setOnClickListener {
            if (calculadora.ComprobarCaracter(MyTexto.text.toString()))
                MyTexto.append(MyComa.text)
        }
        Result.setOnClickListener {
            MyTexto.text = calculadora.Resultado(MyTexto.text.toString())
        }

        Delete.setOnClickListener {
            MyTexto.text = MyTexto.text.dropLast(1)
        }
        Clear.setOnClickListener {
            MyTexto.text = ""
        }

        val ReturnButton = findViewById<Button>(R.id.ReturnAct14)
        ReturnButton.setOnClickListener {
            val ReturnMain = Intent(this,MainActivity::class.java)
            startActivity(ReturnMain)
        }
    }
}