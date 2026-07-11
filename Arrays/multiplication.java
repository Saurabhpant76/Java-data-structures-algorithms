import java.util.Scanner;
public class multiplication{
public static void main(String[]args){
   Scanner scanner=new Scanner(System.in);
 System.out.println("Enter the First Number:");
int a = scanner.nextInt();

System.out.println("Enter the Second Number:");
 int b= scanner.nextInt();
 int num=multiply(a,b);
  System.out.println("The multiplication of the number:" + num);
}

public static int multiply(int a,int b){
     int num=a*b;
      return num;
   
}
}