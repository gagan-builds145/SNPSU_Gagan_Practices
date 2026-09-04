package Array;

import java.util.Scanner;

public class Duplicate {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);
        System.out.print("enter the array length:");
        int n = S1.nextInt();

        int[] arr = new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("enter the elements");
            arr[i] =S1.nextInt();
        }
        int [] copy = new int [arr.length];

        for (int i=0; i<arr.length;i++){
                arr[i]=copy[i];
        }
        S1.close();
    }
}
