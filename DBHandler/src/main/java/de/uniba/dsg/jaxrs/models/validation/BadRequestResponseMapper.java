package de.uniba.dsg.jaxrs.models.validation;

import de.uniba.dsg.jaxrs.models.error.ErrorMessage;
import de.uniba.dsg.jaxrs.models.error.ErrorType;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Request;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.logging.Logger;

@Provider
public class BadRequestResponseMapper implements ExceptionMapper<WebApplicationException> {

    private static final Logger logger = Logger.getLogger(BadRequestResponseMapper.class.getName());

    @Context
    private UriInfo uriInfo;

    @Context
    private Request request;

    @Override
    public Response toResponse(WebApplicationException exception) {
        if (exception.getMessage().contains("400")) {
            // Handle Bad Request (400) error
            logger.warning("Bad Request: " + request.getMethod() + " " + uriInfo.getPath());

            // Create an ErrorMessage with a specific error type and message
            final ErrorMessage errorMessage = new ErrorMessage(ErrorType.MALFORMED_BODY, "Empty or malformed body");

            // Return a Response with the error message and 400 status code
            return Response.status(Response.Status.BAD_REQUEST).entity(errorMessage).build();
        }

        // Handle other exceptions (not specifically 400 Bad Request)
        final ErrorMessage errorMessage = new ErrorMessage(ErrorType.UNDEFINED, exception.getMessage());

        // Return a Response with the error message and 500 status code (Internal Server Error)
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorMessage).build();
    }
}
