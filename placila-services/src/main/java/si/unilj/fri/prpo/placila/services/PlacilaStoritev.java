package si.unilj.fri.prpo.placila.services;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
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

    @Transactional
    public Placilo izvedi(UUID idempotencyKey, String narociloId, String znesek, String valuta) {
        BigDecimal vrednost = new BigDecimal(znesek);

        Optional<PlaciloEntiteta> prejsnje = repozitorij.najdiPoKljucu(idempotencyKey);
        if (prejsnje.isPresent()) {
            PlaciloEntiteta p = prejsnje.get();
            boolean istaZahteva = p.getNarociloId().equals(narociloId) && p.getZnesek().compareTo(vrednost) == 0 && p.getValuta().equals(valuta);
            if (!istaZahteva) {
                throw new NeveljavnaZahtevaException("Idempotency-Key je že uporabljen za drugo zahtevo.");
            }
            return Placilo.vDomeno(p);
        }

        PlaciloEntiteta novo = new PlaciloEntiteta(
            "p-" + UUID.randomUUID(), narociloId, vrednost, valuta, "USPESNO", "tx-" + UUID.randomUUID(), idempotencyKey
        );
        repozitorij.shrani(novo);
        return Placilo.vDomeno(novo);
    }
}
