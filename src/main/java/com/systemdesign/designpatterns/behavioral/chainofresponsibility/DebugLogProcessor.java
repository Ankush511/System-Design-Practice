package com.systemdesign.designpatterns.behavioral.chainofresponsibility;

/** Concrete handler for DEBUG level messages. */
public class DebugLogProcessor extends LogProcessor {

    public DebugLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
        this.level = DEBUG;
    }

    @Override
    protected void write(String message) {
        System.out.println("DEBUG: " + message);
    }
}
