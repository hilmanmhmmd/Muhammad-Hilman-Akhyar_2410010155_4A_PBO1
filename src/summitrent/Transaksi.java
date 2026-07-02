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

    // Menghitung total biaya
    public void hitungTotal() {
        totalBayar = alat.getHargaSewa() * lamaSewa;
    }

    // Menampilkan transaksi
    public void tampilTransaksi() {
        System.out.println("==============================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Nama Penyewa : " + penyewa.getNama());
        System.out.println("Nama Alat    : " + alat.getNamaAlat());
        System.out.println("Lama Sewa    : " + lamaSewa + " Hari");
        System.out.println("Total Bayar  : Rp " + totalBayar);
    }
}