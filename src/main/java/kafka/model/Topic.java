package kafka.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Topic {

    private final String name;
    private final List<Partition> partitions = new ArrayList<>();

    public Topic(String name, int numPartitions) {
        this.name = name;
        for (int i = 0; i< numPartitions; i++){
            partitions.add(new Partition(new TopicPartition(name, i)));
        }
    }

    public Partition selectPartition(String key){
        int idx = Math.abs(key.hashCode())% partitions.size();
        return partitions.get(idx);
    }

}
