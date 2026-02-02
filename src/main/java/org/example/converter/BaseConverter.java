package org.example.converter;

public class BaseConverter implements TemperatureConverter {

    @Override
    public double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    @Override
    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }
}

