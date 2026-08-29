package oops.Pillars.Process.Super;

public class Animal {
    String name ="Animal";
}
class dog extends Animal{
    String name ="Dog";

    void Display(){
        System.out.println(name);
        System.out.println(super.name);
    }

    static void main() {
        dog D1 = new dog();

        D1.Display();
    }
}
