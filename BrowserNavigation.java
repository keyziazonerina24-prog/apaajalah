   import java.util.Scanner;
import java.util.Stack;

public class BrowserNavigation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<String> backStack = new Stack<>();
        Stack<String> forwardStack = new Stack<>();
        String currentPage = null;

        while (true) {
            System.out.println("Pilih Menu:");
            System.out.println("1. Input URL");
            System.out.println("2. Forward");
            System.out.println("3. Back");
            System.out.println("4. Exit");
            System.out.print("Menu: ");
            int menu = scanner.nextInt();
            scanner.nextLine(); // Membaca newline setelah nextInt

            switch (menu) {
                case 1:
                    // Input URL baru
                    if (currentPage != null) {
                        backStack.push(currentPage);
                    }
                    System.out.print("Input URL: ");
                    currentPage = scanner.nextLine();
                    forwardStack.clear();
                    System.out.println("Output: Anda sekarang berada di halaman " + currentPage);
                    break;
                case 2:
                    // Forward
                    if (forwardStack.isEmpty()) {
                        System.out.println("Output: Anda sudah di halaman paling depan");
                    } else {
                        backStack.push(currentPage);
                        currentPage = forwardStack.pop();
                        System.out.println("Output: Anda sekarang berada di halaman " + currentPage);
                    }
                    break;
                case 3:
                    // Back
                    if (backStack.isEmpty()) {
                        System.out.println("Output: Anda sudah di halaman paling belakang");
                    } else {
                        forwardStack.push(currentPage);
                        currentPage = backStack.pop();
                        System.out.println("Output: Anda sekarang berada di halaman " + currentPage);
                    }
                    break;
                case 4:
                    // Exit
                    System.out.println("Program selesai.");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Menu tidak valid. Silakan pilih menu 1-4.");
                    break;
            }
            System.out.println();
        }
    }
}