package summitrent;

public class Transaksi {

    // Atribut
    private String idTransaksi;
    private Penyewa penyewa;
    private Alat alat;
    private int lamaSewa;
    private double totalBayar;

    // Constructor
    public Transaksi(String idTransaksi, Penyewa penyewa, Alat alat, int lamaSewa) {
        this.idTransaksi = idTransaksi;
        this.penyewa = penyewa;
        this.alat = alat;
        this.lamaSewa = lamaSewa;
        hitungTotal();
    }

    // Method menghitung total biaya
    public void hitungTotal() {
        totalBayar = alat.getHargaSewa() * lamaSewa;
    }

    // Getter
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Penyewa getPenyewa() {
        return penyewa;
    }

    public Alat getAlat() {
        return alat;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    // Setter
    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public void setPenyewa(Penyewa penyewa) {
        this.penyewa = penyewa;
    }

    public void setAlat(Alat alat) {
        this.alat = alat;
    }

    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
        hitungTotal();
    }

    // Menampilkan data transaksi
    public void tampilTransaksi() {
        System.out.println("==============================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Nama Penyewa : " + penyewa.getNama());
        System.out.println("Nama Alat    : " + alat.getNamaAlat());
        System.out.println("Lama Sewa    : " + lamaSewa + " Hari");
        System.out.println("Total Bayar  : Rp " + totalBayar);
        System.out.println("==============================");
    }
}