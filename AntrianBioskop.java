public class AntrianBioskop {
    public static void main(String[] args) {
        Antrian antri1 = new Antrian(5);
        antri1.insert("Andi");
        antri1.insert("Budi");
        antri1.insert("Caca");
        antri1.insert("Dedi");
        antri1.insert("Eka");
        antri1.insert("Feri");
    
        antri1.info();

        System.out.println(antri1.infoPalingBelakang());
        System.out.println(antri1.infoPalingDepan());

        System.out.println("---------------------------");

        antri1.remove();
        antri1.info();

        System.out.println(antri1.infoPalingBelakang());
        System.out.println(antri1.infoPalingDepan());
    }

    
}
