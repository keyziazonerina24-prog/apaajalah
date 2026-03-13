import java.util.Scanner;
import java.util.Stack;

class BrowserNavigation {
    private Stack<String> backStack;
    private Stack<String> forwardStack;
    private String currentPage;

    public BrowserNavigation() {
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