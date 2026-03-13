import java.util.Scanner;

public class KonversiNilai {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       System.out.print("masukan nilai :");
       int nilai = input.nextInt();
       String grade;

       grade = (nilai >= 85 && nilai <=100)?"A":
            (nilai >= 75 && nilai <=84)?"B":
            (nilai >= 65 && nilai <=74)?"C":
            (nilai >= 55 && nilai <=64)?"D":"E";

        System.out.println("nilai huruf." + grade );

        
            
    }
}
