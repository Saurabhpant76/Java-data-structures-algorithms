import java.util.Scanner;

public class Parameter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int first = sc.nextInt();

        System.out.print("Enter the second number: ");
        int second = sc.nextInt();

        int num = sumTwoNumber(first, second);

        System.out.println("Sum = " + num);

        sc.close();
    }

    public static int sumTwoNumber(int first, int second) {
        int sum = first + second;
        return sum;
    }
}