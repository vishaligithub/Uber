package logger;

public class ConsoleAppender implements ILogAppender{

    private final ILogFormatter formatter;

    public ConsoleAppender(ILogFormatter formatter){
        this.formatter = formatter;
    }
    @Override
    public synchronized void append(LogMessage logMessage) {
        String message = formatter.format(logMessage);
        System.out.println(message);
    }
}
