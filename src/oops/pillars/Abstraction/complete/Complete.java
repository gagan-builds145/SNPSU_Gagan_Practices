package oops.pillars.Abstraction.complete;

public interface Complete {
    void Sound();
    void car();
}
class Hybrid implements Complete{
    public void Sound(){
        System.out.println("no Sound");
    }
    public void car(){
        System.out.println("BMW");
    }

    static void main(String[] args) {
        Hybrid H1 = new Hybrid();
        H1.Sound();
        H1.car();
    }


}
