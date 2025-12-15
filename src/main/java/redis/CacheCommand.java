package redis;

public interface CacheCommand {

    void execute();
    String description();
}
