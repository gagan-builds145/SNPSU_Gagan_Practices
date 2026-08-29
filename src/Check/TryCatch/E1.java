package Check.TryCatch;

public class E1 {
    static int display(int a, int b){
        return a/b;
    }

    static void main(String[] args) {
        E1 S1 = new E1();
        System.out.println(E1.display(10,2));
        try{
            int a = 10;
            int b = 2;
            int A = a/b;
            System.out.println(A);
            
        }
        catch (ArithmeticException e){
            System.out.println("can't Execute");
        }
        
    }
}
