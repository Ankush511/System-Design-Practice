package com.systemdesign.designpatterns.behavioral.chainofresponsibility;

/**
 * Abstract handler in the Chain of Responsibility.
 *
 * Each processor knows the log level it handles and holds a reference to the
 * next processor in the chain. When a request comes in, a processor either
 * handles it (if the level matches) or passes it along to the next one.
 */
public abstract class LogProcessor {

    // Log levels, in increasing order of severity.
    public static final int DEBUG = 1;
    public static final int INFO = 2;
    public static final int ERROR = 3;
    public static final int FATAL = 4;

    protected int level;
    private final LogProcessor nextProcessor;

    protected LogProcessor(LogProcessor nextProcessor) {
        this.nextProcessor = nextProcessor;
    }

    /**
     * Handle the message if this processor's level matches, otherwise forward
     * it to the next processor in the chain.
     */
    public void log(int level, String message) {
        if (this.level == level) {
            write(message);
        } else if (nextProcessor != null) {
            nextProcessor.log(level, message);
        }
    }

    // Each concrete processor decides how to write its message.
    protected abstract void write(String message);
}
