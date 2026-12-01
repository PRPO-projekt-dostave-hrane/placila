package si.unilj.fri.prpo.placila.persistence;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PlacilaRepozitorij {
    private final Map<String, PlaciloEntiteta> placila = new ConcurrentHashMap<>();

    public PlacilaRepozitorij() {
        dodaj("p-3", "n-3", "10.00", "tx-0003");
        dodaj("p-4", "n-4", "28.50", "tx-0004");
        dodaj("p-5", "n-5", "9.50", "tx-0005");
        dodaj("p-6", "n-6", "24.00", "tx-0006");
    }

    private void dodaj(String id, String narociloId, String znesek, String transakcijaId) {
        shrani(new PlaciloEntiteta(id, narociloId, znesek, "EUR", "USPESNO", transakcijaId, null));
    }

    public Optional<PlaciloEntiteta> najdi(String id) {
        return Optional.ofNullable(placila.get(id));
    }

    public Optional<PlaciloEntiteta> najdiPoKljucu(UUID idempotencyKey) {
        return placila.values().stream()
        .filter(p -> idempotencyKey.equals(p.getIdempotencyKey()))
        .findFirst();
    }

    public void shrani(PlaciloEntiteta placilo) {
        placila.put(placilo.getId(), placilo);
    }
}
