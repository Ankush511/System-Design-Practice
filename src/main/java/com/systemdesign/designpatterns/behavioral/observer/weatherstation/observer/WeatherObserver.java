package com.systemdesign.designpatterns.behavioral.observer.weatherstation.observer;

/**
 * Observer interface.
 *
 * Every display that wants weather updates implements this. The subject calls
 * update() and pushes the latest temperature in.
 */
public interface WeatherObserver {
    void update(float temperature);
}
