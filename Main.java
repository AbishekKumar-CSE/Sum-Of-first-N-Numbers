import java.util.Scanner;

public class Main {

    public static int getNumberResult(int number) {
        int result = (number * (number + 1)) / 2;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int number = sc.nextInt();

        int result = getNumberResult(number);

        System.out.println(result);

        sc.close();
    }
}
