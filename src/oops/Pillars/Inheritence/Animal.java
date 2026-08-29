package oops.Pillars.Inheritence;

class Animal {
    String Name = "Animal";
    void animal(){  // methods
        System.out.println("animal");

    }

    static void main(String[] args) {
        Animal A = new Animal();
        A.animal();

    }
}
class dog extends Animal{
    void bark(){
        System.out.println("bark");

    }
    static void main(String[] args) {
        dog D = new dog();

        D.animal();
        D.bark();
    }
}

