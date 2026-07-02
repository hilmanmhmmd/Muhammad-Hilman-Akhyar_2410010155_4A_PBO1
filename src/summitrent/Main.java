package summitrent;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Object Alat
        Tenda tenda = new Tenda("AT001", "Tenda Eiger", 80000, 5, 4);
        Carrier carrier = new Carrier("AT002", "Carrier Consina", 50000, 3, 60);

        // Array Object Alat
        Alat[] daftarAlat = new Alat[2];
        daftarAlat[0] = tenda;
        daftarAlat[1] = carrier;

        // Array Object Transaksi
        Transaksi[] daftarTransaksi = new Transaksi[10];
        int jumlahTransaksi = 0;

        int pilihan;

        do {

            try {

                System.out.println("\n==================================");
                System.out.println("          SUMMITRENT");
                System.out.println("  Penyewaan Alat Pendakian Gunung");
                System.out.println("==================================");
                System.out.println("1. Lihat Data Alat");
                System.out.println("2. Sewa Alat");
                System.out.println("3. Lihat Transaksi");
                System.out.println("4. Keluar");
                System.out.print("Pilih Menu : ");

                pilihan = input.nextInt();
                input.nextLine();

                switch (pilihan) {

                    case 1:

                        System.out.println("\n===============================");
                        System.out.println("        DATA ALAT");
                        System.out.println("===============================");

                        for (int i = 0; i < daftarAlat.length; i++) {
                            daftarAlat[i].tampilInfo();
                            System.out.println("-------------------------------");
                        }

                        break;

                    case 2:

                        System.out.print("Nama Penyewa : ");
                        String nama = input.nextLine();

                        System.out.print("No HP : ");
                        String noHp = input.nextLine();

                        Penyewa penyewa = new Penyewa(
                                "P00" + (jumlahTransaksi + 1),
                                nama,
                                noHp
                        );

                        System.out.println("\nPilih Alat");
                        System.out.println("1. Tenda");
                        System.out.println("2. Carrier");
                        System.out.print("Pilihan : ");

                        int pilihAlat = input.nextInt();

                        if (pilihAlat < 1 || pilihAlat > daftarAlat.length) {
                            System.out.println("Pilihan alat tidak tersedia!");
                            break;
                        }

                        Alat alatDipilih = daftarAlat[pilihAlat - 1];

                        if (alatDipilih.getStok() <= 0) {
                            System.out.println("Maaf, stok alat habis!");
                            break;
                        }

                        System.out.print("Lama Sewa (hari) : ");
                        int lama = input.nextInt();

                        if (lama <= 0) {
                            System.out.println("Lama sewa harus lebih dari 0 hari!");
                            break;
                        }

                        Transaksi transaksi = new Transaksi(
                                "TR00" + (jumlahTransaksi + 1),
                                penyewa,
                                alatDipilih,
                                lama
                        );

                        daftarTransaksi[jumlahTransaksi] = transaksi;
                        jumlahTransaksi++;

                        // Mengurangi stok
                        alatDipilih.setStok(alatDipilih.getStok() - 1);

                        System.out.println("\n================================");
                        System.out.println("Transaksi berhasil disimpan!");
                        System.out.println("Total Bayar : Rp " + transaksi.getTotalBayar());
                        System.out.println("================================");

                        break;

                    case 3:

                        System.out.println("\n===============================");
                        System.out.println("      DATA TRANSAKSI");
                        System.out.println("===============================");

                        if (jumlahTransaksi == 0) {

                            System.out.println("Belum ada transaksi.");

                        } else {

                            for (int i = 0; i < jumlahTransaksi; i++) {
                                daftarTransaksi[i].tampilTransaksi();
                            }

                        }

                        break;

                    case 4:

                        System.out.println("\nTerima kasih telah menggunakan SummitRent.");

                        break;

                    default:

                        System.out.println("Menu tidak tersedia!");

                }

            } catch (Exception e) {

                System.out.println("Input harus berupa angka!");

                input.nextLine();

                pilihan = 0;

            }

        } while (pilihan != 4);

        input.close();

    }

}