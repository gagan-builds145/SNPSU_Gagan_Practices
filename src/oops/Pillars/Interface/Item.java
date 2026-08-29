package oops.Pillars.Interface;

public interface Item {
    void Sound();
    void Bark();
}
class Box implements Item{
    public void Sound(){
        System.out.println("Bark");
    }
    public void Bark(){
        System.out.println("Sound");
    }

    static void main() {
        Box E1 = new Box();
        E1.Bark();
        E1.Sound();

    }
}
