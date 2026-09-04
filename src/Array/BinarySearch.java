package Array;

import java.util.Scanner;

public class BinarySearch {

    public static void main(String[] args) {

        Scanner S1 = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int n = S1.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the numbers in ascending order:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter the number: ");
            arr[i] = S1.nextInt();
        }

        System.out.println("The array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.print("Enter the number to search: ");
        int x = S1.nextInt();

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (arr[mid] == x) {
                System.out.println("It is present at index: " + mid);
                return;
            }

            if (x < arr[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println("Element not found");

        S1.close();
    }
}