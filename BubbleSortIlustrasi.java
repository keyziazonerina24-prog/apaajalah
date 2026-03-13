public class BubbleSortIlustrasi {
    public static void main(String[] args) {

        int[] data = {100, 90, 73, 60, 2, 41};
        int n = data.length;

        System.out.println("Data Awal:");
        printArray(data);
        System.out.println();

        for (int i = 0; i < n - 1; i++) {
            System.out.println("Fase " + (i + 1));
            for (int j = 0; j < n - i - 1; j++) {
                if (data[j] < data[j + 1]) {
                    // Tukar
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
                printArray(data);
            }
            System.out.println();
        }

        System.out.println("Hasil Akhir:");
        printArray(data);
    }

    static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}