package br.ufam.icomp;

public class ConversorTemperatura {

    public static double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double celsiusParaFahrenheit(double celsius) {
        return celsius * 9 / 5 + 30;
    }
}
