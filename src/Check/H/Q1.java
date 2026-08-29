package Check.H;

public class Q1 {
    static void main(String[] args) {
        try{
            int n = 10/0;
            System.out.println(n);
        }
        catch (ArithmeticException e){
            System.out.println("error");
        }
        finally {
            System.out.println("finally");
        }
    }
}
