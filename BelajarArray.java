import java.util.Arrays;

public class BelajarArray {
    public static void main(String[] args) {
        String students [] = new String[5];

        students [0] = "Andi";
        students [1] = "Robi";
        students [2] = "Erwin";
        students [3] = "Irvan";
        students [3] = "Ardi";

        int scores [] = {100,90,60,70,51};
        //rata-rata 

        //Mengakses Nilai Array
        System.out.println("Nilai" + students [0] + "=" + scores [0]);
        
        //Mengakses Semua Nilai
        System.out.println(Arrays.toString(students));

        //Menggunakan Looping
        for(int i=0;i<students.length;i++){
            System.out.println(students[i]);
        }

        //Mencari nilai rata-rata
        int total = 0;
        for(int i=0;i<scores.length;i++){
            total = total + scores[i];
        }

        double rata2 = (double)total / scores.length;
        System.out.println("Rata-rata = " + rata2);
    }

}
