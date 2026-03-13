public class MatriksIdentitas {
    public static void main(String[] args) {
        int baris = 10;
        int kolom = 10;

        int matriks [][] = new int [baris][kolom];

        for (int i=0;i<matriks.length;i++){
            for (int j=0;j<matriks[i].length;j++){
                if (i==j){
                    matriks[i][j] = 1;
                }
                else {
                    matriks[i][j] = 0;
                }
                System.out.print(matriks[i][j]);
            }
            System.out.println();
        }
    }
}
