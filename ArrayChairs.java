public class ArrayChairs {
    public static void main(String[] args) {
        char chairs [][] = {
            {'L', 'P', 'L', 'L', 'L', 'P', ' ', ' '},
            {'P', 'L', 'L', 'L', 'L', 'P', 'P', 'P'},
            {'L', 'P', 'L', 'L', 'L'},
            {'L', 'P', 'L', 'L', 'L'},
            {'L', 'P', 'L', 'L', 'L', 'P', 'L', 'P'}
        };
        int pnjngData = chairs.length;
        System.out.println("Panjang Data :" + pnjngData);
        //Panjangnya Data = ?? => 5
        int totalL = 0;
        int totalP = 0;
        int totalK = 0;

        for(int i=0;i<chairs.length;i++){
            for(int j=0;j<chairs.length;j++){
                if(chairs[i][j]=='L'){
                    totalL++;
                }
                else if(chairs[i][j]=='P'){
                    totalP++;
                }
                else{
                    totalK++;
                }
            }
        }
        System.out.println("Jumlah Laki-laki :" + totalL);
        System.out.println("Jumlah Perempuan :" + totalP);
        System.out.println("Jumlah Kursi Kosong :" + totalK);
    }
}
