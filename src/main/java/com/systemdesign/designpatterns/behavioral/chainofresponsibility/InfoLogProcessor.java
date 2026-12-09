package com.systemdesign.designpatterns.behavioral.chainofresponsibility;

/** Concrete handler for INFO level messages. */
public class InfoLogProcessor extends LogProcessor {

    public InfoLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
        this.level = INFO;
    }

    @Override
    protected void write(String message) {
        System.out.println("INFO: " + message);
    }
}
