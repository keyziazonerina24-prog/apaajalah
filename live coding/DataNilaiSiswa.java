import java.util.Scanner;

public class DataNilaiSiswa {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        //input jumlah siswa 
        System.out.print ("Masukan Jumlah Siswa :");
        int jumlahSiswa = input.nextInt();

        //deklarasi array nilai
        int[]nilai = new int [jumlahSiswa];
        int total = 0;

        //input nilai siswa
        for (int i = 0; i < jumlahSiswa; i ++){
            System.out.print("Masukkan Nilai Siswa Absen ke-" + (i+1)+":");
            nilai[i] = input.nextInt();
        }

        //menampilkan data siswa
        System.out.println("Daftar Nilai dan Status Kelulusan :");
        for (int i = 0; i <jumlahSiswa; i++){
            System.out.print("Absen ke-" + (i+1) + "| Nilai:" + nilai [i] + "| Status:");

            if(nilai[i]>=75){
                System.out.println("LULUS");
            }
            else{
                System.out.println("TIDAK LULUS");
            }
        }

        //Menghitung Rata-rata
        double rataRata = (double) total / jumlahSiswa;

        //menampilkan total dan rata ratanya
        System.out.println("Total Nilai Siswa :" + total);
        System.out.println("Rata-rata Nilai Siswa :" + rataRata);
    }
}