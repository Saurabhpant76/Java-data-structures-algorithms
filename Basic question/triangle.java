import java.util.Scanner;
public class triangle{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter the Breadth of the Triangle:");
int Breadth=sc.nextInt();
System.out.println("Enter the Height of the Triangle:");
int Height=sc.nextInt();

float Area = (Breadth * Height) / 2.0f;

System.out.println("Area of the Triangle is:" +Area);

sc.close();

}
}