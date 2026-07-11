import java.util.Scanner;
public class Sumofdigit{
public static void main(String[]args){

// 34%10=4

// so i use modules so solve this this type of problem .

      // int sum=n%10;
     // for(int sum=0;)

Scanner input = new Scanner(System.in);
System.out.println("Welcome of Sum of Digits:");
System.out.println("Please enter your number:");
int num=input.nextInt();
int sum=sumofDigits(num);
System.out.println("Sum of the Digits:" +sum);

}
	public static int sumofDigits(int num){
	int sum=0;     
        while(num>0){
	sum+=num%10;    // it will take the last digit of the number
         num/=num;       // it will take the number which is remain in the given number  
	   

}
         return sum;
}
}