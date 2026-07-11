Question 6: Count odd numbers in array

import java.util.Scanner;

public class odd{

public static void main(String[]args){
 
Scanner input = new Scanner(System.in);
System.out.println("Welcome to the Counting the odd number::");
System.out.println("Enter the size of the array :");

int z = input.nextInt();

int[] arr= new int[z];
System.out.println(" Enter the element of the array:");
 for(int i=0;i<arr.length;i++){
  arr[i]=input.nextInt();
System.out.println("Print the array " + arr[i]);
}
// Calling the Function

int odd = odd(arr);
input.close();
System.out.println(" count of the odd number " + odd);
}

public static int odd(int[] a){
int count=0;

for(int i=0; i<a.length;i++){

if(a[i]%2 !=0)
count++;
}
return count;
}

}


