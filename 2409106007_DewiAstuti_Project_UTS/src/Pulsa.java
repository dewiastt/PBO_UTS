public class Pulsa extends Produk {

    private String provider;
    private int nominal;
    private int stok;

    public Pulsa(String provider, int nominal, int harga) {
        super(harga); // mengambil harga dari class Produk
        this.provider = provider;
        this.nominal = nominal;
        this.stok = 10;
    }

    public String getProvider() {
        return provider;
    }

    public int getNominal() {
        return nominal;
    }

    public int getStok() {
        return stok;
    }

    @Override
    public void tampilData() {
        System.out.println(provider + " " + nominal + " Harga: " + harga + " Stok: " + stok);
    }
}