package com.systemdesign.designpatterns.behavioral.chainofresponsibility;

/** Concrete handler for FATAL level messages. */
public class FatalLogProcessor extends LogProcessor {

    public FatalLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
        this.level = FATAL;
    }

    @Override
    protected void write(String message) {
        System.out.println("FATAL: " + message);
    }
}
