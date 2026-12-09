package com.systemdesign.designpatterns.behavioral.observer.weatherstation.observable;

import com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer.WeatherObserver;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete subject.
 *
 * Holds the current temperature and a list of registered observers. Whenever
 * the temperature changes it pushes the new value to every observer, without
 * knowing or caring what each one does with it.
 */
public class WeatherStation implements WeatherObservable {

    private final List<WeatherObserver> observers = new ArrayList<>();
    private float temperature;

    @Override
    public void add(WeatherObserver observer) {
        observers.add(observer);
    }

    @Override
    public void remove(WeatherObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature);
        }
    }

    @Override
    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers(); // state change fans out to everyone
    }

    @Override
    public float getTemperature() {
        return temperature;
    }
}
