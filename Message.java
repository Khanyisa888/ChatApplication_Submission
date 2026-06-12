package chatapplication;

public class Message {
    private String messageContent;
    private String messageID;

    public Message(String content) {
        this.messageContent = content;
        this.messageID = generateID();
    }

    private String generateID() {
        // Simple way to create a pseudo-random 10-digit ID
        return String.valueOf((long) (Math.random() * 10000000000L));
    }
    
    // Getters and logic for message length check (250 chars)
    public boolean isMessageValid(String msg) {
        return msg.length() <= 250;
    }
}