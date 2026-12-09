package com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer;

import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observable.WeatherObservable;

/**
 * Concrete observer that shows the current temperature.
 *
 * It registers itself with the subject in its constructor, so creating the
 * display is enough to start receiving updates.
 */
public class CurrentConditionDisplay implements WeatherObserver {

    public CurrentConditionDisplay(WeatherObservable weatherStation) {
        weatherStation.add(this);
    }

    @Override
    public void update(float temperature) {
        System.out.println("Current conditions: " + temperature + "°C");
    }
}
