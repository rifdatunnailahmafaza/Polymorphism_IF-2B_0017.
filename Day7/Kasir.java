public class Kasir {
    private String namaKasir;

    public Kasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public void transaksi(Produk P, int jumlah) {
        double hargaAkhir = 0.0;

        if (jumlah > P.getStok()) {
            System.out.println("out of stock");
        } else {
            hargaAkhir = P.hitungTotalBayar(jumlah);
            P.setStok(jumlah);
        }

        //syarat
        System.out.println("Sinar Jaya");
        System.out.println("Kasir: " + namaKasir);
        System.out.println("jumlah beli: " + jumlah);
        System.out.println("Total Bayar: " + hargaAkhir);
        System.out.println("sisa stok: " + P.getStok());
    }
    
}
