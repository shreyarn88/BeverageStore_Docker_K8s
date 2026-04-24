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

@Path("bottle")
@Produces(MediaType.APPLICATION_JSON)
public class BottleController {

    private static final Logger logger = Logger.getLogger(BottleController.class.getName());

    /**
     * Retrieves all bottles.
     *
     * @param uriInfo Information about the URI.
     * @return Response with all bottles in JSON format.
     */
    @GET
    @Path("get/bottle/all")
    public Response getAllBottles(@Context final UriInfo uriInfo) {

        logger.info("Get all bottles.");

        try {
            // Build the URL for the GET request
            URL url = new URLBuilder().get().bottle().all().build();

            logger.info("GET call to " + url);

            // Perform the GET request and get the response tuple
            RequestHelper.ResponseTuple responseTuple = RequestHelper.GETMethod(url);

            logger.info("Operation completed. (" + responseTuple + ")");

            // Check the response code and construct the appropriate Response object
            if (responseTuple.responseCode == 200) {
                return Response.ok().entity(responseTuple.responseString).build();
            } else {
                return Response.status(responseTuple.responseCode, responseTuple.responseString).build();
            }

        } catch (MalformedURLException e) {
            // Handle a malformed URL exception
            logger.info("MalformedURLException: " + e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(new Exception("Malformed URL inside.")).build();
        }
    }
}
