// import java.util.LinkedList;
// import java.util.Scanner;

// class Buku {
//     String kode;
//     String judul;
//     String penulis;

//     public Buku(String kode, String judul, String penulis) {
//         this.kode = kode;
//         this.judul = judul;
//         this.penulis = penulis;
//     }

//     @Override
//     public String toString() {
//         return "Kode: " + kode + ", Judul: " + judul + ", Penulis: " + penulis;
//     }
// }

// public class MiniSistemPerpustakaan {
//     LinkedList<Buku> daftarBuku = new LinkedList<>();

//     // Menambah buku
//     public void tambahBuku(String kode, String judul, String penulis) {
//         Buku bukuBaru = new Buku(kode, judul, penulis);
//         daftarBuku.add(bukuBaru);
//         System.out.println("Buku berhasil ditambahkan.");
//     }

//     // Menghapus buku berdasarkan kode
//     public void hapusBuku(String kode) {
//         for (int i = 0; i < daftarBuku.size(); i++) {
//             if (daftarBuku.get(i).kode.equals(kode)) {
//                 daftarBuku.remove(i);
//                 System.out.println("Buku dengan kode " + kode + " berhasil dihapus.");
//                 return;
//             }
//         }
//         System.out.println("Buku dengan kode " + kode + " tidak ditemukan.");
//     }

//     // Mencari buku berdasarkan judul
//     public void cariBuku(String judul) {
//         boolean found = false;
//         for (Buku buku : daftarBuku) {
//             if (buku.judul.equalsIgnoreCase(judul)) {
//                 System.out.println("Buku ditemukan: " + buku);
//                 found = true;
//             }
//         }
//         if (!found) {
//             System.out.println("Buku dengan judul " + judul + " tidak ditemukan.");
//         }
//     }

//     // Mengupdate data buku berdasarkan kode
//     public void updateBuku(String kode, String judulBaru, String penulisBaru) {
//         for (Buku buku : daftarBuku) {
//             if (buku.kode.equals(kode)) {
//                 buku.judul = judulBaru;
//                 buku.penulis = penulisBaru;
//                 System.out.println("Data buku berhasil diupdate.");
//                 return;
//             }
//         }
//         System.out.println("Buku dengan kode " + kode + " tidak ditemukan.");
//     }

//     // Menampilkan seluruh buku secara berurutan
//     public void tampilkanBuku() {
//         if (daftarBuku.isEmpty()) {
//             System.out.println("Daftar buku masih kosong.");
//         } else {
//             System.out.println("Daftar Buku Perpustakaan:");
//             for (Buku buku : daftarBuku) {
//                 System.out.println(buku);
//             }
//         }
//     }

//     // Menghitung jumlah total buku
//     public int jumlahBuku() {
//         return daftarBuku.size();
//     }


//     public static void main(String[] args) {
//         MiniSistemPerpustakaan perpustakaan = new MiniSistemPerpustakaan();
//         Scanner scanner = new Scanner(System.in);

//         while (true) {
//             System.out.println("\n===== Mini Sistem Daftar Buku Perpustakaan =====");
//             System.out.println("1. Tambah Buku");
//             System.out.println("2. Hapus Buku");
//             System.out.println("3. Cari Buku");
//             System.out.println("4. Update Buku");
//             System.out.println("5. Tampilkan Semua Buku");
//             System.out.println("6. Jumlah Total Buku");
//             System.out.println("7. Keluar");
//             System.out.print("Pilih menu: ");
//             int pilihan = scanner.nextInt();
//             scanner.nextLine(); // consume newline

//             switch (pilihan) {
//                 case 1:
//                     System.out.print("Masukkan kode buku: ");
//                     String kode = scanner.nextLine();
//                     System.out.print("Masukkan judul buku: ");
//                     String judul = scanner.nextLine();
//                     System.out.print("Masukkan penulis buku: ");
//                     String penulis = scanner.nextLine();
//                     perpustakaan…
//             }
//     }
// }
