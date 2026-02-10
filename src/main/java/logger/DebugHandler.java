package logger;

public class DebugHandler extends LogHandler{
    @Override
    protected boolean handle(LogLevel level) {
        return level == LogLevel.DEBUG;
    }
}
