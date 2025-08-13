import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String message = """
                WELCOME!!!
                Enter any number of your choice to check if it is even or odd
                """;
        System.out.println(message);

        /* Take a number input from user */
        int number = scanner.nextInt();

        /* Check if the number is even or odd */
        findEvenOrOddNumber(number);

    }
    public static void findEvenOrOddNumber(int number){
        if (number % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }

}