import java.util.Scanner;

public class LogiCalc {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM LOGICAL FASTSEND ===");

        System.out.print("Masukkan Nama Klien : ");
        String klien = input.nextLine();

        System.out.print("Masukkan Berat (Kg) : ");
        double kg = input.nextDouble();

        System.out.print("Masukkan Jarak (Km) : ");
        int km = input.nextInt();

        System.out.print("Masukkan Jumlah Box : ");
        int jmlBox = input.nextInt();

        // kapasitas truk
        int maxBox = 150;

        int truk = jmlBox / maxBox;
        int sisa = jmlBox % maxBox;

        // tarif
        int hargaKm = 15000;
        int hargaKg = 5500;

        double biayaDasar = (hargaKm * km) + (hargaKg * kg);
        double biayaAsuransi = biayaDasar * 0.035;
        double total = biayaDasar + biayaAsuransi;

        // estimasi waktu
        int jam = km / 60;
        int menit = km % 60;

        System.out.println("\n=== RESI PENGIRIMAN ===");
        System.out.println("Klien : " + klien);
        System.out.println("Total Box : " + jmlBox + " box");
        System.out.println("Kebutuhan Armada: [" + truk + "] Truk Penuh dan sisa [" + sisa + "] box via Pikap.");

        System.out.println("\nEstimasi Waktu : [" + jam + "] Jam [" + menit + "] Menit (Asumsi 60km/jam)");

        System.out.println("\n=== RINCIAN BIAYA ===");
        System.out.println("Dasar Biaya : Rp [" + biayaDasar + "]");
        System.out.println("Asuransi (3.5%) : Rp [" + biayaAsuransi + "]");
        System.out.println("-------------------------");
        System.out.println("TOTAL BAYAR : Rp [" + total + "]");
        System.out.println("=================================");
    }
}