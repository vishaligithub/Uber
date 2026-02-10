package logger;

public class MainClass {

    public static void main(String[] args) {
        Logger logger =  Logger.getInstance();

        LogHandlerConfig.appendLevel(LogLevel.INFO, new ConsoleAppender(new SimpleFormatter()));
        LogHandlerConfig.appendLevel(LogLevel.ERROR, new FileAppender(new SimpleFormatter(), "logs.txt"));
        LogHandlerConfig.appendLevel(LogLevel.WARN, new ConsoleAppender(new SimpleFormatter()));

        logger.info("user got created");
        logger.error("user already exists");
        logger.warn("db is slow");
        logger.debug("user logged in");

    }
}
