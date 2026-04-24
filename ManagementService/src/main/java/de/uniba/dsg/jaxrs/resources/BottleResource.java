package de.uniba.dsg.jaxrs.resources;

import de.uniba.dsg.jaxrs.Helpers.PaginatedBottles;
import de.uniba.dsg.jaxrs.controller.BottleService;
import de.uniba.dsg.jaxrs.model.error.ErrorMessage;
import de.uniba.dsg.jaxrs.model.error.ErrorType;
import de.uniba.dsg.jaxrs.model.utils.dto.BottleDTO;
import de.uniba.dsg.jaxrs.model.utils.dto.BottlePostDTO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.logging.Logger;

@Path("bottles")
public class BottleResource {

    private static final Logger logger = Logger.getLogger(BottleResource.class.getName());

    /**
     * Retrieves a paginated list of bottles.
     *
     * @param info      The UriInfo object containing the request URI information.
     * @param pageLimit The maximum number of bottles per page.
     * @param page      The page number.
     * @return A Response object containing the PaginatedBottles object.
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBottles(@Context final UriInfo info,
                               @QueryParam("pageLimit") @DefaultValue("10") final int pageLimit,
                               @QueryParam("page") @DefaultValue("1") final int page) {
        logger.info("Get all bottles. Pagination parameter: page-" + page + " pageLimit-" + pageLimit);

        // Parameter validation
        if (pageLimit < 1 || page < 1) {
            final ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER,
                    "PageLimit or page is less than 1. Read the documentation for proper handling!");
            return Response.status(Response.Status.BAD_REQUEST).entity(errorMessage).build();
        }

        final PaginatedBottles response = BottleService.instance.getBottles(page, pageLimit);
        return Response.ok(response).build();
    }

    /**
     * Retrieves a specific bottle by its ID.
     *
     * @param info     The UriInfo object containing the request URI information.
     * @param bottleId The ID of the bottle to retrieve.
     * @return A Response object containing the BottleDTO object.
     */
    @GET
    @Path("{bottleId}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response getBottle(@Context final UriInfo info, @PathParam("bottleId") final int bottleId) {
        logger.info("Get bottle with ID " + bottleId);

        BottleDTO bottle = BottleService.instance.getBottleById(bottleId);
        if (bottle == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(bottle).build();
    }

    /**
     * Creates a new bottle.
     *
     * @param uriInfo   The UriInfo object containing the request URI information.
     * @param newBottle The BottlePostDTO object representing the new bottle.
     * @return A Response object with the URI of the newly created bottle.
     */
    @POST
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response createBottle(@Context final UriInfo uriInfo,
                                 final BottlePostDTO newBottle) {
        logger.info("Create bottle: " + newBottle);
        if (newBottle == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty")).build();
        }

        URI uri = BottleService.instance.addBottle(newBottle);
        return Response.created(uri).build();
    }

    /**
     * Updates an existing bottle.
     *
     * @param uriInfo       The UriInfo object containing the request URI information.
     * @param bottleId      The ID of the bottle to update.
     * @param updatedBottle The BottlePostDTO object representing the updated bottle.
     * @return A Response object containing the updated BottleDTO.
     */
    @PUT
    @Path("{bottleId}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response updateBottle(@Context final UriInfo uriInfo, @PathParam("bottleId") final int bottleId,
                                 final BottlePostDTO updatedBottle) {
        logger.info("Update bottle: " + updatedBottle);
        if (updatedBottle == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty")).build();
        }

        final BottleDTO bottle = BottleService.instance.getBottleById(bottleId);
        if (bottle == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        final BottleDTO resultBottle = BottleService.instance.updateBottle(bottleId, updatedBottle);
        return Response.ok().entity(resultBottle).build();
    }

    /**
     * Deletes a specific bottle.
     *
     * @param bottleId The ID of the bottle to delete.
     * @return A Response object indicating the success or failure of the deletion.
     */
    @DELETE
    @Path("{bottleId}")
    public Response deleteSpecificBottle(@PathParam("bottleId") final int bottleId) {
        logger.info("Delete bottle with ID " + bottleId);

        final boolean deleted = BottleService.instance.deleteBottle(bottleId);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        } else {
            return Response.ok().build();
        }
    }
}
