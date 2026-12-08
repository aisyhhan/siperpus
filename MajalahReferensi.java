public class MajalahReferensi extends ItemPerpustakaan {
    private int batasHari;
    private double dendaPerHari;

    public MajalahReferensi(String kode, String nama, int stok, int batasHari, double dendaPerHari) {
        super(kode, nama, stok);
        this.batasHari = batasHari;
        this.dendaPerHari = dendaPerHari;
    }

    @Override
    public void tampilDetail() {
        System.out.println("=== MAJALAH / REFERENSI ===");
        super.tampilDetail();
        System.out.println("Batas Pinjam : " + batasHari + " hari");
        System.out.println("Denda/Hari   : Rp " + dendaPerHari);
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat <= 0) {
            return 0;
        }
        return hariTerlambat * dendaPerHari;
    }
}