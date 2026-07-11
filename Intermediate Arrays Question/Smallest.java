Question 4: Find smallest element in array

Input: [5, 9, 2, 15, 7]
Output: 2

import java.util.Scanner;

public class Smallest{

public static void main(String[]agrs){

Scanner input= new Scanner(System.in);

System.out.println("Welcome to the Finding the Smallest element:");

System.out.println("Enter the size of the Array: ");
int z=input.nextInt();

int[] arr = new int[z];

System.out.println("Enter the number of element:");

for(int i=0;i<arr.length;i++){
arr[i]=input.nextInt();

}
 int min=Smallestelement(arr);

System.out.println("The Smallest array element is :" +min);

input.close();


}

 public static int Smallestelement(int [] a){
 
int min = a[0];
for(int i=1;i<a.length;i++){

if(a[i]<min){
min=a[i];

}
}

  return min;
}

}


