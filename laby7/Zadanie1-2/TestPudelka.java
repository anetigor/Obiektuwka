public class TestPudelka {
    public static void main(String[] args) {
        Pudelko<String> pudelkoNapis = new Pudelko<>("Java");
        Pudelko<Integer> pudelkoCalkowita = new Pudelko<>(25);
        var pudelkoRzeczywista = new Pudelko<>(3.14);

        System.out.println(pudelkoNapis);
        System.out.println(pudelkoCalkowita);
        System.out.println(pudelkoRzeczywista);

        pudelkoCalkowita.setZawartosc(pudelkoCalkowita.getZawartosc() + 5);
        System.out.println("Zawartość + 5 = " + pudelkoCalkowita.getZawartosc());

        pudelkoNapis.setZawartosc("Java 25");
        System.out.println("Po zmianie: " + pudelkoNapis);
        System.out.println("Długość napisu: " + pudelkoNapis.getZawartosc().length());
    }
}