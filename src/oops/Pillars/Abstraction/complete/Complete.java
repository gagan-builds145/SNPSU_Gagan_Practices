package oops.Pillars.Abstraction.complete;

public interface Complete {
    void Sound();// method
    void car(); // method
}
class Hybrid implements Complete{
    public void Sound(){ // method

        System.out.println("no Sound");
    }
    public void car(){ //method

        System.out.println("BMW");
    }

    static void main(String[] args) {
        Hybrid H1 = new Hybrid();
        H1.Sound();
        H1.car();
    }
}
