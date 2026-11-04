import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ListaObecnosci {
    public static void main(String[] args) {
        // 1. Utworzenie listy odbić typu List<String> (implementacja ArrayList)
        List<String> odbicia = new ArrayList<>(Arrays.asList("Ola", "Jan", "Ola", "Piotr", "Jan", "Ewa", "Marta"));
        System.out.println("Liczba odbić: " + odbicia.size());

        // 2. Utworzenie zbioru obecni (LinkedHashSet zapamiętuje kolejność dodawania)
        Set<String> obecni = new LinkedHashSet<>();
        
        // Pętla for-each po liście
        for (String imie : odbicia) {
            // Metoda add() zwraca false, jeśli element już istniał w zbiorze
            boolean dodano = obecni.add(imie);
            if (!dodano) {
                System.out.println("Ponowne odbicie: " + imie);
            }
        }

        // 3. Utworzenie zbioru alfabetycznie (TreeSet automatycznie sortuje elementy)
        Set<String> alfabetycznie = new TreeSet<>(obecni);

        // 4. Wypisanie obu zbiorów i liczby obecnych
        System.out.println("Obecni (kolejność przyjścia): " + obecni);
        System.out.println("Obecni (alfabetycznie): " + alfabetycznie);
        System.out.println("Liczba obecnych: " + obecni.size());

        // Sprawdzenie metodą contains, czy na zajęciach jest Marek
        if (obecni.contains("Marek")) {
            System.out.println("Czy jest Marek? Tak");
        } else {
            System.out.println("Czy jest Marek? Nie");
        }
    }
}