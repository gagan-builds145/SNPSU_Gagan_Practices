package Array;

import java.util.Scanner;

public class SumofArray {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);
        int [] arr = new int[10];

        for (int i=0 ;i<arr.length;i++){
            System.out.print("enter the number:");
            arr[i] = S1.nextInt();
        }
        int sum = 0;
        for(int i=0;i< arr.length;i++){
            sum =sum+ arr[i];
        }
        System.out.print("Sum of the all the array is :"+sum);
        S1.close();

    }
}
