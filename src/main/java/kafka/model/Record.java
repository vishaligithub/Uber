package kafka.model;

import lombok.Data;

@Data
public class Record {

    private final String key;
    private final byte[] value;
    private final long timeStamp;
    private final long offset;
    private final TopicPartition topicPartition;

    public Record(String key, byte[] value, long timeStamp, long offset, TopicPartition topicPartition) {
        this.key = key;
        this.value = value;
        this.timeStamp = timeStamp;
        this.offset = offset;
        this.topicPartition = topicPartition;
    }
}
