package Array;

import java.util.Scanner;

public class LargestElement {
    static void main(String[] args) {
        Scanner S1= new Scanner(System.in);

        System.out.print("Enter the array lenght:");
        int n = S1.nextInt();

        int[]arr = new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("Enter the no:");
            arr[i] = S1.nextInt();
        }
        int largest = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.print("largest:"+largest);
        S1.close();
    }
}
