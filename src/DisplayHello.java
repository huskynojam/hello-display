import java.util.Scanner;

public class DisplayHello {
    public static void main(String[] args) throws Exception {
        System.out.println("Enter your name: ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println("Hello "+ name);
    }
}
