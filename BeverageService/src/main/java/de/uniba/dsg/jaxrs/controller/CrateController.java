package de.uniba.dsg.jaxrs.controller;

import de.uniba.dsg.jaxrs.Helpers.RequestHelper;
import de.uniba.dsg.jaxrs.Helpers.URLBuilder;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.logging.Logger;

@Path("crate")
@Produces(MediaType.APPLICATION_JSON)
public class CrateController {

    private static final Logger LOGGER = Logger.getLogger(CrateController.class.getName());

    /**
     * Retrieves all crates.
     *
     * @param uriInfo Information about the URI context.
     * @return Response object containing the result of the operation.
     */
    @GET
    @Path("get/all")
    public Response getAllCrates(@Context final UriInfo uriInfo) {
        LOGGER.info("Get all crates.");

        try {
            // Build the URL for the GET request
            URL url = new URLBuilder().get().crate().all().build();
            LOGGER.info("GET call to " + url);

            // Make the GET request and get the response
            RequestHelper.ResponseTuple responseTuple = RequestHelper.GETMethod(url);

            LOGGER.info("Operation completed. (" + responseTuple + ")");

            // Check the response code and construct the appropriate Response object
            if (responseTuple.responseCode == 200) {
                return Response.ok().entity(responseTuple.responseString).build();
            } else {
                return Response.status(responseTuple.responseCode).entity(responseTuple.responseString).build();
            }

        } catch (MalformedURLException e) {
            LOGGER.info("MalformedURLException: " + e);
            // Return an error response if the URL is malformed
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new Exception("Malformed URL inside.")).build();
        }
    }
}
