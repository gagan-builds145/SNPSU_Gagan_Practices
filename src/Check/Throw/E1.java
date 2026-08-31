package Check.Throw;

public class E1 {
    static void main(String[] args) throws ArithmeticException {
       final int a = 25;
         try {
             if(a<18) {
                 throw new ArithmeticException("ur not eligible to vote");
             } else{
            System.out.println("ur eligible");
        }
    }
         catch (ArithmeticException e){
             System.out.println(e.getMessage());
         }
         finally {
             System.out.println("vote");
         }
    }
}
