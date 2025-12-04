package kafka.core;

public class Producer {

    private final Broker broker;
    public Producer(Broker broker){
        this.broker = broker;
    }

    public void publish(String key, byte[] value, String topic){
        broker.publish(key, value, topic);
    }

}
