import java.util.Scanner;
import java.util.Stack;

class TugasNavigasiBrowser {
    private Stack<String> backStack;
    private Stack<String> forwardStack;
    private String currentPage;

    

    public TugasNavigasiBrowser() {
        backStack = new Stack<>();
        forwardStack = new Stack<>();
        currentPage = null;
    }

    public void visit(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        forwardStack.clear(); // Kosongkan forward stack saat visit halaman baru
        System.out.println("Anda sekarang berada di halaman " + url);
    }

    public void back() {
        if (backStack.isEmpty()) {
            System.out.println("Anda sudah dihalaman paling belakang");
        } else {
            forwardStack.push(currentPage);
            currentPage = backStack.pop();
            System.out.println("Anda sekarang berada di halaman " + currentPage);
        }
    }

    public void forward() {
        if (forwardStack.isEmpty()) {
            System.out.println("Anda sudah dihalaman paling depan");
        } else {
            backStack.push(currentPage);
            currentPage = forwardStack.pop();
            System.out.println("Anda sekarang berada di halaman " + currentPage);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        TugasNavigasiBrowser browser = new TugasNavigasiBrowser();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nPilih Menu:");
            System.out.println("1. Input URL");
            System.out.println("2. Forward");
            System.out.println("3. Back");
            System.out.println("4. Exit");
            System.out.print("Menu : ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline setelah nextInt

            if (choice == 1) {
                System.out.print("input URL : ");
                String url = scanner.nextLine();
                browser.visit(url);
            } else if (choice == 2) {
                browser.forward();
            } else if (choice == 3) {
                browser.back();
            } else if (choice == 4) {
                System.out.println("Keluar dari program.");
                break;
            } else {
                System.out.println("Pilihan tidak valid. Silakan pilih 1-4.");
            }
        }

        scanner.close();
    }
}

