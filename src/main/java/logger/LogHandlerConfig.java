package logger;

public class LogHandlerConfig {

    private static final LogHandler debug = new DebugHandler();
    private static final LogHandler info = new InfoHandler();
    private static final LogHandler warn = new WarnHandler();
    private static final LogHandler error = new ErrorHandler();

    public static LogHandler build(){
        debug.setNext(info);
        info.setNext(warn);
        warn.setNext(error);
        return debug;
    }

    public static void appendLevel(LogLevel level, ILogAppender appender){
        switch (level){
            case INFO -> info.subscribe(appender);
            case DEBUG -> debug.subscribe(appender);
            case WARN -> warn.subscribe(appender);
            case ERROR -> error.subscribe(appender);
        }
    }



}
