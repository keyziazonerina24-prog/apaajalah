public class Motor {

    String warna;
    int kecepatan;
    String merk;
    boolean isOn = false;
    
    /**
     * Method dibagi menjadi 2
     * 1. setter : meberi nilai ke atribut (void)
     * 2. Getter : mengambil nilai atribut (tipe data) 
     */

     public void setMotor(String w, int v, String merk){
        warna = w;
        kecepatan = v;
        this.merk = merk;  
     }

     public String getWarna (){
        return warna;
     }

     public int getKecepatan (){
        return kecepatan;
     }

     public String getMerk (){
        return merk;
     }

     public void setOn(){
        isOn = true;
     }

     public void setOff(){
        isOn = false;
        kecepatan = 0;
     }

     public void setKecepatan(int v){
        if(isOn){
            kecepatan += v;
        }
        else{
            System.out.println("Motor Belum Menyala");
        }
     }

     public void infoMotor (){
        System.out.println("merk :" + getMerk());
        System.out.println("warna :" + getWarna());
        System.out.println("Kecepatan :" + getKecepatan() + "KM/H");
     }
}
