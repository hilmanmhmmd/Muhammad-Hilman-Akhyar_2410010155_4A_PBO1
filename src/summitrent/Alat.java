package summitrent;

public class Alat {

    // Atribut
    private String kodeAlat;
    private String namaAlat;
    private double hargaSewa;
    private int stok;

    // Constructor
    public Alat(String kodeAlat, String namaAlat, double hargaSewa, int stok) {
        this.kodeAlat = kodeAlat;
        this.namaAlat = namaAlat;
        this.hargaSewa = hargaSewa;
        this.stok = stok;
    }

    // Getter
    public String getKodeAlat() {
        return kodeAlat;
    }

    public String getNamaAlat() {
        return namaAlat;
    }

    public double getHargaSewa() {
        return hargaSewa;
    }

    public int getStok() {
        return stok;
    }

    // Setter
    public void setKodeAlat(String kodeAlat) {
        this.kodeAlat = kodeAlat;
    }

    public void setNamaAlat(String namaAlat) {
        this.namaAlat = namaAlat;
    }

    public void setHargaSewa(double hargaSewa) {
        this.hargaSewa = hargaSewa;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Method untuk menampilkan informasi alat
    public void tampilInfo() {
        System.out.println("==============================");
        System.out.println("Kode Alat  : " + kodeAlat);
        System.out.println("Nama Alat  : " + namaAlat);
        System.out.println("Harga Sewa : Rp " + hargaSewa + "/hari");
        System.out.println("Stok       : " + stok);
    }
}