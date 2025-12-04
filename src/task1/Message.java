package task1;

public class Message implements MessageComponent {
    private String text;

    public Message(String text) {
        this.text = text;
    }

    @Override
    public String getContent() {
        return text;
    }
}
