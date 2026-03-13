import java.util.LinkedList;

public class TugasLinkedList {
    public static void main(String[] args) {

        // Membuat 3 Linked List
        LinkedList<Integer> list1 = new LinkedList<>();
        LinkedList<Integer> list2 = new LinkedList<>();
        LinkedList<Integer> list3 = new LinkedList<>();

        // Mengisi data
        list1.add(10);
        list1.add(20);
        list1.add(30);

        list2.add(5);
        list2.add(15);
        list2.add(25);

        list3.add(1);
        list3.add(2);
        list3.add(3);
        list3.add(4);

        // Menyimpan panjang masing-masing list
        int size1 = list1.size();
        int size2 = list2.size();
        int size3 = list3.size();

        System.out.println("Panjang List 1 : " + size1);
        System.out.println("Panjang List 2 : " + size2);
        System.out.println("Panjang List 3 : " + size3);
        System.out.println();

        // Mengecek apakah semua panjang sama
        if (size1 == size2 && size2 == size3) {
            System.out.println("Semua Linked List memiliki panjang yang sama");
            System.out.println("List 1 : " + list1);
            System.out.println("List 2 : " + list2);
            System.out.println("List 3 : " + list3);
        } 
        // Jika ada yang paling panjang
        else {
            int max = Math.max(size1, Math.max(size2, size3));

            System.out.println("Linked List dengan panjang paling besar:");

            if (size1 == max) {
                System.out.println("List 1 : " + list1);
            }
            if (size2 == max) {
                System.out.println("List 2 : " + list2);
            }
            if (size3 == max) {
                System.out.println("List 3 : " + list3);
            }
        }
    }
}
