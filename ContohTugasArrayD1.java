public class ContohTugasArrayD1 {
    public static void main(String[] args) {
        int[] nilai = {80, 90, 75, 85, 100};
        int total = 0;
        
        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }
        
        double rataRata = (double) total / nilai.length;
        System.out.println("Nilai rata-rata: " + rataRata);
    }
}


