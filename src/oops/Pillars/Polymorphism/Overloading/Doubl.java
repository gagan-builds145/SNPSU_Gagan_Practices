package oops.Pillars.Polymorphism.Overloading;

public class Doubl {
    double Sub(int a,int b){
        return a-b;
    }
    double Sub(int a, int b,int c){
        return a-b-c;
    }

    static void main(String[] args) {

        Doubl D1 =new Doubl();
        System.out.println(D1.Sub(10,29));
        System.out.println(D1.Sub(20,30,24));

    }

}
