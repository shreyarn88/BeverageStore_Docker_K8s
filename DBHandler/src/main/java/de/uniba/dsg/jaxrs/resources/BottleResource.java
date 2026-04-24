package de.uniba.dsg.jaxrs.resources;

import de.uniba.dsg.jaxrs.controller.BottleService;
import de.uniba.dsg.jaxrs.models.Bottle;
import de.uniba.dsg.jaxrs.models.api.PaginatedBottles;
import de.uniba.dsg.jaxrs.models.dto.BottleDTO;
import de.uniba.dsg.jaxrs.models.dto.BottlePostDTO;
import de.uniba.dsg.jaxrs.models.error.ErrorMessage;
import de.uniba.dsg.jaxrs.models.error.ErrorType;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.logging.Logger;

@Path("bottles")
public class BottleResource {

    private static final Logger logger = Logger.getLogger("BeverageResource");

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBottles(@Context final UriInfo info,
                               @QueryParam("pageLimit") @DefaultValue("10") final int pageLimit,
                               @QueryParam("page") @DefaultValue("1") final int page) {
        // Log the request details
        logger.info("Get all bottles. Pagination parameter: page- " + page + " pageLimit- " + pageLimit);

        // Parameter validation
        if (pageLimit < 1 || page < 1) {
            final ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER,
                    "PageLimit or page is less than 1. Read the documentation for proper handling!");
            return Response.status(Response.Status.BAD_REQUEST).entity(errorMessage).build();
        }

        // Perform pagination using the PaginationHelper class and return the paginated response
        final PaginationHelper<Bottle> helper = new PaginationHelper<>(BottleService.instance.getBottles());
        final PaginatedBottles response = new PaginatedBottles(helper.getPagination(info, page, pageLimit),
                BottleDTO.marshall(helper.getPaginatedList(), info.getBaseUri()), info.getRequestUri());
        return Response.ok(response).build();
    }

    @GET
    @Path("{bottleId}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response getBottle(@Context final UriInfo info, @PathParam("bottleId") final int id) {
        // Log the request details
        logger.info("Get bottle with id " + id);

        // Retrieve the bottle by ID from the BottleService
        final Bottle bottle = BottleService.instance.getBottleById(id);

        // Check if the bottle exists
        if (bottle == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Return the BottleDTO representation of the bottle
        return Response.ok(new BottleDTO(bottle, info.getBaseUri())).build();
    }

    @POST
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response createBottle(@Context final UriInfo uriInfo,
                                 final BottlePostDTO newBottle) {
        // Log the request details
        logger.info("Create bottle " + newBottle);

        // Validate the request body
        if (newBottle == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty")).build();
        }

        // Unmarshall the BottlePostDTO into a Bottle object
        Bottle bottle = newBottle.unmarshall();

        // Add the bottle to the BottleService
        BottleService.instance.addBottle(bottle);

        // Return a response with the URI to access the newly created bottle
        return Response.created(UriBuilder.fromUri(uriInfo.getBaseUri()).path(BottleResource.class)
                .path(BottleResource.class, "getBottle").build(bottle.getId())).build();
    }

    @PUT
    @Path("{bottleId}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
    public Response updateBottle(@Context final UriInfo uriInfo, @PathParam("bottleId") final int id,
                                 final BottlePostDTO updatedBottle) {
        // Log the request details
        logger.info("Update bottle " + updatedBottle);

        // Validate the request body
        if (updatedBottle == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(ErrorType.INVALID_PARAMETER, "Body was empty")).build();
        }

        // Retrieve the existing bottle from the BottleService
        final Bottle bottle = BottleService.instance.getBottleById(id);

        // Check if the bottle exists
        if (bottle == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Update the existing bottle with the new data and get the result
        final Bottle resultBottle = BottleService.instance.updateBottle(id, updatedBottle.unmarshall());

        // Return a response with the updated BottleDTO representation
        return Response.ok().entity(new BottleDTO(resultBottle, uriInfo.getBaseUri())).build();
    }

    @DELETE
    @Path("{bottleId}")
    public Response deleteSpecificBottle(@PathParam("bottleId") final int id) {
        // Log the request details
        logger.info("Delete bottle with id " + id);

        // Attempt to delete the bottle from the BottleService
        final boolean deleted = BottleService.instance.deleteBottle(id);

        // Check if the bottle was successfully deleted
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        } else {
            return Response.ok().build();
        }
    }
}
