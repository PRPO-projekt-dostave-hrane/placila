package si.unilj.fri.prpo.placila.services;

import si.unilj.fri.prpo.placila.persistence.PlaciloEntiteta;

public record Placilo(String id, String narociloId, String znesek, String valuta,
        String status, String transakcijaId) {
        static Placilo vDomeno(PlaciloEntiteta e) {
            return new Placilo(
                e.getId(),
                e.getNarociloId(),
                e.getZnesek(),
                e.getValuta(),
                e.getStatus(),
                e.getTransakcijaId()
            );
        }
}