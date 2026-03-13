public class ArrayCouple {
    public static void main(String[] args) {
        char kursi [] = {'L', 'P', 'L', 'L', 'P', 'L', 'L', 'P'};

        //hitung jumlah penonton yangberpasangan
        int totalCouple=0;
        for(int i = 0;i<kursi.length-1;i++){
            if(kursi[i]!=kursi[i+1]){
                totalCouple++;
            }
        }
        System.out.println("Jumlah Couple: " + totalCouple);
    }
}
