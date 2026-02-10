package logger;

public class WarnHandler extends LogHandler{
    @Override
    protected boolean handle(LogLevel level) {
        return level == LogLevel.WARN;
    }
}
