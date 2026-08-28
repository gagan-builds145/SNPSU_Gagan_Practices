package oops.pillars.Polymorphism.Overloading;

public class Add {
    int Add(int A, int B){
        return A + B ;
    }
    int Add(int A, int B, int C){
        return A+B+C;
    }

    static void main(String[] args) {

        Add A1 = new Add();

        System.out.println(A1.Add(10,20));
        System.out.println(A1.Add(10,20,30));
    }

}
