package kafka;

import kafka.core.Broker;
import kafka.core.Consumer;
import kafka.core.Producer;
import kafka.model.Record;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class MainClass {

    public static void main(String[] args) {
        String topic = "authLoginSuccess";
        Broker broker = new Broker();
        broker.createTopic(topic, 3);

        Producer producer = new Producer(broker);


        Consumer consumer1 = new Consumer(broker, "consumer1","missions");
        broker.getConsumerGroupManager().join(consumer1.getGrpId(), consumer1.getConsumerId());
        Consumer consumer2 = new Consumer(broker, "consumer2","missions");
        broker.getConsumerGroupManager().join(consumer2.getGrpId(), consumer2.getConsumerId());
//        consumer2.subscribe(topic);
        consumer1.subscribe(topic);
        broker.getConsumerGroupManager().rebalance(consumer1.getGrpId(),broker.getTopicMap() );

        System.out.println(broker.getConsumerGroupManager().getAssignments());
        System.out.println(broker.getConsumerGroupManager().getGrpToConsumersMap());
        System.out.println(broker.getConsumerGroupManager().getGrpToTopicsMap());



        Thread consumerT1 = new Thread(() -> {
            try {
                consumeLoop("c1",consumer1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread consumerT2 = new Thread(() -> {
            try {
                consumeLoop("c2",consumer2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        consumerT1.start();
        consumerT2.start();

        for (int i = 0; i<100; i++){
            String key = "login "+i;
            String value = "login success "+i;
            producer.publish(key, value.getBytes(StandardCharsets.UTF_8),topic);
        }
//        consumeLoop("consmer1", consumer1);

    }

    public static void consumeLoop(String name , Consumer consumer) throws InterruptedException {
        while (true){
            List<Record> records = consumer.consume();
            if (records.size()==0)
                Thread.sleep(10000);
            for (Record r : records){
                System.out.println(r.getKey()+ new String(r.getValue()) + "  is consumed by "+name);
                consumer.commit(r, consumer.getGrpId());
            }
//            Thread.sleep(40000);
        }
    }
}
