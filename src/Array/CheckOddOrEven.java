package Array;

import java.util.Scanner;

public class CheckOddOrEven {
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
        for (int i=0;i<arr.length;i++){
            if(arr[i]%2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.print("odd:" + odd);
        System.out.print("even:" + even);
        S1.close();


    }
}
