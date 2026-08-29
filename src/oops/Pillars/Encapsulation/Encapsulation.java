package oops.Pillars.Encapsulation;

public class Encapsulation {
    private String Name;
    private int Age;
    private int Roll;

    void setName(String Name){
        this.Name = Name;
    }
    String getName(){
        return Name;
    }
    void setAge(int Age){
        this.Age = Age;
    }
    int getAge(){
        return Age;
    }
    void setRoll(int Roll){
        this.Roll=Roll;
    }
    int getRoll(){
        return Roll;
    }

    static void main(String[] args) {

        Encapsulation E1 = new Encapsulation();

        E1.setName("Gagan");
        E1.setAge(12);
        E1.setRoll(35);

        Encapsulation E2 = new Encapsulation();

        E2.setName("Harshith");
        E2.setAge(12);
        E2.setRoll(34);

        System.out.println(E1.getName());
        System.out.println(E1.getAge());
        System.out.println(E1.getRoll());
        System.out.println(E2.getName());
        System.out.println(E2.getAge());
        System.out.println(E2.getRoll());

        // modifed dataset
        E1.setName("G");
        E1.setAge(1);
        E1.setRoll(3);

        System.out.println(E1.getName());
        System.out.println(E1.getAge());
        System.out.println(E1.getRoll());

        E1.Name="h";
        System.out.println(E1.Name);

    }

}
//can't mpdify from the diferent class without the get and set keysssss
class Test {
    public static void main(String[] args) {

        Encapsulation E1 = new Encapsulation();
        System.out.println(E1.getName());
    }
}
// to access and MOdifiy the data out side the class in the Encapsulation we should use get and set keyword without this it will
// throw the error