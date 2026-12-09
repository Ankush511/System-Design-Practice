package com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer;

import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observable.WeatherObservable;

/**
 * Concrete observer that forecasts a trend by comparing each new temperature
 * with the previous one.
 *
 * Shows that different observers can react to the SAME update in completely
 * different ways — the subject doesn't need to know any of this.
 */
public class ForecastDisplay implements WeatherObserver {

    private Float lastTemperature; // null until the first update

    public ForecastDisplay(WeatherObservable weatherStation) {
        weatherStation.add(this);
    }

    @Override
    public void update(float temperature) {
        String forecast;
        if (lastTemperature == null) {
            forecast = "collecting data...";
        } else if (temperature > lastTemperature) {
            forecast = "warmer soon";
        } else if (temperature < lastTemperature) {
            forecast = "cooler soon";
        } else {
            forecast = "no change expected";
        }
        System.out.println("Forecast: " + forecast);
        lastTemperature = temperature;
    }
}
