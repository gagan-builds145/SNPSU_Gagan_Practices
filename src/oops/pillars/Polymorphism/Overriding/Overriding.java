package oops.pillars.Polymorphism.Overriding;

    class Overriding {
    void Sound(){
        System.out.println("bark");
    }
}
class Dog extends Overriding{
    @Override
    void Sound(){
        System.out.println("dog bark");
    }
}
class ain{
    static void main(String[] args) {

        Overriding O1 = new Dog ();
        O1.Sound();
    }
}
