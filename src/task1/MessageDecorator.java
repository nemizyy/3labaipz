package task1;

abstract class MessageDecorator implements MessageComponent {
    protected MessageComponent message;

    public MessageDecorator(MessageComponent message) {
        this.message = message;
    }

    @Override
    public String getContent() {
        return message.getContent();
    }
}