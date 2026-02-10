package logger;

public class Logger {

    private static final Logger instance = new Logger();

    private final LogHandler handlerChain;

    private Logger(){
        handlerChain = LogHandlerConfig.build();
    }

    public static Logger getInstance(){
        return instance;
    }

    public void log(LogLevel level, String message){
        LogMessage logMessage = new LogMessage(level, System.currentTimeMillis(), message);
        handlerChain.handle(logMessage);
    }

    public void debug(String message){
        log(LogLevel.DEBUG, message);
    }

    public void error(String message){
        log(LogLevel.ERROR, message);
    }

    public void warn(String message){
        log(LogLevel.WARN, message);
    }

    public void info(String message){
        log(LogLevel.INFO, message);
    }

}
