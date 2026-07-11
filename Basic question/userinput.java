import java.util.Scanner;
public class userinput{
public static void main(String[]args){

Scanner scanner = new Scanner(System.in);
System.out.print("Please Enter your Name: ");

String name=scanner.nextLine();

System.out.println("Welcome " + name );

System.out.println(name + ",Also give me age of yours");
int age= scanner.nextInt();
System.out.println("Your age" + age);


scanner.close();
}

}