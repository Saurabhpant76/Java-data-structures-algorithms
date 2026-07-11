// factorial of a number 

//0!= 1
//1!=1*1
//2!=1*2

import java.util.Scanner;
public class factorialofanumber{
public static void main(String[]args){
Scanner scanner=new Scanner(System.in);
System.out.println("Enter the Number :");
int num =scanner.nextInt();

int z=factor(num);
System.out.println("The factorial of the number is :" + z);
 
}

public static int factor(int z ){

int fact=1;
for(int i=1;i<=z;i++){
fact = fact*i;
}
return fact;

}

}