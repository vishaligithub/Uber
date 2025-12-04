package kafka.core;

import kafka.model.Record;
import lombok.Data;

import java.util.List;

@Data
public class Consumer {
    private final Broker broker;
    private final String consumerId;
    private final String grpId;
    public Consumer(Broker broker, String consumerId, String grpId){
        this.broker = broker;
        this.consumerId = consumerId;
        this.grpId = grpId;
    }

    public List<Record> consume(){
        return broker.poll(grpId, consumerId);
    }

    public void subscribe(String topic){
        broker.getConsumerGroupManager().subscribe(grpId,topic);
    }

    public void  commit(Record r, String grpId){
        broker.commitOffset(r, grpId);
    }
}
