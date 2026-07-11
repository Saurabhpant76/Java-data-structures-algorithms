// Searching in Array.
import java.util.Scanner;
public class ArrayUtility{
public static void main(String[]args){
Scanner input = new Scanner(System.in);
    int[] arr ={3,5,6,7,5,53,43,2,34,1,12,14,13};
    
System.out.println("Welcome to Array Searching\n");
  
System.out.println("Enter the number you want to search");
int num = input.nextInt();
boolean isFound =isFound(arr,num);
if(isFound){
	System.out.println("Your number was found in the array");
}else{
  System.out.println("Your number is not found in array");
}
   

}
public static boolean isFound(int[]arr , int num){
    int index =0;
while(index<arr.length){
if(arr[index]==num){
   return true;
}
    index++;
}
    return false;
}


}