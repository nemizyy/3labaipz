package task1;

public class HtmlDecorator extends MessageDecorator {
    public HtmlDecorator(MessageComponent message) {
        super(message);
    }

    @Override
    public String getContent() {
        return "<html><body>" + message.getContent() + "</body></html>";
    }
}