package kafka.core;

import kafka.model.Partition;
import kafka.model.Topic;
import kafka.model.TopicPartition;
import lombok.Data;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class ConsumerGroupManager {

    private final Map<String, Set<String>> grpToConsumersMap= new ConcurrentHashMap<>();
    private final Map<String, Set<String>> grpToTopicsMap = new ConcurrentHashMap<>();
    private final Map<String, Map<TopicPartition, String>> assignments = new ConcurrentHashMap<>();

    public synchronized void subscribe(String grpId, String topic){
        if (!grpToTopicsMap.containsKey(grpId)){
            grpToTopicsMap.put(grpId, new HashSet<>());
        }
        grpToTopicsMap.get(grpId).add(topic);
    }

    public synchronized boolean join(String grpId, String consumerId){
        if (!grpToConsumersMap.containsKey(grpId)){
            grpToConsumersMap.put(grpId, new HashSet<>());
        }
        System.out.println(consumerId+" joined "+grpId);
        return grpToConsumersMap.get(grpId).add(consumerId);
    }

    public void rebalance(String grpId,  Map<String, Topic> topicMap){
        Set<String> consumers = grpToConsumersMap.get(grpId);
        Set<String> topicsSubscribed = grpToTopicsMap.get(grpId);

        if (consumers.isEmpty() || topicsSubscribed.isEmpty())
            return;
        List<String> consumersList = new ArrayList<>(consumers);
        int ind = 0;
        Map<TopicPartition , String> partitionToConsumermap = new HashMap<>();
        for (String topic : topicsSubscribed){
            if (topicMap.get(topic)==null)
                continue;
            List<Partition> partitions = topicMap.get(topic).getPartitions();
            for (Partition p : partitions){
                partitionToConsumermap.put(p.getTp(),consumersList.get(ind++ % consumersList.size()));
            }
        }
        assignments.put(grpId, partitionToConsumermap);
    }

    public List<Partition> getAssignedPartitions(String grpId, String consumerId, Map<String, Topic> topicMap){
        Map<TopicPartition , String> partitionToConsumermap = assignments.get(grpId);
        List<Partition> result = new ArrayList<>();
        for (Map.Entry<TopicPartition , String> entry : partitionToConsumermap.entrySet()){
            if (entry.getValue().equals(consumerId)){
                Topic topic = topicMap.get(entry.getKey().getTopicName());
                result.addAll(topic.getPartitions().stream()
                        .filter(partition -> partition.getTp().equals(entry.getKey()))
                        .toList());
            }
        }
        return result;
    }
}
