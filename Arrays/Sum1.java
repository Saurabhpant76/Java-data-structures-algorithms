import java.util.Scanner;

public class Sum1{

public static void main(String[]args){

Scanner scanner= new Scanner(System.in);

System.out.println("Enter the first Number:");

int first=scanner.nextInt();

System.out.println("Enter the Second Number:");
int Second=scanner.nextInt();
//Calling the Fuction  
int num= sumoftwonumber(first,Second);

System.out.println("The sum of the number is :" + num);
 


} 

// Created a Fuction Name as Sum of twonumber
public static int sumoftwonumber(int First,int Second){
    int sum= First+Second;
    return sum;
}
}