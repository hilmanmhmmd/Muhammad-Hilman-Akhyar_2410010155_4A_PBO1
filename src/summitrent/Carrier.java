package summitrent;

public class Carrier extends Alat {

    // Atribut khusus Carrier
    private int volume;

    // Constructor
    public Carrier(String kodeAlat, String namaAlat, double hargaSewa, int stok, int volume) {
        super(kodeAlat, namaAlat, hargaSewa, stok);
        this.volume = volume;
    }

    // Getter
    public int getVolume() {
        return volume;
    }

    // Setter
    public void setVolume(int volume) {
        this.volume = volume;
    }

    // Override method tampilInfo()
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Volume     : " + volume + " Liter");
    }
}