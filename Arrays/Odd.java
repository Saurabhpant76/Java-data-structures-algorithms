import java.util.Scanner;

public class Odd{

	public static void main(String[]args){

	Scanner scanner=new Scanner(System.in);

	System.out.println("enter the number:");
          int number=scanner.nextInt();

         findodd(number);
           scanner.close();

}
public static void findodd(int number){
	if(number %2 !=0){
	System.out.println("The number is odd :");
}
         else{
                System.out.println("The number is even:");
               

}
}
}
