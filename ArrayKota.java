import java.util.Scanner;

public class ArrayKota {
    public static void main(String[] args) {
        String kota []=
        {"Sukabumi","Cianjur","Bandung","Garut", "Tasik", "Ciamis", "Banjar", "Cilacap"};

        //Tarif per Kota = 5000
        System.out.println("Hitung Tarif Bus");
        Scanner sc = new Scanner(System.in);
        System.out.println("Terminal Berangkat:");
        String kotaAwal = sc.next();
        System.out.println("Terminal Tujuan:");
        String kotaAkhir = sc.next();
        int IndeksAwal = 0;
        int IndeksAkhir = 0;
        for(int i=0;i<kota.length;i++){
            if(kota [i].equals(kotaAwal)){
                IndeksAwal = i;
            }
            else if(kota[i].equals( kotaAkhir)){
                IndeksAkhir = i;
            }
        }

        System.out.println("Indeks Awal : " + IndeksAwal);
        System.out.println("Indeks Akhir : " + IndeksAkhir);
        int biaya = (IndeksAkhir - IndeksAwal) * 5000;
        if(biaya < 0){
            biaya = biaya * -1;
        }
        System.out.println("Tarif Bus: " + biaya);
    }
}
