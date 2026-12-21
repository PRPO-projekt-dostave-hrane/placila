package si.unilj.fri.prpo.placila.persistence;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "placilo")
public class PlaciloEntiteta {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "narocilo_id", nullable = false, length = 64)
    private String narociloId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal znesek;

    @Column(nullable = false, length = 3)
    private String valuta;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "transakcija_id", nullable = false, length = 64)
    private String transakcijaId;

    @Column(name = "idempotency_key", unique = true)
    private UUID idempotencyKey;

    protected PlaciloEntiteta() {}

    public PlaciloEntiteta(String id, String narociloId, BigDecimal znesek, String valuta,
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

    public BigDecimal getZnesek() {
        return znesek;
    }

    public void setZnesek(BigDecimal znesek) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof PlaciloEntiteta p && id != null && id.equals(p.id);
    }

    @Override
    public int hashCode() {
        return PlaciloEntiteta.class.hashCode();
    }
}