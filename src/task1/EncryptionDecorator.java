package task1;

class EncryptionDecorator extends MessageDecorator {
    public EncryptionDecorator(MessageComponent message) {
        super(message);
    }

    @Override
    public String getContent() {
        return new StringBuilder(message.getContent()).reverse().toString();
    }
}