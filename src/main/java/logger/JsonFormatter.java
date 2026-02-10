package logger;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class JsonFormatter implements ILogFormatter{
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public String format(LogMessage logMessage) {
        String format = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(logMessage.getTimeStamp()),
                ZoneId.systemDefault()).format(formatter);
        return String.format("{ \"timestamp\" : %s , \"level\" : %s , \"message\" : %s }", format, logMessage.getLevel(), logMessage.getContent());
    }
}
