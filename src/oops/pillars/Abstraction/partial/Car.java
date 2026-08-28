package oops.pillars.Abstraction.partial;

abstract class Car {
    abstract void Sports();
    void Classic(){
        System.out.println("Benz");
    }
}
class F1 extends Car {
    @Override
    void Sports(){
        System.out.println("Ferrrari");
    }

    static void main(String[] args) {
        F1 F2 = new F1();
        F2.Classic();
        F2.Sports();

    }
}