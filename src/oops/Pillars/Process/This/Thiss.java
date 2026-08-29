package oops.Pillars.Process.This;

public class Thiss {

    // Private property
    private String name;

    // Setter
    void setName(String name) {
        this.name = name;
    }

    // Getter
    String getName() {
        return name;
    }

    public static void main(String[] args) {

        // Creating object of Thiss
        Thiss s1 = new Thiss();

        // Setting private property using setter
        s1.setName("Gagan");

        // Getting private property using getter
        System.out.println(s1.getName());
    }
}


// Another class
class Res {

    public static void main(String[] args) {

        // Creating Thiss object inside Res
        Thiss s1 = new Thiss();

        // Setting private property using setter
        s1.setName("Gagan");

        // Getting private property using getter
        System.out.println(s1.getName());
    }
}