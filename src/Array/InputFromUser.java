package Array;

import java.util.Scanner;

public class InputFromUser {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);

        int[] arr = new int[5];

        for(int i=0;i< arr.length;i++){
            System.out.println("Enter he elements");
            arr[i] = S1.nextInt();
        }
        for (int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
        S1.close();

    }

}
