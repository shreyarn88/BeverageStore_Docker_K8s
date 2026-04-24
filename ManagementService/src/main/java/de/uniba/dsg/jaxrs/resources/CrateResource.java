package de.uniba.dsg.jaxrs.resources;

import de.uniba.dsg.jaxrs.Helpers.PaginatedCrates;
import de.uniba.dsg.jaxrs.controller.CrateService;
import de.uniba.dsg.jaxrs.model.error.ErrorMessage;
import de.uniba.dsg.jaxrs.model.error.ErrorType;

import de.uniba.dsg.jaxrs.model.utils.dto.CrateDTO;
import de.uniba.dsg.jaxrs.model.utils.dto.CratePostDTO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.logging.Logger;

@Path("crates")
public class CrateResource {
    private static final Logger logger = Logger.getLogger("CrateResource");


    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response getCrates(@Context final UriInfo info,
                              @QueryParam("pageLimit") @DefaultValue("10") final int pageLimit,
                              @QueryParam("page") @DefaultValue("1") final int page) {
        logger.info("Get all crates. Pagination parameter: page-" + page + " pageLimit-" + pageLimit);

        // Parameter validation
        if (pageLimit < 1 || page < 1) {
            final ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER,
                    "PageLimit or page is less than 1. Read the documentation for a proper handling!");
            return Response.status(Response.Status.BAD_REQUEST).entity(errorMessage).build();
        }

        final PaginatedCrates response = CrateService.instance.getCrates(page, pageLimit);
        return Response.ok(response).build();
    }


    @GET
    @Path("{crateId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCrate(@PathParam("crateId") int id) {
        logger.info("Get crate with id " + id);

        CrateDTO crate = CrateService.instance.getCrateById(id);
        if (crate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(crate).build();
    }


    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response createCrate(@Context UriInfo uriInfo, CratePostDTO newCrate) {
        logger.info("Create crate " + newCrate);
        if (newCrate == null) {
            ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty");
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(errorMessage)
                    .build();
        }

        URI uri = CrateService.instance.addCrate(newCrate);
        return Response.created(uri).build();
    }


    @PUT
    @Path("{crateId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateCrate(@Context UriInfo uriInfo, @PathParam("crateId") int id,
                                CratePostDTO updatedCrate) {
        logger.info("Update crate " + updatedCrate);
        if (updatedCrate == null) {
            ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty");
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(errorMessage)
                    .build();
        }

        CrateDTO crate = CrateService.instance.getCrateById(id);
        if (crate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        CrateDTO resultCrate = CrateService.instance.updateCrate(id, updatedCrate);
        return Response.ok().entity(resultCrate).build();
    }

    @DELETE
    @Path("{crateId}")
    public Response deleteSpecificCrate(@PathParam("crateId") int id) {
        logger.info("Delete crate with id " + id);
        boolean deleted = CrateService.instance.deleteCrate(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        } else {
            return Response.ok().build();
        }
    }

}
