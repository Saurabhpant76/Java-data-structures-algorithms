import java.util.Scanner;

public class Sumofodd{

	public static void main(String[]args){

	Scanner scanner=new Scanner(System.in);

	System.out.println("Welocme to odd sum");
 		System.out.println("Please enter your number");

          int num=scanner.nextInt();
	   int sum=oddsum(num);
           
System.out.println("OddSum till " + num +" is " + sum);
           scanner.close();

}
public static int oddsum(int num){
int sum=0;
int i=1;
while(i<=num){
	sum+=i;
        i+=2;
}
return sum;
}

}
