public class Antrian {

    String [] data;
    int palingdepan,palingbelakang;
    int maksElement;

    public Antrian(int ukuran){
        palingdepan = 0;
        palingbelakang = 0;
        maksElement = ukuran;
        data = new String[maksElement];
    }

    public void insert(String data){
        if(palingbelakang==maksElement){
            System.out.println("Antrian Sudah Penuh");
            System.out.println(data + "Tidak Masuk Kedalam Antrian");
        }
        else{
            this.data[palingbelakang] =data;
            palingbelakang++;
        }
    }

    public String infoPalingBelakang(){
        return "Posisi paling belakang adalah : " + data [palingbelakang-1];
    }

    public String infoPalingDepan(){
        return "Posisi paling depan adalah : " + data [palingdepan];
    }

    public String remove(){
        String d = data[palingdepan];
        data[palingdepan]=null;
        palingdepan++;
        return d;
    }
    public void info(){
        for(int i=0;i<data.length;i++){
            System.out.println(i+1+"."+data[i]);
        }
    }
}
