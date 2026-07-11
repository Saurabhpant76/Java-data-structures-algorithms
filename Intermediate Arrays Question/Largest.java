Question 3: Find largest element in array.

Input: [5, 9, 2, 15, 7]
Output: 15

import java.util.Scanner;

public class Largest{
public static void main(String[]args){

Scanner input = new Scanner(System.in);

System.out.println("Welcome to the finding the largest number in array :");
System.out.println("Enter the size of the array:");
 int z=input.nextInt();

int[] arr= new int[z];
System.out.println("Enter the number of element:");

for(int i=0;i<arr.length;i++){
arr[i]=input.nextInt();
}
int lar=larger(arr);
System.out.println("The largest number in array is " +lar);

}
  public static int larger(int[] a){

   int max=a[0];
   for(int i=1;i<a.length;i++){
    if(a[i]>max){
    max=a[i];
}
}
   return max;

}


}
 


// Happy coding 
