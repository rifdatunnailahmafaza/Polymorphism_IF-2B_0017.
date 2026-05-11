public class Elektronik extends Produk {
    private int garansi;
    private String merk;

    public Elektronik(String nama, double harga, int stok, int garansi, String merk) {
        super(nama, harga, stok);
        this.garansi = garansi;
        this.merk = merk;
    }

    @Override
    public double hitungTotalBayar(int jumlah) {
        return hitungTotalHarga(jumlah)*0.85;
    }
    
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Garansi: " + garansi + " tahun");
        System.out.println("Merk: " + merk);
    }
}
