package si.unilj.fri.prpo.placila.api.vir;

import java.net.URI;
import java.util.UUID;

import jakarta.ws.rs.core.Response;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import si.unilj.fri.prpo.placila.api.model.Cena;
import si.unilj.fri.prpo.placila.api.model.NovoPlacilo;
import si.unilj.fri.prpo.placila.services.PlacilaStoritev;
import si.unilj.fri.prpo.placila.services.Placilo;
import si.unilj.fri.prpo.placila.api.PlacilaApi;

@ApplicationScoped
public class PlacilaVir implements PlacilaApi {
    private final PlacilaStoritev storitev;

    @Inject 
    PlacilaVir(PlacilaStoritev storitev) {
        this.storitev = storitev;
    }
    
    @Override 
    public Response izvediPlacilo(UUID idempotencyKey, NovoPlacilo novoPlacilo) {
        Placilo placilo = storitev.izvedi(
            idempotencyKey, 
            novoPlacilo.getNarociloId(),
            novoPlacilo.getZnesek().getZnesek(),
            novoPlacilo.getZnesek().getValuta().toString()
        );
       
        URI lokacija = URI.create("/v1/placila/" + placilo.id());
        return Response.created(lokacija).entity(vDto(placilo)).build();
    }

    @Override 
    public Response podrobnostiPlacila(String placiloId) {
        return Response.ok(vDto(storitev.najdi(placiloId))).build();
    }

    private static si.unilj.fri.prpo.placila.api.model.Placilo vDto(Placilo p) {
        return new si.unilj.fri.prpo.placila.api.model.Placilo()
        .id(p.id())
        .narociloId(p.narociloId())
        .znesek(new Cena().znesek(p.znesek()).valuta(Cena.ValutaEnum.fromValue(p.valuta())))
        .status(si.unilj.fri.prpo.placila.api.model.Placilo.StatusEnum.fromValue(p.status()))
        .transakcijaId(p.transakcijaId());
    }
}