import java.util.ArrayList;
import java.util.Scanner;

public class AplikasiPerpustakaan {
    private ArrayList<ItemPerpustakaan> daftarItem = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    public void tambahDataAwal() {
        daftarItem.add(new BukuPelajaran("BP001", "Matematika Wajib Kelas XI", 12, 14, 1000));
        daftarItem.add(new BukuPelajaran("BP002", "Bahasa Indonesia Kelas XI", 8, 14, 1000));
        daftarItem.add(new BukuPelajaran("BP003", "Pemrograman Berorientasi Objek", 15, 21, 1500));
        daftarItem.add(new MajalahReferensi("MJ001", "Majalah Info Komputer", 5, 7, 2500));
        daftarItem.add(new MajalahReferensi("MJ002", "Jurnal Teknologi Pendidikan", 3, 7, 3000));
        daftarItem.add(new MajalahReferensi("MJ003", "Referensi Jaringan Komputer", 6, 5, 2000));
    }

    public void tampilSemua() {
        System.out.println("\n===== DAFTAR SELURUH ITEM PERPUSTAKAAN =====");
        if (daftarItem.isEmpty()) {
            System.out.println("Belum ada data.");
            return;
        }
        for (int i = 0; i < daftarItem.size(); i++) {
            System.out.println("\n--- Data ke-" + (i + 1) + " ---");
            daftarItem.get(i).tampilDetail();
        }
    }

    public void urutkanBerdasarkanNama() {
        int n = daftarItem.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (daftarItem.get(j).getNama().compareToIgnoreCase(daftarItem.get(j + 1).getNama()) > 0) {
                    ItemPerpustakaan temp = daftarItem.get(j);
                    daftarItem.set(j, daftarItem.get(j + 1));
                    daftarItem.set(j + 1, temp);
                }
            }
        }
        System.out.println("\nData berhasil diurutkan berdasarkan NAMA (A-Z).");
        tampilSemua();
    }

    public void urutkanBerdasarkanStok() {
        int n = daftarItem.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (daftarItem.get(j).getStok() > daftarItem.get(j + 1).getStok()) {
                    ItemPerpustakaan temp = daftarItem.get(j);
                    daftarItem.set(j, daftarItem.get(j + 1));
                    daftarItem.set(j + 1, temp);
                }
            }
        }
        System.out.println("\nData berhasil diurutkan berdasarkan STOK (kecil ke besar).");
        tampilSemua();
    }

    public void cariBerdasarkanKode(String kodeCari) {
        boolean ditemukan = false;
        for (ItemPerpustakaan item : daftarItem) {
            if (item.getKode().equalsIgnoreCase(kodeCari)) {
                System.out.println("\n>>> Data DITEMUKAN:");
                item.tampilDetail();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("\n>>> Data dengan kode \"" + kodeCari + "\" TIDAK DITEMUKAN.");
        }
    }

    public void cariBerdasarkanNama(String namaCari) {
        boolean ditemukan = false;
        for (ItemPerpustakaan item : daftarItem) {
            if (item.getNama().toLowerCase().contains(namaCari.toLowerCase())) {
                System.out.println("\n>>> Data DITEMUKAN:");
                item.tampilDetail();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("\n>>> Data dengan nama mengandung \"" + namaCari + "\" TIDAK DITEMUKAN.");
        }
    }

    public void ujiUbahStok(String kode, int stokBaru) {
        for (ItemPerpustakaan item : daftarItem) {
            if (item.getKode().equalsIgnoreCase(kode)) {
                System.out.println("\nMencoba mengubah stok item " + kode + " menjadi " + stokBaru);
                item.setStok(stokBaru);
                return;
            }
        }
        System.out.println("Item dengan kode " + kode + " tidak ditemukan.");
    }

    public static void main(String[] args) {
        AplikasiPerpustakaan app = new AplikasiPerpustakaan();
        app.tambahDataAwal();

        System.out.println("===== SISTEM PENGELOLAAN PERPUSTAKAAN SEKOLAH (SIPERPUS) =====");
        System.out.println("Data awal berhasil dimuat (6 item).\n");

        System.out.println(">>> SKENARIO 1: Menampilkan dan Mengurutkan Data");
        app.tampilSemua();
        app.urutkanBerdasarkanNama();
        app.urutkanBerdasarkanStok();

        System.out.println("\n>>> SKENARIO 2: Pencarian Data");
        System.out.println("\n-- Pencarian kode yang ADA --");
        app.cariBerdasarkanKode("BP001");
        System.out.println("\n-- Pencarian kode yang TIDAK ADA --");
        app.cariBerdasarkanKode("XX999");
        System.out.println("\n-- Pencarian nama yang ADA --");
        app.cariBerdasarkanNama("Matematika");
        System.out.println("\n-- Pencarian nama yang TIDAK ADA --");
        app.cariBerdasarkanNama("Fisika Kuantum");

        System.out.println("\n>>> SKENARIO 3: Uji Validasi Setter (Stok Negatif)");
        app.ujiUbahStok("BP002", -5);
        app.ujiUbahStok("BP002", 10);

        System.out.println("\n===== PROGRAM SELESAI =====");
    }
}