package com.systemdesign.designpatterns.behavioral.observer.weatherstation.observable;

import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer.WeatherObserver;

/**
 * Subject (Observable) interface.
 *
 * Knows how to register, remove and notify observers. It deliberately depends
 * only on the WeatherObserver interface, not on any concrete display, so new
 * displays can be added without changing this contract.
 */
public interface WeatherObservable {

    void add(WeatherObserver observer);

    void remove(WeatherObserver observer);

    void notifyObservers();

    // Changing the measurement is what triggers notifications.
    void setTemperature(float temperature);

    float getTemperature();
}
