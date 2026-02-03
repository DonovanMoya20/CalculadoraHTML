/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadora.modelo;

/**
 *
 * @author moyac
 */
public class Calculadora {
    private int numero1;        
    private int numero2;        
    private String operacion;
    private double resultado;   
    

    public Calculadora(int numero1, int numero2, String operacion) {
        this.numero1 = numero1;
        this.numero2 = numero2;
        this.operacion = operacion;
        this.resultado = calcular();
    }
    

    private double calcular() {
        double result = 0;
        
        switch (operacion.toLowerCase()) {
            case "suma":
                result = numero1 + numero2;
                break;
            case "resta":
                result = numero1 - numero2;
                break;
            case "multiplicacion":
                result = numero1 * numero2;
                break;
            case "division":
                if (numero2 != 0) {
                    result = (double) numero1 / numero2;  // Conversión a double para división exacta
                } else {
                    throw new ArithmeticException("No se puede dividir entre cero");
                }
                break;
            default:
                throw new IllegalArgumentException("Operación no válida");
        }
        
        return result;
    }
    
    public String MostrarResultado() {
        String simbolo = obtenerSimbolo();
        
        String resultadoFormateado;
        if (resultado == (int) resultado) {
            resultadoFormateado = String.valueOf((int) resultado);
        } else {
            resultadoFormateado = String.valueOf(resultado);
        }
        
        return "Operación: " + numero1 + " " + simbolo + " " + numero2 + " = " + resultadoFormateado;
    }
    

    private String obtenerSimbolo() {
        switch (operacion.toLowerCase()) {
            case "suma":
                return "+";
            case "resta":
                return "-";
            case "multiplicacion":
                return "×";
            case "division":
                return "÷";
            default:
                return "?";
        }
    }
}
