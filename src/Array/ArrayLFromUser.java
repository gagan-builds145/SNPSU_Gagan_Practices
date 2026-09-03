package Array;

import java.util.Scanner;

public class ArrayLFromUser {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);

        System.out.print("Enter the array length:");
        int n = S1.nextInt();

        int [] arr = new int[n];
        for (int i=0;i<arr.length;i++){
            System.out.print("Enter the Array:");
            arr[i] = S1.nextInt();
        }
        int sum = 0;
        for (int i=0;i<arr.length;i++){
            sum= sum+arr[i];
        }
        System.out.print("sum of the array:"+sum);
        S1.close();

    }
}
