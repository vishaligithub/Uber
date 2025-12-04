package kafka.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Data
public class Partition {

    private final TopicPartition tp;
    private final List<Record> log = new ArrayList<>();
    private long nextOffSet = 0L;

    public Partition(TopicPartition topicPartition){
        this.tp = topicPartition;
    }

    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    public long append(String key, byte[] value){

        readWriteLock.writeLock().lock();
        try {
            long offset = nextOffSet++;
            Record message = new Record(key, value, System.currentTimeMillis(), offset, tp);
            log.add(message);
            return offset;
        } finally {
            readWriteLock.writeLock().unlock();
        }
    }

    public List<Record> readFromOffset(long offset, int maxMessages){
        readWriteLock.readLock().lock();
        try {
            int start = Math.toIntExact(offset);
            if (start>= log.size()) return Collections.emptyList();
            int end = Math.toIntExact(Math.min(log.size(), start + maxMessages));
            System.out.println("start offset "+offset + "end offset "+end);
            return new ArrayList<>(log.subList(start, end));
        }finally {
            readWriteLock.readLock().unlock();
        }
    }


}
