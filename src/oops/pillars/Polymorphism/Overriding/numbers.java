package oops.pillars.Polymorphism.Overriding;

public class numbers {
    int Add(int a,int b){
        return a-b;
    }
}
class Addition extends numbers{
    @Override
    int Add(int b,int a){
        return a-b;
    }
}
class Main {
    static void main(String[] args) {
        numbers N1 = new Addition();
        System.out.println(N1.Add(50,20));

    }
}