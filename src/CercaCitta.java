import java.util.ArrayList;
import java.util.Scanner;
public class CercaCitta {
    public static void main(String[] args) {
        ArrayList<String> towns = new ArrayList<>();
        Scanner input = new Scanner(System.in);
    towns.add("Venezia");
    towns.add("Gorizia");
    towns.add("Trieste");
    towns.add("Milan");
    System.out.printf("Ci sono %s citta \n", towns.size());
    System.out.println("Quale citta vuoi trovare?");
    String InTown = input.nextLine();
    boolean found = false;
    for (String town : towns){
    if (town.equalsIgnoreCase(InTown.trim())){
        found = true;
    }
    }
    if (found){
        System.out.println("La cita e trovata");
    }
    else{
        System.out.println("La cita non e trovata");
    }
    }
}
