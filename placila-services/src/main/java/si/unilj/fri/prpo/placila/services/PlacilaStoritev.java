package si.unilj.fri.prpo.placila.services;

import java.util.Optional;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import si.unilj.fri.prpo.placila.persistence.PlacilaRepozitorij;
import si.unilj.fri.prpo.placila.persistence.PlaciloEntiteta;
import si.unilj.fri.prpo.placila.services.izjeme.NeveljavnaZahtevaException;
import si.unilj.fri.prpo.placila.services.izjeme.NiNajdenoException;

@ApplicationScoped 
public class PlacilaStoritev {
    private final PlacilaRepozitorij repozitorij;

    @Inject 
    PlacilaStoritev(PlacilaRepozitorij repozitorij) {
        this.repozitorij = repozitorij;
    }

    public Placilo najdi(String id) {
        return repozitorij.najdi(id)
        .map(Placilo::vDomeno)
        .orElseThrow(() -> new NiNajdenoException("Plačilo ni bilo najdeno."));
    }

    public synchronized Placilo izvedi(UUID idempotencyKey, String narociloId, String znesek, String valuta) {
        Optional<PlaciloEntiteta> prejsnje = repozitorij.najdiPoKljucu(idempotencyKey);
        if (prejsnje.isPresent()) {
            PlaciloEntiteta p = prejsnje.get();
            boolean istaZahteva = p.getNarociloId().equals(narociloId) && p.getZnesek().equals(znesek) && p.getValuta().equals(valuta);
            if (!istaZahteva) {
                throw new NeveljavnaZahtevaException("Idempotency-Key je že uporabljen za drugo naročilo.");
            }
            return Placilo.vDomeno(p);
        }

        PlaciloEntiteta novo = new PlaciloEntiteta(
            "p-" + UUID.randomUUID(), narociloId, znesek, valuta, "USPESNO", "tx-" + UUID.randomUUID(), idempotencyKey
        );
        repozitorij.shrani(novo);
        return Placilo.vDomeno(novo);
    }
}
