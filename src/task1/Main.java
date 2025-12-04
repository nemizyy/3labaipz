package task1;

public class Main {
    public static void main(String[] args) {
        // 1. Звичайне повідомлення
        MessageComponent simple = new Message("Hello World!");
        System.out.println("Звичайне: " + simple.getContent());

        // 2. Повідомлення з HTML-оформленням
        MessageComponent htmlMsg = new HtmlDecorator(new Message("Hello World!"));
        System.out.println("HTML: " + htmlMsg.getContent());

        // 3. Зашифроване повідомлення
        MessageComponent encrypted = new EncryptionDecorator(new Message("Hello World!"));
        System.out.println("Зашифроване: " + encrypted.getContent());

        // 4. Комбіноване: спочатку шифрування, потім HTML
        MessageComponent combined = new HtmlDecorator(
                new EncryptionDecorator(new Message("Hello World!"))
        );
        System.out.println("Комбіноване: " + combined.getContent());
    }
}
