import java.util.Scanner;
public class Main {
    static int grade;

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println();
        System.out.print("Enter your grade (0-100): ");
        if (!inp.hasNextInt()) {
            System.out.println("Invalid input.");
            inp.close();
            return;
        }
        grade = inp.nextInt();
        inp.close();

        if (grade >= 90 && grade <= 100) {
            System.out.println("Your Grade is: A");
        } else if (grade >= 80 && grade < 90) {
            System.out.println("Your Grade is: B");
        } else if (grade >= 70 && grade < 80) {
            System.out.println("Your Grade is: C");
        } else if (grade >= 60 && grade < 70) {
            System.out.println("Your Grade is: D");
        } else if (grade >= 0 && grade < 60) {
            System.out.println("Your Grade is: F");
        } else {
            System.out.println("Invalid grade entered.");
        }
    }
}