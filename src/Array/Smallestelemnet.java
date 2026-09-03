package Array;

import java.util.Scanner;

public class Smallestelemnet {
    static void main(String[] args) {
        Scanner S1=new Scanner(System.in);
        System.out.print("enter the array length:");
        int n = S1.nextInt();

        int[] arr = new int[n];
        for (int i=0;i< arr.length;i++){
            System.out.print("enter the array:");
            arr[i] = S1.nextInt();
        }
        int smallest = arr[0];
        for (int i=1;i< arr.length;i++){
            if(arr[i]<smallest){
                smallest = arr[i];
            }
        }
        System.out.print("smalest nummber:"+smallest);

    }
}
