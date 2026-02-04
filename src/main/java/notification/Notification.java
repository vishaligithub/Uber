package notification;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class Notification {

    private String id;
    private String userId;
    private String title;
    private String content;
    private NotifType notificationType;
    private Map<String, String> personalisedData = new HashMap<>();
    private long createdAt;

    public Notification( Builder builder){
        this.id = builder.id;
        this.userId = builder.userId;
        this.title = builder.title;
        this.content = builder.content;
        this.notificationType = builder.notificationType;
        this.personalisedData = builder.personalisedData;
        this.createdAt = builder.createdAt;
    }


    public static class Builder {
        private final String id;
        private final String userId;

        private NotifType notificationType;
        private String title;
        private String content;
        private Map<String, String> personalisedData = new HashMap<>();
        private long createdAt;

        public Builder(String id, String userId){
            this.id = id;
            this.userId = userId;
            this.createdAt = System.currentTimeMillis();
        }

        public Builder notificationType(NotifType notificationType){
            this.notificationType = notificationType;
            return this;
        }

        public Builder title(String title){
            this.title = title;
            return this;
        }

        public Builder content(String content){
            this.content = content;
            return this;
        }

        public Builder personalisedData(Map<String, String> personalisedData){
            this.personalisedData = personalisedData;
            return this;
        }

        public Notification build(){
            return new Notification(this);
        }
    }
}
