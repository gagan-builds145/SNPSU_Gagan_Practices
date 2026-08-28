package oops.pillars.Polymorphism.Overloading;

public class Overloadinng {
    void Dash(String Name){
        System.out.println("Name:"+Name);
    }
    void Dash(String Name, int Age){
        System.out.println("Name:"+Name);
        System.out.println("Age:"+Age);
    }

    static void main(String[] args) {

        Overloadinng O1 = new Overloadinng();

        O1.Dash("Gagan");
        O1.Dash("gagan",20);

    }
}
