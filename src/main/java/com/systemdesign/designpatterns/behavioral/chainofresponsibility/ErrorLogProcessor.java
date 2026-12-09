package com.systemdesign.designpatterns.behavioral.chainofresponsibility;

/** Concrete handler for ERROR level messages. */
public class ErrorLogProcessor extends LogProcessor {

    public ErrorLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
        this.level = ERROR;
    }

    @Override
    protected void write(String message) {
        System.out.println("ERROR: " + message);
    }
}
