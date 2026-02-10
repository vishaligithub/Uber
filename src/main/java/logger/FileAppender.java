package logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileAppender implements ILogAppender{

    private final ILogFormatter formatter;
    private final BufferedWriter writer;

    public FileAppender(ILogFormatter formatter, String fileName){
        this.formatter = formatter;
        try {
            this.writer = new BufferedWriter(new FileWriter(fileName, true));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public synchronized void append(LogMessage logMessage) {
        String message = formatter.format(logMessage);
        try {
            writer.write(message);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(message);
    }
}
