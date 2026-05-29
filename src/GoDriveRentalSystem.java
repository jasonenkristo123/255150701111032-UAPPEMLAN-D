import java.util.ArrayList;

public class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        this.daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: "
                + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println("=== DAFTAR ARMADA GODRIVE ===");
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Belum ada kendaraan terdaftar.");
            return;
        }
        int nomor = 1;
        for (Kendaraan k : daftarKendaraan) {
            System.out.print(nomor + ". ");
            k.tampilInfo();
            nomor++;
        }
    }

    public void sewaKendaraan(String kode, int lamaSewa) throws KendaraanTidakTersediaException {
        sewaKendaraan(kode, lamaSewa, false);
    }

    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP) throws KendaraanTidakTersediaException {
        Kendaraan target = null;
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                target = k;
                break;
            }
        }

        if (target == null || !target.isTersedia()) {
            throw new KendaraanTidakTersediaException(
                    "Kendaraan dengan kode " + kode + " gagal disewa. "
                    + "Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        double biayaDasar = target.hitungBiayaDasar(lamaSewa);
        double biayaHarian = lamaSewa * target.getHargaSewaPerHari();
        double tambahanBiaya = biayaDasar - biayaHarian;
        double totalBiaya = biayaDasar;

        double diskonVIP = 0;
        if (isVIP) {
            diskonVIP = biayaDasar * 0.10;
            totalBiaya -= diskonVIP;
        }

        double diskonLama = 0;
        if (lamaSewa > 7) {
            diskonLama = totalBiaya * 0.05;
            totalBiaya -= diskonLama;
        }

        target.setTersedia(false);

        System.out.println();
        System.out.println("=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.printf("%-20s: %s (%s)%n", "Unit", target.getNamaKendaraan(), target.getKodeKendaraan());
        System.out.printf("%-20s: %d hari%n", "Lama Sewa", lamaSewa);
        System.out.printf("%-20s: Rp%,.0f%n", "Biaya Dasar Harian", biayaHarian);

        if (target instanceof Mobil) {
            Mobil m = (Mobil) target;
            if (m.getJumlahKursi() > 5) {
                System.out.printf("Tambahan Kursi (>5): Rp%,.0f%n", tambahanBiaya);
            }
        } else if (target instanceof Motor) {
            Motor mot = (Motor) target;
            if (mot.getJenisTransmisi().equalsIgnoreCase("Matik")) {
                System.out.printf("Asuransi Matik      : Rp%,.0f%n", tambahanBiaya);
            }
        }

        if (isVIP) {
            System.out.printf("Diskon Member VIP (10%%): -Rp%,.0f%n", diskonVIP);
        }
        
        if (lamaSewa > 7) {
            System.out.printf("Diskon Sewa >7 Hari (5%%): -Rp%,.0f%n", diskonLama);
        }

        System.out.println("----------------------------------------");
        System.out.printf("TOTAL BIAYA AKHIR: Rp%,.0f%n", totalBiaya);
    }

    public void kembalikanKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                k.setTersedia(true);
                System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan()
                        + " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");
                return;
            }
        }
        System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
    }
}