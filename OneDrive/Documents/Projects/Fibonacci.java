import java.util.Scanner;
public class Fibonacci
{
    static int Xnum,Snum,Inum,sum;
public static void main(String[]args)
    {
        Scanner inp = new Scanner(System.in);

        System.out.println("");
        System.out.print("Enter First Term Number: ");
        Snum = inp.nextInt();

        System.out.println("");
        System.out.print("Enter Second Term Number: ");
        Inum = inp.nextInt();

        System.out.println("");
        System.out.print("Enter a Range of Sequence: ");
        Xnum = inp.nextInt();

        while(true)
        {
            if (Xnum == 0)
            {
                break;
            }
            while(true)
            {
                if (Xnum == 0)
                {
                    break;
                }
                Snum = Snum + Inum;

                System.out.println("Sequence: "+Snum);
                --Xnum;
                if (Xnum == 0)
                {
                    break;
                }
                Inum = Snum + Inum;
                System.out.println("Sequence: "+Inum);
                --Xnum;
            }
        }
    }
}

