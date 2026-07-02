package summitrent;

public class Penyewa {

    // Atribut
    private String idPenyewa;
    private String nama;
    private String noHP;

    // Constructor
    public Penyewa(String idPenyewa, String nama, String noHP) {
        this.idPenyewa = idPenyewa;
        this.nama = nama;
        this.noHP = noHP;
    }

    // Getter
    public String getIdPenyewa() {
        return idPenyewa;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHP() {
        return noHP;
    }

    // Setter
    public void setIdPenyewa(String idPenyewa) {
        this.idPenyewa = idPenyewa;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    // Menampilkan data penyewa
    public void tampilInfo() {
        System.out.println("==============================");
        System.out.println("ID Penyewa : " + idPenyewa);
        System.out.println("Nama       : " + nama);
        System.out.println("No HP      : " + noHP);
    }
}