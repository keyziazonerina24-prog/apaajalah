public class HotelAmaris {
    public static void main(String[] args) {
        
        char kamar[][] = {
            {'*', '*', '*', '*', 'X'}, //Lantai 1
            {'*', '*', '*', '*', '*'}, //Lantai 2
            {'*', '*', '*', '*', '*'}, //Lantai 3
            {'*', '*', '*', 'X', '*'}, //Lantai 4
        };

        int kosong = 0;
        // for (int i = 0; < kamar.length; i++){     //per lantai
        for (int i = kamar.length - 1; i >= 0; i--) {
            for (int j = 0; j < kamar [i].length; j++){
                if (kamar[i][j]== 'X'){
                    System.out.println(" Tamu Berada Dilantai " + (i+1) + "kamar" + (j+1));
                }
                else if (kamar[i][j] == '*');
                kosong++;
            }
        }
        System.out.println("Jumlah kamar yang tersedia adalah" + kosong + "kamar");
    }
}
