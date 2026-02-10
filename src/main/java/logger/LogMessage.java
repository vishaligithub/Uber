package logger;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LogMessage {

    private LogLevel level;
    private long timeStamp;
    private String content;
}
