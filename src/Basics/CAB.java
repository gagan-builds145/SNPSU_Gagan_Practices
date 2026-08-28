package Basics;

public class CAB {
    String name;
    int age;
    int Roll;
    void Study(){
        System.out.println(name+ "Student is studing");
    }

    static void main(String[] args) {
        CAB S1 = new CAB();

        S1.name="Gagan";
        S1.age=20;
        S1.Roll=35;

        System.out.println(S1.name);
        System.out.println(S1.age);
        System.out.println(S1.Roll);

        S1.Study();

        CAB S2 = new CAB();

        S2.name="Harshith";
        S2.age=20;
        S2.Roll=42;

        System.out.println(S2.name);
        System.out.println(S2.age);
        System.out.println(S2.Roll);

        S2.Study();

    }

}
