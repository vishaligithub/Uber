package kafka.model;

import lombok.Data;

import java.util.Objects;

@Data
public class TopicPartition {

    private final String topicName;
    private final int partitionId;

    public TopicPartition(String topicName, int partitionId) {
        this.topicName = topicName;
        this.partitionId = partitionId;
    }

    @Override
    public String toString() {
        return topicName +"-"+partitionId;
    }

    @Override
    public int hashCode() {
        return (topicName + partitionId).hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TopicPartition that = (TopicPartition) o;
        return partitionId == that.partitionId && Objects.equals(topicName, that.topicName);
    }
}
