package de.uniba.dsg.jaxrs.resources;

import de.uniba.dsg.jaxrs.controller.CrateService;
import de.uniba.dsg.jaxrs.models.Crate;
import de.uniba.dsg.jaxrs.models.api.PaginatedCrates;
import de.uniba.dsg.jaxrs.models.dto.CrateDTO;
import de.uniba.dsg.jaxrs.models.dto.CratePostDTO;
import de.uniba.dsg.jaxrs.models.error.ErrorMessage;
import de.uniba.dsg.jaxrs.models.error.ErrorType;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.logging.Logger;

@Path("crates")
public class CrateResource {
    private static final Logger logger = Logger.getLogger("BeverageResource");

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response getCrates(@Context final UriInfo info,
                              @QueryParam("pageLimit") @DefaultValue("10") final int pageLimit,
                              @QueryParam("page") @DefaultValue("1") final int page) {
        // Log the request details
        logger.info("Get all crates. Pagination parameter: page- " + page + " pageLimit- " + pageLimit);

        // Parameter validation
        if (pageLimit < 1 || page < 1) {
            final ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER,
                    "PageLimit or page is less than 1. Read the documentation for proper handling!");
            return Response.status(Response.Status.BAD_REQUEST).entity(errorMessage).build();
        }

        // Perform pagination using the PaginationHelper class and return the paginated response
        final PaginationHelper<Crate> helper = new PaginationHelper<>(CrateService.instance.getCrates());
        final PaginatedCrates response = new PaginatedCrates(helper.getPagination(info, page, pageLimit),
                CrateDTO.marshall(helper.getPaginatedList(), info.getBaseUri()), info.getRequestUri());
        return Response.ok(response).build();
    }

    @GET
    @Path("{crateId}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response getCrate(@Context final UriInfo info, @PathParam("crateId") final int id) {
        // Log the request details
        logger.info("Get crate with id " + id);

        // Retrieve the crate by ID from the CrateService
        final Crate crate = CrateService.instance.getCrateById(id);

        // Check if the crate exists
        if (crate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Return the CrateDTO representation of the crate
        return Response.ok(new CrateDTO(crate, info.getBaseUri())).build();
    }

    @POST
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response createCrate(@Context final UriInfo uriInfo,
                                final CratePostDTO newCrate) {
        // Log the request details
        logger.info("Create crate " + newCrate);

        // Validate the request body
        if (newCrate == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty")).build();
        }

        // Unmarshall the CratePostDTO into a Crate object
        Crate crate = newCrate.unmarshall();

        // Add the crate to the CrateService
        CrateService.instance.addCrate(crate);

        // Return a response with the URI to access the newly created crate
        return Response.created(UriBuilder.fromUri(uriInfo.getBaseUri()).path(CrateResource.class)
                .path(CrateResource.class, "getCrate").build(crate.getId())).build();
    }

    @PUT
    @Path("{crateId}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response updateCrate(@Context final UriInfo uriInfo, @PathParam("crateId") final int id,
                                final CratePostDTO updatedCrate) {
        // Log the request details
        logger.info("Update crate " + updatedCrate);

        // Validate the request body
        if (updatedCrate == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty")).build();
        }

        // Retrieve the existing crate from the CrateService
        final Crate crate = CrateService.instance.getCrateById(id);

        // Check if the crate exists
        if (crate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Update the existing crate with the new data and get the result
        final Crate resultCrate = CrateService.instance.updateCrate(id, updatedCrate.unmarshall());

        // Return a response with the updated CrateDTO representation
        return Response.ok().entity(new CrateDTO(resultCrate, uriInfo.getBaseUri())).build();
    }

    @DELETE
    @Path("{crateId}")
    public Response deleteSpecificCrate(@PathParam("crateId") final int id) {
        // Log the request details
        logger.info("Delete crate with id " + id);

        // Attempt to delete the crate from the CrateService
        final boolean deleted = CrateService.instance.deleteCrate(id);

        // Check if the crate was successfully deleted
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        } else {
            return Response.ok().build();
        }
    }
}
