public abstract class Produk {
    String nama;
    double harga;
    int stok;

    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int jumlah) {
        stok = stok - jumlah;

    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stok);
    }

    public double hitungTotalHarga(int jumlah) {
        return harga * jumlah;
    }

    public abstract double hitungTotalBayar(int jumlah);
    
}
