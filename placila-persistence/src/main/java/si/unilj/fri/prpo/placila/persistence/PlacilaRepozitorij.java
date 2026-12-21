package si.unilj.fri.prpo.placila.persistence;

import java.util.Optional;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PlacilaRepozitorij implements PanacheRepositoryBase<PlaciloEntiteta, String> {
    
    public Optional<PlaciloEntiteta> najdi(String id) {
        return findByIdOptional(id);
    }

    public Optional<PlaciloEntiteta> najdiPoKljucu(UUID idempotencyKey) {
        return find("idempotencyKey", idempotencyKey).firstResultOptional();
    }

    public void shrani(PlaciloEntiteta placilo) {
        persist(placilo);
    }
}
