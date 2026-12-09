package com.systemdesign.designpatterns.behavioral.observer.weatherstation;

import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observable.WeatherStation;
import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer.CurrentConditionDisplay;
import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer.ForecastDisplay;

/**
 * Client.
 *
 * Wires one subject to several observers, then changes the temperature a few
 * times. Each change fans out to every registered display automatically.
 */
public class WeatherStationApp {

    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        // Each display registers itself with the station in its constructor.
        new CurrentConditionDisplay(weatherStation);
        new ForecastDisplay(weatherStation);

        System.out.println("--- temperature set to 25 ---");
        weatherStation.setTemperature(25);

        System.out.println("--- temperature is still 25 ---");
        weatherStation.setTemperature(25);

        System.out.println("--- temperature set to 27 ---");
        weatherStation.setTemperature(27);

        System.out.println("--- temperature set to 24 ---");
        weatherStation.setTemperature(24);
    }
}
