package com.example.activity3jonathanausach;

import java.util.ArrayList;

public class Calc {
    ArrayList<Double> Valores = new ArrayList<Double>();
    ArrayList<Character> Operations = new ArrayList<Character>();

    //constructor vacio
    public Calc() {}

    public Boolean ComprobarCaracter(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }

        char[] Cara = text.toCharArray();
        char LastCaracter = Cara[Cara.length - 1];
        switch (LastCaracter) {
            case '+':
            case '-':
            case 'x':
            case '/':
            case ',':
                return false;
            default:
                return true;
        }
    }

    public String Resultado(String text) {
        //limpamos la lista por si acaso.
        Valores.clear();
        Operations.clear();
        //variables para el texto y salvar los nuemros
        char[] caracters = text.toCharArray();
        String MyFristNumber = "";
        //1. Rellenamos las listas con el texto que hemos escrito.
        for (char c: caracters){
           switch (c){
               case '+':
                   Valores.add(Double.parseDouble(MyFristNumber));
                   Operations.add(c);
                   MyFristNumber = "";
                   break;
               case '-':
                   Valores.add(Double.parseDouble(MyFristNumber));
                   Operations.add(c);
                   MyFristNumber = "";
                   break;
               case 'x':
                   Valores.add(Double.parseDouble(MyFristNumber));
                   Operations.add(c);
                   MyFristNumber = "";
                   break;
               case '/':
                   Valores.add(Double.parseDouble(MyFristNumber));
                   Operations.add(c);
                   MyFristNumber = "";
                   break;
               default:
                   MyFristNumber += c;
           }
        }
        if (Operations.isEmpty()) {
            return text; // Si no hay operadores, devolvemos el mismo número
        }
        if (!MyFristNumber.isEmpty()) {
            Valores.add(Double.parseDouble(MyFristNumber));
        }
        // 2. PASADA 1: Multiplicaciones y Divisiones
        int i = 0;
        while (i < Operations.size()) {
            char op = Operations.get(i);
            if (op == 'x' || op == '/') {
                double v1 = Valores.get(i);
                double v2 = Valores.get(i + 1);
                double res = (op == 'x') ? (v1 * v2) : (v1 / v2);

                // Actualizamos la lista con el resultado y eliminamos el operando usado
                Valores.set(i, res);
                Valores.remove(i + 1);
                Operations.remove(i);
            } else {
                i++; // Solo avanzamos si no hubo operación, para no saltarnos nada
            }
        }

        // 3. PASADA 2: Sumas y Restas
        double resultadoFinal = Valores.get(0);
        for (int j = 0; j < Operations.size(); j++) {
            char op = Operations.get(j);
            double v2 = Valores.get(j + 1);
            if (op == '+') resultadoFinal += v2;
            else if (op == '-') resultadoFinal -= v2;
        }
        if (resultadoFinal % 1 == 0) {
            return String.format("%.0f", resultadoFinal);
        } else {
            // Si tiene decimales, lo devolvemos tal cual (o limitado a X decimales)
            return String.valueOf(resultadoFinal);
        }
    }
}
