package de.uniba.dsg.jaxrs.models.validation;

import de.uniba.dsg.jaxrs.models.error.ErrorMessage;
import de.uniba.dsg.jaxrs.models.error.ErrorType;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Request;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.logging.Logger;

@Provider
public class ConstraintViolationResponseMapper implements ExceptionMapper<ConstraintViolationException> {

    private static final Logger logger = Logger.getLogger(ConstraintViolationResponseMapper.class.getName());

    @Context
    private UriInfo uriInfo;

    @Context
    private Request request;

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        StringBuilder responseBuilder = new StringBuilder();
        StringBuilder loggerBuilder = new StringBuilder();

        for (ConstraintViolation<?> cv : exception.getConstraintViolations()) {
            // Building the error messages for response and logging
            loggerBuilder.append("\n\t").append(cv.getPropertyPath()).append(": ").append(cv.getMessage())
                    .append(" but was ").append(cv.getInvalidValue());

            responseBuilder.append(getPropertyInPath(cv.getPropertyPath())).append(": ").append(cv.getMessage())
                    .append(" but was ").append(cv.getInvalidValue()).append("; ");
        }

        logger.warning("Constraint violated: " + loggerBuilder.toString());

        // Creating an ErrorMessage with the specific error type and the detailed error messages
        final ErrorMessage errorMessage = new ErrorMessage(ErrorType.INVALID_PARAMETER, responseBuilder.toString());

        // Returning a Response with the error message and a 400 status code (Bad Request)
        return Response.status(Response.Status.BAD_REQUEST).entity(errorMessage).build();
    }

    /**
     * Extracts the property name from the property path.
     *
     * @param propertyPath The property path to extract the property name from.
     * @return The property name as a string.
     */
    private static String getPropertyInPath(Path propertyPath) {
        String property = "";
        for (Path.Node node : propertyPath) {
            // Loop through the nodes to get the last one, which represents the property name
            property = node.getName();
        }

        return property;
    }
}
