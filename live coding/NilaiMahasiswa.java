import java.util.Scanner;

public class NilaiMahasiswa {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);

        // Memasukan JUmlah Mahasiswa
        System.out.print ("Masukkan Jumlah Mahasiswa :");
        int jumlahMahasiswa = input.nextInt();

        int [] nilai = new int [jumlahMahasiswa];
        int totalNilai = 0;
        int absen =0;

        //Menampilkan Nomor Absen dan memasukan Nilai
        while (absen < jumlahMahasiswa){
            System.out.print ("Masukan Nilai Mahasiswa ke-" + (absen +1)+ ":");
            nilai [absen] = input.nextInt();
            totalNilai += nilai[absen];
            absen++;
        }

        //Menentukan status kelulusan & menampilkan data 
        System.out.println("Daftar NIlai dan Status Kelulusan Mahasiswa :");
        for (int i = 0; i < jumlahMahasiswa; i++){
            System.out.print ("Absen ke-" + (i+1)+
                " I Nilai : " + nilai [i]+
                "I Status : ");

            if (nilai[i] >=80){
                System.out.println("LULUS");
            }
            else {
                System.out.println("TIDAK LULUS");
            }
        }

        //Menghitung Rata-rata 
        double rataRata = (double)totalNilai / jumlahMahasiswa;

        //Menampilkan Total dan Rata-rata
        System.out.println("Total Nilai Mahasiswa :" + totalNilai);
        System.out.println("Rata-rata Nilai :" +rataRata);
    }
}


