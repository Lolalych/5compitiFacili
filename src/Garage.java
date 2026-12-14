import java.util.ArrayList;

public class Garage {
    public static void main(String[] args) {
        ArrayList<Veicolo> garage = new ArrayList<>();
        garage.add(new Veicolo("yamaha") );
        garage.add(new Auto("Mercedes", 4));
        garage.add(new Auto("BMW", 2));
        for (Veicolo vehicle : garage){
            vehicle.describe();
        }
    }
}
