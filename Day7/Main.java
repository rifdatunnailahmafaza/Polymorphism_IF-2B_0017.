public class Main {

    public static void main(String[] args) {
        Produk P = new Elektronik("Kulkas", 5000000, 5, 1, "Polytron");
        Produk P2 = new Makanan("Roti", 5000, 50, "2030");
        Kasir K = new Kasir("jafar");

        P.tampilkanInfo();
        K.transaksi(P, 1);

        System.out.println();
        System.out.println();
        P2.tampilkanInfo();
        K.transaksi(P2, 10);
    }
    
}
