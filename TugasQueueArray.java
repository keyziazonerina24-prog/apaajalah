import java.util.Scanner;

public class TugasQueueArray {
    static final int MAX = 10;
    static String[] queue = new String[MAX];
    static int size = 0;

    static Scanner input = new Scanner(System.in);

    // Tambah data (enqueue)
    static void enqueue(String data) {
        if (size >= MAX) {
            System.out.println("Antrian penuh!");
            return;
        }
        queue[size] = data;
        size++;
    }

    // Hapus elemen pertama (remove A)
    static void dequeue() {
        if (size == 0) {
            System.out.println("Antrian kosong!");
            return;
        }

        for (int i = 0; i < size - 1; i++) {
            queue[i] = queue[i + 1];
        }
        queue[size - 1] = null;
        size--;

        System.out.println("Elemen pertama dihapus.");
    }

    // Hapus elemen di posisi tertentu (misal F)
    static void deleteAtPosition(int pos) {
        if (pos < 1 || pos > size) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        for (int i = pos - 1; i < size - 1; i++) {
            queue[i] = queue[i + 1];
        }
        queue[size - 1] = null;
        size--;

        System.out.println("Data pada posisi " + pos + " dihapus.");
    }

    // Hapus semua elemen
    static void clearQueue() {
        for (int i = 0; i < MAX; i++) {
            queue[i] = null;
        }
        size = 0;
        System.out.println("Semua data dihapus.");
    }

    // Tampilkan isi antrian (harus tampil null)
    static void display() {
        System.out.println("Isi Antrian:");
        for (int i = 0; i < MAX; i++) {
            if (queue[i] == null) {
                System.out.print("null ");
            } else {
                System.out.print(queue[i] + "   ");
            }
        }
        System.out.println();
    }

    // Program utama
    public static void main(String[] args) {
        int pilih;

        do {
            System.out.println("\n=== MENU ANTRIAN ===");
            System.out.println("1. Tambah Data Antrian");
            System.out.println("2. Hapus Antrian Elemen Pertama");
            System.out.println("3. Hapus Antrian di Posisi Tertentu");
            System.out.println("4. Hapus Semua Elemen");
            System.out.println("5. Tampilkan Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan data : ");
                    String line = input.nextLine();
                    String[] data = line.split(" ");
                    for (String d : data) {
                        if (size < MAX) {
                            enqueue(d);
                        } else {
                            System.out.println("Antrian penuh!");
                            break;
                        }
                    }
                    break;

                case 2:
                    dequeue();
                    break;

                case 3:
                    System.out.print("Masukkan posisi (1-9): ");
                    int pos = input.nextInt();
                    deleteAtPosition(pos);
                    break;

                case 4:
                    clearQueue();
                    break;

                case 5:
                    display();
                    break;

                case 0:
                    System.out.println("Keluar dari program.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }
        } while (pilih != 0);
    }
}
