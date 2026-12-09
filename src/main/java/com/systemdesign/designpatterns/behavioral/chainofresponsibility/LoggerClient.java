package com.systemdesign.designpatterns.behavioral.chainofresponsibility;

/**
 * Client that builds the chain and sends requests to its head.
 *
 * The chain is wired tail-first: FATAL -> ERROR -> INFO -> DEBUG, with DEBUG
 * as the head. A log request walks the chain until a processor whose level
 * matches handles it.
 */
public class LoggerClient {

    public static void main(String[] args) {
        LogProcessor logger =
                new DebugLogProcessor(
                        new InfoLogProcessor(
                                new ErrorLogProcessor(
                                        new FatalLogProcessor(null))));

        logger.log(LogProcessor.DEBUG, "this is a debug message");
        logger.log(LogProcessor.INFO, "this is an info message");
        logger.log(LogProcessor.ERROR, "this is an error message");
        logger.log(LogProcessor.FATAL, "this is a fatal message");
    }
}
