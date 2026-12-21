package si.unilj.fri.prpo.placila.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import si.unilj.fri.prpo.placila.persistence.PlacilaRepozitorij;
import si.unilj.fri.prpo.placila.persistence.PlaciloEntiteta;
import si.unilj.fri.prpo.placila.services.izjeme.NeveljavnaZahtevaException;
import si.unilj.fri.prpo.placila.services.izjeme.NiNajdenoException;

@ExtendWith(MockitoExtension.class)
class PlacilaStoritevTest {

    @Mock
    PlacilaRepozitorij repozitorij;

    PlacilaStoritev storitev;

    private final UUID kljuc = UUID.randomUUID();

    @BeforeEach
    void pripravi() {
        storitev = new PlacilaStoritev(repozitorij);
    }

    private PlaciloEntiteta obstojece() {
        return new PlaciloEntiteta("p-1", "n-1", new BigDecimal("10.00"), "EUR", "USPESNO", "tx-1", kljuc);
    }

    @Test
    void najdiVrnePlacilo() {
        when(repozitorij.najdi("p-1")).thenReturn(Optional.of(obstojece()));

        Placilo placilo = storitev.najdi("p-1");

        assertEquals("p-1", placilo.id());
        assertEquals("n-1", placilo.narociloId());
        assertEquals("10.00", placilo.znesek());
        assertEquals("tx-1", placilo.transakcijaId());
    }

    @Test
    void najdiNeobstojecegaVrzeNiNajdeno() {
        when(repozitorij.najdi("p-99")).thenReturn(Optional.empty());

        assertThrows(NiNajdenoException.class, () -> storitev.najdi("p-99"));
    }

    @Test
    void novoPlaciloSeShrani() {
        when(repozitorij.najdiPoKljucu(kljuc)).thenReturn(Optional.empty());

        Placilo placilo = storitev.izvedi(kljuc, "n-1", "10.00", "EUR");

        ArgumentCaptor<PlaciloEntiteta> shranjeno = ArgumentCaptor.forClass(PlaciloEntiteta.class);
        verify(repozitorij).shrani(shranjeno.capture());

        assertEquals(kljuc, shranjeno.getValue().getIdempotencyKey());
        assertEquals("n-1", shranjeno.getValue().getNarociloId());
        assertEquals("USPESNO", placilo.status());
        assertTrue(placilo.id().startsWith("p-"));
        assertTrue(placilo.transakcijaId().startsWith("tx-"));
    }

    @Test
    void istiKljucInIstaZahtevaVrneObstojecePlacilo() {
        when(repozitorij.najdiPoKljucu(kljuc)).thenReturn(Optional.of(obstojece()));

        Placilo placilo = storitev.izvedi(kljuc, "n-1", "10.00", "EUR");

        assertEquals("p-1", placilo.id());
        verify(repozitorij, never()).shrani(any());
    }

    @Test
    void istiKljucZaDrugoNarociloVrzeNeveljavnaZahteva() {
        when(repozitorij.najdiPoKljucu(kljuc)).thenReturn(Optional.of(obstojece()));

        assertThrows(NeveljavnaZahtevaException.class, () -> storitev.izvedi(kljuc, "n-2", "10.00", "EUR"));
        verify(repozitorij, never()).shrani(any());
    }

    @Test
    void istiKljucZDrugimZneskomVrzeNeveljavnaZahteva() {
        when(repozitorij.najdiPoKljucu(kljuc)).thenReturn(Optional.of(obstojece()));

        assertThrows(NeveljavnaZahtevaException.class, () -> storitev.izvedi(kljuc, "n-1", "99.00", "EUR"));
        verify(repozitorij, never()).shrani(any());
    }
}