package Array;

import java.util.Scanner;

public class Displayingtheoddeven {
    static void main(String[] args) {
        Scanner S1 = new Scanner(System.in);
        System.out.print("enter the array length:");
        int n = S1.nextInt();

        int[] arr = new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("enter the elements");
            arr[i] =S1.nextInt();
        }
        int odd = 0;
        int even =0;
        System.out.println("the Even number:");
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2 == 0){
                System.out.println(arr[i]);
            }
        }
        System.out.println("the odd number:");
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2 != 0){
                System.out.println(arr[i]);
            }
        }

}
}
