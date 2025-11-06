class Document implements Cloneable {
    String title;
    String content;

    Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public Document clone() {
        try {
            return (Document) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}

public class PrototypeDemo {
    public static void main(String[] args) {
        Document original = new Document("Report", "Original Content");
        Document copied = original.clone();

        copied.content = "Modified Copy Content";

        System.out.println("Original: " + original.content);
        System.out.println("Copy: " + copied.content);
    }
}
