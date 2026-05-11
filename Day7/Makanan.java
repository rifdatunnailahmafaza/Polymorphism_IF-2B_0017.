public class Makanan extends Produk {
    private String tanggalKadaluarsa;

    public Makanan(String nama, double harga, int stok, String tanggalKadaluarsa) {
        super(nama, harga, stok);
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }

    @Override
    public double hitungTotalBayar(int jumlah) {
        return hitungTotalHarga(jumlah)*0.5;
    }
    
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tanggal Kadaluarsa: " + tanggalKadaluarsa);
    }
    
}
