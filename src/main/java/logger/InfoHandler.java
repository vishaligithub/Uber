package logger;

public class InfoHandler extends LogHandler{
    @Override
    protected boolean handle(LogLevel level) {
        return level==LogLevel.INFO;
    }
}
