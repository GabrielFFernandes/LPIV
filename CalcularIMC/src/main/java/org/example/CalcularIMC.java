package org.example;

public class CalcularIMC {

    public static String calcularIMC(double peso, double altura, char sexo) {
        double imc = peso / (altura * altura);

        if (sexo == 'F') {
            if (imc < 19.1) return "abaixo do peso";
            else if (imc < 25.8) return "Peso normal";
            else if (imc < 27.3) return "marginalmente acima do peso";
            else if (imc < 32.3) return "acima do peso ideal";
            else return "Obeso";
        } else if (sexo == 'M') {
            if (imc < 20.7) return "abaixo do peso";
            else if (imc < 26.4) return "Peso normal";
            else if (imc < 27.8) return "marginalmente acima do peso";
            else if (imc < 31.1) return "acima do peso ideal";
            else return "Obeso";
        } else {
            return "Sexo inválido";
        }
    }
}
