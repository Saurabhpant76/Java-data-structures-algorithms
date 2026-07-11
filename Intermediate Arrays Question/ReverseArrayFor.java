Question ::Reverse of the array::


import java.util.Scanner;
import java.util.Arrays;

public class ReverseArrayFor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
       // [10,20,30,40,50]
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i]; //20
            arr[i] = arr[n - 1 - i];   // arr[1]=arr[3] in tsecond iteration..
            arr[n - 1 - i] = temp;
        }

        System.out.println("Reversed Array: " + Arrays.toString(arr));

        input.close();
    }
}


// Happy coding