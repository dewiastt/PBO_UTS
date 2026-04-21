public class PaketData extends Produk {

    private String namaPaket;
    private String kuota;

    public PaketData(String namaPaket, String kuota, int harga) {
        super(harga); // mengambil harga dari Produk
        this.namaPaket = namaPaket;
        this.kuota = kuota;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public String getKuota() {
        return kuota;
    }

    @Override
    public void tampilData() {
        System.out.println(namaPaket + " (" + kuota + ") Harga: " + harga);
    }
}