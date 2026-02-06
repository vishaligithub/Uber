package LibraryManagement;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DomainEvent {

    private EventType eventType;
    private String memberId;

}
