import java.util.Scanner;

public class PenerimaanProgrammer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nilai Coding: ");
        int coding = sc.nextInt();
        sc.nextLine();
        System.out.print("Nilai Interview (A/B/C...): ");
        String interview = sc.nextLine().toUpperCase();

        String hasilCoding;
        if (coding > 80) {
            hasilCoding = "LOLOS";
        } else if (coding >= 60) {
            hasilCoding = "DIPERTIMBANGKAN";
        } else {
            hasilCoding = "GAGAL";
        }

        boolean hasilInterview = interview.equals("A") || interview.equals("B");

        if ((hasilCoding.equals("LOLOS") || hasilCoding.equals("DIPERTIMBANGKAN")) && hasilInterview) {
            System.out.println("Selamat Kamu Berhasil Menjadi Calon Programmer");
        } else {
            System.out.println("Maaf Kamu Belum Berhasil Menjadi Calon Programmer");
        }
    }
}
