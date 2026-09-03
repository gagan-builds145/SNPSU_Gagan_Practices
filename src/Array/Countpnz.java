package Array;

import java.util.Scanner;

public class Countpnz {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);
        System.out.print("enter the array length:");
        int n = S1.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("enter the elements:");
            arr[i] = S1.nextInt();
        }
        int positive = 0;
        int negitive  = 0;
        int zero = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0) {
                System.out.println("positive:" + arr[i]);
                positive++;
            } else if(arr[i]<0){
                System.out.println("negitive:"+ arr[i]);
                negitive++;
            }else{
                System.out.println("zero:"+arr[i]);
                zero++;
            }
        }
        System.out.println("no of positive:"+positive);
        System.out.println("no of negitive:"+negitive);
        System.out.println("no of zero:"+zero);
        S1.close();
    }
}