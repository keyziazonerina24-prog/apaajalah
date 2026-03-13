import java.util.ArrayList;
import java.util.Scanner;

public class PeminjamanBuku {
    public static void main (String[]args){
        Scanner input = new Scanner (System.in);
        ArrayList<Integer>jumlahBuku = new ArrayList<>(null);

        int totalBuku = 0;
        String lanjut;

        //input data peminjaman buku
        do{
            System.out.print("Masukan jumlah buku yang dipinjam pengunjung : ");
            int buku = input.nextInt();
            jumlahBuku.add(buku);
            totalBuku += buku;

            System.out.print("Apakah ingin Menambah Data? ");
            lanjut = input.next();
        }
        while (lanjut.equalsIgnoreCase("y"));

        //menampilkan data peminjaman
        System.out.println("Daftar Peminjaman Buku :");
        for (int i =0; i <jumlahBuku.size(); i++){
            System.out.println("Pengunjung ke-" + (i + 1) + "meminjam" + jumlahBuku.get(i) + "buku");
        }

        // Menghitung rata rata
        double rataRata = (double) totalBuku / jumlahBuku.size();

        //menampilkan total dan rata ratanya
        System.out.println("Total Buku Yang dipinjam :" + totalBuku);
        System.out.println("Rata - rata per pengunjung :" + rataRata);
    }
}