package kafka.core;

import kafka.model.Partition;
import kafka.model.Record;
import kafka.model.Topic;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Broker {


    private final OffsetManager offsetManager = new OffsetManager();
    @Getter
    private final ConsumerGroupManager consumerGroupManager = new ConsumerGroupManager();
    @Getter
    private final Map<String, Topic> topicMap = new HashMap<>();

    public void createTopic(String topicName, int numPartitions){
        topicMap.put(topicName, new Topic(topicName, numPartitions));
    }

    public void publish(String key, byte[] value, String topic){
        topicMap.get(topic).selectPartition(key).append(key, value);
    }

    public List<Record> poll(String grpId, String consumerId){
        List<Record> records = new ArrayList<>();
        List<Partition> partitions = consumerGroupManager.getAssignedPartitions(grpId, consumerId, topicMap);
        System.out.println("partitions "+partitions.size());
        for (Partition partition : partitions){
            System.out.println("partition "+partition.getTp()+ " "+partition.getNextOffSet());
            records.addAll(partition.readFromOffset(offsetManager.getCommitedOffset(grpId,partition.getTp()),10));
        }
        return records;
    }

    public void commitOffset(Record r, String grpId){
        offsetManager.commit(grpId, r.getTopicPartition(),r.getOffset()+1);
    }

}
