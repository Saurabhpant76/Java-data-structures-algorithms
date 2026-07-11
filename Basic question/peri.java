import java.util.Scanner;
public class peri{
public static void main(String[]args){

Scanner input = new Scanner(System.in);

System.out.println("Enter the First Length");
int a=input.nextInt();
System.out.println("Enter the Second Length");
int b=input.nextInt();
System.out.println("Enter the Third Length");
int c=input.nextInt();
System.out.println("Enter the Fourth LEngth");
int d=input.nextInt();

int sum=a+b+c+d;


System.out.println("Perimeter of the number is :" +sum);
input.close();
}
}