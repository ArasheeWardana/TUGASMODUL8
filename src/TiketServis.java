public class TiketServis extends TiketBase {
    private final String perangkat;
    private final String keluhan;
    private final String prioritas;
    private final boolean member;

    public TiketServis(String idTiket, String namaPelanggan, String perangkat,
                       String keluhan, String prioritas, boolean member) {
        super(idTiket, namaPelanggan);
        this.perangkat = perangkat;
        this.keluhan = keluhan;
        this.prioritas = prioritas;
        this.member = member;
    }

    public String getPerangkat() {
        return perangkat;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public String getPrioritas() {
        return prioritas;
    }

    public boolean isMember() {
        return member;
    }

    @Override
    public String getDetailFormat() {
        return String.format(
                "ID Tiket   : %s\nPelanggan  : %s%s\nPerangkat  : %s\nKeluhan    : %s\nPrioritas  : %s\nStatus     : %s",
                getIdTiket(),
                getNamaPelanggan(),
                member ? " (Member)" : "",
                perangkat,
                keluhan,
                prioritas,
                getStatus()
        );
    }
}