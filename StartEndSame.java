import java.util.Scanner;

public class StartEndSame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        if (str.length() > 0 &&
            str.charAt(0) == str.charAt(str.length() - 1)) {
            System.out.println("Starts and ends with same character");
        } else {
            System.out.println("Different start and end");
        }

        sc.close();
    }
}
