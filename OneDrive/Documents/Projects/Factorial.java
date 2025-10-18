import java.util.Scanner;
public class Factorial
{
    static int num1,num2,sum;
public static void main(String[]args)
    {
        Scanner inp = new Scanner(System.in);

        System.out.println("");
        System.out.print("Enter a Number: ");
        num1 = inp.nextInt();
        num2 = num1;
        while(true)
        {
            if (num2 == 1)
            {
                System.out.println("The Factorial of "+num1+"! is "+sum);
                break;
            }

            if (num1 == num2)
            {
                --num2;
                sum = num1 * num2;
            }else if (num1 != num2)
            {
                --num2;
                sum = sum * num2;
            }
        }
    }
}