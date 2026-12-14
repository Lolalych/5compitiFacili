import java.util.ArrayList;

public class MainCane {
    public static void main(String[] args) {
       Cane Bob = new Cane("Bob", 5);
       Cane Bim = new Cane("Bim", 3);
       Bob.bark();
       Bim.bark();
    }
}



 /*
 ALT


 ArrayList<Cane> dogs = new ArrayList<>();
        dogs.add(new Cane("Bob", 5));
        dogs.add(new Cane("Bim", 3));
    for(Cane dog : dogs){
        dog.abbaia();
    }*/