public class ArrayBioskop {
    public static void main(String[] args) {
        char kursi [] = {'L', 'P', 'L', 'L', 'P', 'L', 'L', 'P'};
        //permasalahan => menghitung jumlah penonton L & P
        //permasalahan => Berapa Jumlah Kursi yang kosong
        //Pemaslahan =>
        //Jika harga per tiket = 35.000, hitung total pendapat
        
        int hargaTiket = 35000;
        int totalL = 0;
        int totalP = 0;
        int totalK = 0;

        for(int i=0; i<kursi.length; i++){
            if(kursi[i] == 'L'){
                totalL++;
            }
            else if(kursi[i] == 'P'){
                totalP++;
            }
            else if(kursi[i] == 'K'){
                totalK++;
            }
        }

        System.out.println("Total L" + totalL);
        System.out.println("Total P" + totalP);
        System.out.println("Total K" + totalK);
        System.out.println("Total Semua Penonton" + (totalL + totalP));
        System.out.println("Total Kursi" + (totalL + totalP + totalK));
        int totalPendapat = (totalL + totalP) * hargaTiket;
        System.out.println("Total pendapat: " + totalPendapat);
    }
}