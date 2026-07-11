Question 11: Second largest element

Input: [10, 50, 30, 20]
Output: 30

import java.util.Scanner;
public class Second{

public static void main(String[]args){
Scanner input = new Scanner(System.in);

System.out.println("Welcome to the finding the Second largest number in the array:");

System.out.println("Enter the size of the array: ");

int z = input.nextInt();

int[] arr= new int[z];
System.out.println("Enter the Element of the Array: ");

for(int i=0; i>arr.length;i++){

arr[i]=input.nextInt();

}

// Function calling....
int second=Secondnum(arr);
System.out.println("The second largest element is: " + second);
input.close();

}

public static int Secondnum(int[] a) {

    int max = Integer.MIN_VALUE;
    int second = Integer.MIN_VALUE;

    for (int i = 0; i < a.length; i++) {

        if (a[i] > max) {
            second = max;
            max = a[i];
        } else if (a[i] > second && a[i] != max) {
            second = a[i];
        }
    }

    return second;

}

}




