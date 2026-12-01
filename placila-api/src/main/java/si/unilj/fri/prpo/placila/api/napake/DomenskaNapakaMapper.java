package si.unilj.fri.prpo.placila.api.napake;

import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import si.unilj.fri.prpo.placila.api.model.Problem;
import si.unilj.fri.prpo.placila.services.izjeme.DomenskaException;
import si.unilj.fri.prpo.placila.services.izjeme.NeveljavnaZahtevaException;
import si.unilj.fri.prpo.placila.services.izjeme.NiNajdenoException;

@Provider
public class DomenskaNapakaMapper implements ExceptionMapper<DomenskaException> {

    @Context
    UriInfo uriInfo;

    @Override
    public Response toResponse(DomenskaException e) {
        Response.Status statusInfo = switch (e) {
            case NiNajdenoException n -> Response.Status.NOT_FOUND;
            case NeveljavnaZahtevaException z -> Response.Status.BAD_REQUEST;
            default -> Response.Status.INTERNAL_SERVER_ERROR;
        };
        int status = statusInfo.getStatusCode();

        Problem problem = new Problem()
        .type(HttpNapakaMapper.tip(status))
        .title(HttpNapakaMapper.naslov(status, statusInfo))
        .status(status)
        .detail(e.getMessage())
        .instance(uriInfo.getRequestUri().getPath());

        return Response.status(status)
        .type("application/problem+json")
        .entity(problem)
        .build();
    }
}
