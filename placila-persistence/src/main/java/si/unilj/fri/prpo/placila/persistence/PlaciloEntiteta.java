package si.unilj.fri.prpo.placila.persistence;

import java.util.UUID;

public class PlaciloEntiteta {
    private String id;
    private String narociloId;
    private String znesek;
    private String valuta;
    private String status;
    private String transakcijaId;
    private UUID idempotencyKey;

    public PlaciloEntiteta() {}

    public PlaciloEntiteta(String id, String narociloId, String znesek, String valuta,
    String status, String transakcijaId, UUID idempotencyKey) {
        this.id = id;
        this.narociloId = narociloId;
        this.znesek = znesek;
        this.valuta = valuta;
        this.status = status;
        this.transakcijaId = transakcijaId;
        this.idempotencyKey = idempotencyKey;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNarociloId() {
        return narociloId;
    }

    public void setNarociloId(String narociloId) {
        this.narociloId = narociloId;
    }

    public String getZnesek() {
        return znesek;
    }

    public void setZnesek(String znesek) {
        this.znesek = znesek;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransakcijaId() {
        return transakcijaId;
    }

    public void setTransakcijaId(String transakcijaId) {
        this.transakcijaId = transakcijaId;
    }

    public UUID getIdempotencyKey() {
        return idempotencyKey;
    }

    public void setIdempotencyKey(UUID idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }
}