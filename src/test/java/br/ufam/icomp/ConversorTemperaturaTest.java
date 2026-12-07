package br.ufam.icomp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConversorTemperaturaTest {

    private static final double DELTA = 0.001;

    @Test
    void fahrenheitParaCelsiusNoPontoDeCongelamento() {
        assertEquals(0.0, ConversorTemperatura.fahrenheitParaCelsius(32), DELTA);
    }

    @Test
    void fahrenheitParaCelsiusNoPontoDeEbulicao() {
        assertEquals(100.0, ConversorTemperatura.fahrenheitParaCelsius(212), DELTA);
    }

    @Test
    void celsiusParaFahrenheitNoPontoDeCongelamento() {
        assertEquals(32.0, ConversorTemperatura.celsiusParaFahrenheit(0), DELTA);
    }

    @Test
    void celsiusParaFahrenheitNoPontoDeEbulicao() {
        assertEquals(212.0, ConversorTemperatura.celsiusParaFahrenheit(100), DELTA);
    }

    @Test
    void menosQuarentaEhIgualNasDuasEscalas() {
        assertEquals(-40.0, ConversorTemperatura.fahrenheitParaCelsius(-40), DELTA);
        assertEquals(-40.0, ConversorTemperatura.celsiusParaFahrenheit(-40), DELTA);
    }
}
