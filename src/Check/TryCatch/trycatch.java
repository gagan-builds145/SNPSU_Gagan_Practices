package Check.TryCatch;

public class trycatch {
    static void main(String[] args) {
        try{
            int a = 10/10;
            System.out.println(a);
        }
        catch (ArithmeticException e){
            System.out.println("zero cannot be divided");
        }
    }
}
