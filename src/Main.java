import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GoDriveRentalSystem system = new GoDriveRentalSystem();

    public static void main(String[] args) throws KendaraanTidakTersediaException {
        system.tambahKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        system.tambahKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        system.tambahKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));
        system.tambahKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        system.tambahKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        system.tambahKendaraan(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));

        boolean running = true;
        while (running) {
            tampilMenu();
            System.out.print("Pilih menu: ");
            String inputMenu = scanner.nextLine().trim();

            int pilihan;
            try {
                pilihan = Integer.parseInt(inputMenu);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input tidak valid. Masukkan angka 1-5.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    menuTambahKendaraan();
                    break;
                case 2:
                    System.out.println();
                    system.tampilkanDaftarKendaraan();
                    System.out.println();
                    break;
                case 3:
                    menuSewaKendaraan();
                    break;
                case 4:
                    menuKembalikanKendaraan();
                    break;
                case 5:
                    System.out.println("Terima kasih telah menggunakan GoDrive Rental System. Sampai jumpa!");
                    running = false;
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Silakan pilih menu 1-5.");
            }
        }

        scanner.close();
    }

    private static void tampilMenu() {
        System.out.println("====== MENU GO DRIVE RENTAL SYSTEM ======");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan Kendaraan");
        System.out.println("5. Keluar");
    }

    private static void menuTambahKendaraan() {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = scanner.nextLine().trim().toLowerCase();

        if (!jenis.equals("mobil") && !jenis.equals("motor")) {
            System.out.println("[ERROR] Jenis kendaraan tidak valid. Gunakan 'mobil' atau 'motor'.");
            return;
        }

        System.out.print("Masukkan kode kendaraan: ");
        String kode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Masukkan nama kendaraan: ");
        String nama = scanner.nextLine().trim();

        System.out.print("Masukkan harga sewa per hari: ");
        double harga;
        try {
            harga = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Harga tidak valid.");
            return;
        }

        if (jenis.equals("mobil")) {
            System.out.print("Masukkan kapasitas kursi: ");
            int kursi;
            try {
                kursi = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Kapasitas kursi tidak valid.");
                return;
            }
            system.tambahKendaraan(new Mobil(kode, nama, harga, kursi));

        } else {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = scanner.nextLine().trim();
            system.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
        }
        System.out.println();
    }

    private static void menuSewaKendaraan() throws KendaraanTidakTersediaException {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Masukkan durasi sewa (dalam hari): ");
        int lama;
        try {
            lama = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Durasi sewa tidak valid.");
            return;
        }

        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = scanner.nextLine().trim().toLowerCase();
        boolean isVIP = vipInput.equals("y");

        system.sewaKendaraan(kode, lama, isVIP);
        System.out.println();
    }

    private static void menuKembalikanKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        system.kembalikanKendaraan(kode);
        System.out.println();
    }
}