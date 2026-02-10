package logger;

public class ErrorHandler extends LogHandler{
    @Override
    protected boolean handle(LogLevel level) {
        return level == LogLevel.ERROR;
    }
}
