package oops.Pillars.Process.Method;

public class MethodE1 {
    void Array (){
        System.out.println("print");//method

    }
    int max (int a, int b){
        return a+b;
    }

    static void main(String[] args) {
        MethodE1 E1 = new MethodE1();
        E1.Array();
        System.out.println(E1.max(10,20));
    }
}
//runned using the method