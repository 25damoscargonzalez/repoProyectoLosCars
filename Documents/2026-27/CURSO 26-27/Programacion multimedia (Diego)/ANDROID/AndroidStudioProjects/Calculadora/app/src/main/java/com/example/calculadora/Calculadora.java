package com.example.calculadora;

import android.util.Log;

public class Calculadora {
    //atributos
    private String num1;
    private String num2;
    private char operacion;

    //Constructor
    public Calculadora() {
        num1 = num2;
        num2 = "";
    }
    public void meterNumero(int num) {
        this.num2 += num;
    }

    public void meterComa() {
        if (!this.num2.contains(".")) {
            this.num2 += ".";
        }
  ;  }

    //Setters y getters
    public void setNum1(String num1) {
        this.num1 = num1;
    }

    public void setNum2(String num2) {
        this.num2 = num2;
    }

    public void setOperacion(char operacion) {
        this.operacion = operacion;
    }

    public String getNum1() {
        return num1;
    }

    public String getNum2() {
        return num2;
    }

    public char getOperacion() {
        return operacion;
    }

    public void operacion(char op) {
        operacion = op;
        num1 = num2;
        num2 = "";
    }

    public void igual() {
        double num1 = Double.parseDouble(this.num1);
        Log.d("CLASE CALC", "num1: " + num1);
        double num2 = Double.parseDouble(this.num2);
        Log.d("CLASE CALC", "num2: " + num2);
        switch (operacion) {
            case '+':
                Log.d("CLASE CALC" , String.valueOf(num1 + num2));
                this.num2 = String.valueOf(num1 + num2);
                break;
            case '-':
                this.num2 = String.valueOf(num1 - num2);
                break;
            case '*':
                this.num2 = String.valueOf(num1 * num2);
                break;
            case '/':
                this.num2 = String.valueOf(num1 / num2);
                break;
        }
    }

    public void borrar() {
        this.num1 = "";
        this.num2 = "";
        this.operacion = ' ';
    }



}
