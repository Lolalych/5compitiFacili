import java.util.Scanner;

public class Ingresso {

    public static void main(String[] args) {
        String name;
        int age;

        Scanner input = new Scanner(System.in);

        System.out.println("Come ti chiami?");
        name = input.nextLine();

        System.out.println("Quanti anni hai?");
        age = input.nextInt();

        if (age >= 18)
        {System.out.printf("Benvenuto, %s, puoi entrare!", name);}

        else
        {System.out.printf("Mi dispiace %s, devi avere almeno 18 anni", name);}
    }
}
