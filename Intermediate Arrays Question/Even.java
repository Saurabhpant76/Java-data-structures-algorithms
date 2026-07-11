Question 5: Count even numbers in array 

Input: [2, 3, 4, 5, 6]
Output: 3

import java.util.Scanner;

public class Even{

public static void main(String[]args){

Scanner input = new Scanner(System.in);


System.out.println("Welcome to the even count in array :");

System.out.println("Enter the size of the Array: ");

int z = input.nextInt();

int[] arr=new int[z];

System.out.println("Enter the element of the array: ");

for(int i=0;i<arr.length;i++){
arr[i]=input.nextInt();


}

int even = Even(arr);
System.out.println("Print the count of the even number " +even);

input.close();

// yha pe hum ky kr rhe h ki element print kr diye hai



}

public static int Even(int[]a){
 
   int count=0;
 for(int i=0;i<a.length;i++ ){
 
if (int a[i] %2 ==0) {

     count++;


   }
}

return count;


   }
}





