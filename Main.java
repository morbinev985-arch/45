public class Main {
    public static void main(String[] args) {
        Author ekkel = new Author("Брюс","Эккель");
        Author martin = new Author("Роберт","Мартин");
        Book javaPhilosophy = new Book("философия java", ekkel, 2016);
        Book cleanCode = new Book("Чистый код", martin, 2020);

        System.out.println(javaPhilosophy);
        System.out.println(cleanCode);

        javaPhilosophy.setPublicationYear(2021);

        System.out.println(javaPhilosophy);
        System.out.println("end");
    }
}