package kafka.core;

import kafka.model.TopicPartition;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OffsetManager {
    private final Map<String, Map<TopicPartition, Long>> offsetMap = new ConcurrentHashMap<>();

    public void commit(String grpId, TopicPartition tp, long offset){
        offsetMap.computeIfAbsent(grpId, g -> new ConcurrentHashMap<>()).put(tp, offset);
    }

    public long getCommitedOffset(String grpId, TopicPartition tp){
        return offsetMap.getOrDefault(grpId, new HashMap<>()).getOrDefault(tp,0L);
    }
}
