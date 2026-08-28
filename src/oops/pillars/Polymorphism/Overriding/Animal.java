package oops.pillars.Polymorphism.Overriding;

public class Animal {
    void Kill(){
        System.out.println("Lion kills");
    }
}
class Lion extends Animal{
    @Override
    void Kill(){
        System.out.println("lion is the king of the jungle ");
    }
}
class nain{
    static void main(String[] args) {
        Animal A1 = new Lion();
        A1.Kill();
    }
}