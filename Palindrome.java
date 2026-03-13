import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=== Pilihan Tugas Palindrome ===");
            System.out.println("1. Cek kata/kalimat palindrome");
            System.out.println("2. Cari angka palindrome terdekat berikutnya (> input)");
            System.out.println("0. Keluar");
            System.out.print("Pilih (0/1/2): ");
            int pilihan = -1;
            try {
                pilihan = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Input tidak valid. Masukkan angka 0, 1, atau 2.\n");
                continue;
            }

            if (pilihan == 0) {
                System.out.println("Selesai. Terima kasih!");
                break;
            } else if (pilihan == 1) {
                System.out.print("Masukkan kata/kalimat: ");
                String teks = sc.nextLine();
                if (isPalindromeString(teks)) {
                    System.out.println("Hasil: \"" + teks + "\" adalah PALINDROME.\n");
                } else {
                    System.out.println("Hasil: \"" + teks + "\" BUKAN palindrome.\n");
                }
            } else if (pilihan == 2) {
                System.out.print("Masukkan angka (bilangan bulat >= 0): ");
                String s = sc.nextLine().trim();
                long n;
                try {
                    n = Long.parseLong(s);
                    if (n < 0) {
                        System.out.println("Masukkan harus >= 0.\n");
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println("Input bukan angka yang valid.\n");
                    continue;
                }
                long result = nextPalindromeNumber(n);
                System.out.println("Angka palindrome terdekat berikutnya setelah " + n + " adalah: " + result + "\n");
            } else {
                System.out.println("Pilihan tidak tersedia.\n");
            }
        }

        sc.close();
    }

    /**
     * Cek apakah sebuah string adalah palindrome.
     * Mengabaikan spasi, tanda baca, dan case (hanya mempertimbangkan huruf & angka).
     */
    public static boolean isPalindromeString(String s) {
        if (s == null) return false;
        int i = 0, j = s.length() - 1;
        while (i < j) {
            // Maju sampai menemukan karakter alnum di kiri
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            // Mundur sampai menemukan karakter alnum di kanan
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if (i < j) {
                char a = Character.toLowerCase(s.charAt(i));
                char b = Character.toLowerCase(s.charAt(j));
                if (a != b) return false;
                i++; j--;
            }
        }
        return true;
    }

    /**
     * Mengembalikan true jika angka n (>=0) adalah palindrome.
     * Untuk keamanan dari overflow, pakai long dan konversi ke string.
     */
    public static boolean isPalindromeNumber(long n) {
        if (n < 0) return false;
        String s = Long.toString(n);
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }

    /**
     * Cari angka palindrome terdekat berikutnya yang lebih besar dari n.
     * Pendekatan sederhana: increment sampai ketemu palindrome.
     * Efisien untuk input umum (tidak ekstrem besar). Jika butuh performa untuk n sangat besar,
     * algoritma pembentukan palindrome bisa digunakan.
     */
    public static long nextPalindromeNumber(long n) {
        long candidate = n + 1;
        // Hindari infinite loop pada overflow
        while (candidate > 0) {
            if (isPalindromeNumber(candidate)) return candidate;
            candidate++;
        }
        // Jika overflow atau tidak ditemukan (amat tidak mungkin untuk penggunaan normal)
        throw new ArithmeticException("Tidak dapat menemukan palindrome berikutnya (overflow).");
    }
}
