public abstract class TiketBase {
    private final String idTiket;
    private final String namaPelanggan;
    private String status;

    public TiketBase(String idTiket, String namaPelanggan) {
        this.idTiket = idTiket;
        this.namaPelanggan = namaPelanggan;
        this.status = "Menunggu";
    }

    public String getIdTiket() {
        return idTiket;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String getDetailFormat();
}