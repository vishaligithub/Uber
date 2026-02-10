package logger;

import lombok.Setter;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class LogHandler {

    @Setter
    protected LogHandler next;
    protected final List<ILogAppender> appenders = new CopyOnWriteArrayList<>();

    public void subscribe(ILogAppender appender){
        appenders.add(appender);
    }

    public void notify(LogMessage message){
        for (ILogAppender appender : appenders){
            appender.append(message);
        }
    }

    public void handle(LogMessage message){
        if (handle(message.getLevel())){
            notify(message);
        }else if (next!=null){
            next.handle(message);
        }
    }

    protected abstract boolean handle(LogLevel level);
}
