
Question 2:  Find the Average of array

Formula: sum / count

import java.util.Scanner;
public class Averageofarray{
public static void main(String[]args){

Scanner input = new Scanner(System.in);

System.out.println("Enter the size of Array:");

int n = input.nextInt();  // take input from the keyboard

int[] arr = new int[n]; // Create a Array


System.out.println("Enter the Element of the Array:");

for(int i=0;i<arr.length;i++){

 arr[i] = input.nextInt();
 
 
}
double Average = calculateAverage(arr);
 System.out.println("Average of array is: " + average);

}
public static double calculateAverage(int[] arr){

  // here we will write the logic for average.
  int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return (double) sum / arr.length;
 
 
 
}


}


// Happy coding