package oops.pillars.Abstraction.partial;

abstract class Abstraction {
    abstract void Sound();
    void eat(){
        System.out.println("eating");
    }
}
class Dog extends Abstraction{
    @Override
    void Sound(){
        System.out.println("Bark");
    }

    static void main(String[] args) {
        Dog D1 = new Dog();
        D1.Sound();
        D1.eat();
    }
}
