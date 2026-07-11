Question 1:: Find the Sum of array

Input: [10, 20, 30]
 Output: 60


import java.util.Scanner;

public class SumofArray{

public static void main(String[]args){

Scanner input = new Scanner(System.in);

System.out.println("Welcome to the Sum of Array");

System.out.println("Enter the size of the array:");
 
int n = input.nextInt();    // SO THIS LINE TAKE THE INPUT FORM THE USER KEYBOARD

// THIS WILL DEFINE THE ARRAY   OR CREATE A ARRAY
 int[] arr =  new int[n];
// PRINT THE ELEMENT OF THE ARRAY
System.out.println("Enter the Element:");
  for(int i=0;i<n; i++){
   arr[i] = input.nextInt();
}
int sum= sumArray(arr);
 System.out.println("Sum of array is: " + sum);

}
  public static int sumArray(int[] arr) {
    int sum = 0;

    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }

    return sum;
}
}


