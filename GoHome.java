public class GoHome {
    public static void main(String[] args) {
        /*Prabowo mau pergi ke rumah Jokowi, tapi tidak tahu arah kemudian dia bertanya ke seseorang untuk menunjukan arah prabowo mau mengecek petunjuk itu benar atau salah*/ 
        char gmap [][] = {
            {'*', 'P', '*', '*', '*', '*', '*',},
            {'*', '*', '*', '*', '*', '*', '*',},
            {'*', '*', '*', '*', '*', '*', '*',},
            {'*', '*', '*', '*', '*', '*', '*',},
            {'*', '*', '*', '*', '*', '*', '*',},
            {'*', '*', '*', '*', '*', '*', 'J',},
            {'*', '*', '*', '*', '*', '*', '*',},
            {'*', '*', '*', '*', '*', '*', '*',}
        };
        //L = Left, R = Right, U = Up, D = Down
        String Petunjuk = "DDDDDRRRRR"; //Benar

        int xP = 0, xJ = 0, yP = 0, yJ = 0;
        for(int i=0;i< gmap.length;i++){
            for(int j=0;j<gmap[i].length;j++){
                if ( gmap [i][j]=='P'){
                    xP = i;
                    yP = i;
                }
                else if (gmap [i][j]=='J'){
                    xJ = i;
                    yJ = j;
                }
            }
        }

        for (int i=0;i<Petunjuk.length();i++){
            char arah = Petunjuk.charAt(i);
            if (arah=='D'){
                xP++;
            }
            else if (arah=='U'){
                xP--;
            }
            else if (arah=='L'){
                yP--;
            }
            else if (arah=='R'){
                yP++;
            }
        }

        if (xP==xJ && yP==yJ){
            System.out.println("Prabowo Sampai");
        }
        else {
            System.out.println("Prabowo Nyasar");
        }
        gmap[xP-1][yP-1] = 'P';
        
    }
}
