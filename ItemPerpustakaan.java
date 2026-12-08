public class ItemPerpustakaan {
    private String kode;
    private String nama;
    private int stok;

    public ItemPerpustakaan(String kode, String nama, int stok) {
        this.kode = kode;
        this.nama = nama;
        if (stok < 0) {
            this.stok = 0;
        } else {
            this.stok = stok;
        }
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            System.out.println("Error: Stok tidak boleh negatif! Perubahan dibatalkan.");
        } else {
            this.stok = stok;
            System.out.println("Stok berhasil diubah menjadi: " + stok);
        }
    }

    public void tampilDetail() {
        System.out.println("Kode  : " + kode);
        System.out.println("Nama  : " + nama);
        System.out.println("Stok  : " + stok);
    }

    public double hitungDenda(int hariTerlambat) {
        return 0;
    }
}