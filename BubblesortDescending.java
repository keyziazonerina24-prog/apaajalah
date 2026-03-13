public class BubblesortDescending {
    public static void main(String[] args) {
        String[] kota = {
            "Semarang", "Malang", "Jakarta",
            "Cianjur", "Bogor", "Denpasar"
        };

        for (int i = 0; i < kota.length - 1; i++) {
            for (int j = 0; j < kota.length - i - 1; j++) {
                if (kota[j].compareTo(kota[j + 1]) < 0) {
                    String temp = kota[j];
                    kota[j] = kota[j + 1];
                    kota[j + 1] = temp;
                }
            }
        }
        
        System.out.println("Hasil Pengurutan Descending:");
        for (String k : kota) {
            System.out.println(k);
        }
        
    }
}