package Array;

import java.util.Scanner;

public class Reverse {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);
        System.out.print("enter the array length:");
        int n = S1.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("enter the elements");
            arr[i] = S1.nextInt();
        }
        for (int i= arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }

    }
}
