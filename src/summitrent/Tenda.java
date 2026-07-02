package summitrent;

public class Tenda extends Alat {

    // Atribut khusus Tenda
    private int kapasitas;

    // Constructor
    public Tenda(String kodeAlat, String namaAlat, double hargaSewa, int stok, int kapasitas) {
        super(kodeAlat, namaAlat, hargaSewa, stok);
        this.kapasitas = kapasitas;
    }

    // Getter
    public int getKapasitas() {
        return kapasitas;
    }

    // Setter
    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    // Override method tampilInfo()
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Kapasitas  : " + kapasitas + " Orang");
    }
}