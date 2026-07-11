Question 10: Sum of even numbers only

Input: [1,2,3,4,5,6]
Output: 12

import java.util.Scanner;

public class Sumeven {

public Static void main(String[]args){

Scanner input = new Scanner(System.in);

System.out.println("Welcome to the Sum of the even sum in an array :");

System.out.println("Enter the size of the array: ");
int z=input.nextInt();

int[] arr = new int[z];

System.out.println("enter the element of the array:");
 


for(int i=0;i<arr.length;i++){
arr[i]= input.nextInt();

}
  // calling the function..........

int even= evensum(arr);
System.out.println("The Sum of the even number is :" +even);

input.close();
}
public static int evensum(int[] a){

int sum=0;

for(int i=0;i<a.length;i++){
 
  if (a[i]%2==0) {

    sum +=arr[];
}
}
 return sum ;
 
}

}


// Happy coding

