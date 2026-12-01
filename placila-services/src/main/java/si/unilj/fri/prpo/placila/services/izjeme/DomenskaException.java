package si.unilj.fri.prpo.placila.services.izjeme;

public abstract class DomenskaException extends RuntimeException {
    protected DomenskaException(String sporocilo) {
        super(sporocilo);
    }
}
