public class Cane {
    private String name;
    private int age;

    public Cane (String name, int age){
        this.name = name;
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
    if (age > 0){
        this.age = age;
        System.out.println("Fatto");
    }
    else{
        System.out.println("Hai sbagliato l'input");
    }
    }
    public void bark(){
        System.out.printf("\n%s dice: \nBau! ho %d anni\n", name, age);
    }
}
