import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] data = {10, 70, 5, 80, 90, 25};

        // Mengurutkan data (syarat Binary Search)
        Arrays.sort(data);

        System.out.print("Data setelah diurutkan: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();

        // Input angka yang dicari
        System.out.print("Masukkan angka yang ingin dicari: ");
        int target = input.nextInt();

        int left = 0;
        int right = data.length - 1;
        int iterasi = 0;
        boolean ditemukan = false;

        // Proses Binary Search
        while (left <= right) {
            iterasi++;

            int mid = (left + right) / 2;

            System.out.println("\nIterasi ke-" + iterasi);
            System.out.println("Left = " + left + ", Mid = " + mid + ", Right = " + right);
            System.out.println("Nilai tengah = " + data[mid]);

            if (data[mid] == target) {
                System.out.println("Angka " + target + " ditemukan pada index ke-" + mid);
                ditemukan = true;
                break;
            } else if (data[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (!ditemukan) {
            System.out.println("\nAngka " + target + " tidak ditemukan dalam data");
        }

        System.out.println("Jumlah iterasi = " + iterasi);
    }
}
