package de.uniba.dsg.jaxrs.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.uniba.dsg.jaxrs.Helpers.PaginatedBottles;
import de.uniba.dsg.jaxrs.model.utils.dto.BottleDTO;
import de.uniba.dsg.jaxrs.model.utils.dto.BottlePostDTO;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The BottleService class handles communication with the in-memory database for managing bottles.
 */
public class BottleService {
    public static final BottleService instance = new BottleService();
    private static final Logger logger = Logger.getLogger(BottleService.class.getName());
    private final HttpClient client = HttpClient.newHttpClient();
    private final String dbPath = System.getenv("DB_HANDLER_URI");
    private final ObjectMapper mapper = new ObjectMapper();

    private BottleService() {
    }

    /**
     * Retrieves a paginated list of bottles from the database.
     *
     * @param page      The page number.
     * @param pageLimit The maximum number of items per page.
     * @return A PaginatedBottles object containing the list of bottles for the specified page.
     * @throws WebApplicationException If there is an error retrieving the bottles from the database.
     */
    public PaginatedBottles getBottles(final int page, int pageLimit) {
        try {
            String uri = dbPath + "/bottles?page=" + page + "&pageLimit=" + pageLimit;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.OK.getStatusCode()) {
                return mapper.readValue(response.body(), PaginatedBottles.class);
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot get bottles", e);
        }
        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);
    }

    /**
     * Retrieves a bottle by its ID from the database.
     *
     * @param id The ID of the bottle.
     * @return The BottleDTO object representing the bottle.
     * @throws WebApplicationException If there is an error retrieving the bottle from the database.
     */
    public BottleDTO getBottleById(final int id) {
        try {
            String uri = dbPath + "/bottles/" + id;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.OK.getStatusCode()) {
                return mapper.readValue(response.body(), new TypeReference<>() {
                });
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot get bottle", e);
        }
        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);
    }

    /**
     * Adds a new bottle to the in-memory database.
     *
     * @param newBottle The BottlePostDTO object representing the new bottle.
     * @return The URI of the newly created bottle.
     * @throws WebApplicationException If there is an error adding the bottle to the database.
     */
    public URI addBottle(final BottlePostDTO newBottle) {
        try {
            String json = mapper.writeValueAsString(newBottle);
            String uri = dbPath + "/bottles";
            HttpRequest request = HttpRequest.newBuilder()
                    .header("Content-Type", "application/json")
                    .uri(URI.create(uri))
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.CREATED.getStatusCode()) {
                return response.uri();
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot add bottle", e);
        }
        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);
    }

    /**
     * Updates an existing bottle in the in-memory database.
     *
     * @param id            The ID of the bottle to update.
     * @param updatedBottle The BottlePostDTO object representing the updated bottle.
     * @return The updated BottleDTO object.
     * @throws WebApplicationException If there is an error updating the bottle in the database.
     */
    public BottleDTO updateBottle(final int id, final BottlePostDTO updatedBottle) {
        try {
            String json = mapper.writeValueAsString(updatedBottle);
            String uri = dbPath + "/bottles/" + id;
            HttpRequest request = HttpRequest.newBuilder()
                    .header("Content-Type", "application/json")
                    .uri(URI.create(uri))
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.OK.getStatusCode()) {
                return mapper.readValue(response.body(), new TypeReference<>() {
                });
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot update bottle", e);
        }
        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);
    }

    /**
     * Deletes a bottle from the in-memory database.
     *
     * @param id The ID of the bottle to delete.
     * @return True if the deletion is successful, false otherwise.
     * @throws WebApplicationException If there is an error deleting the bottle from the database.
     */
    public boolean deleteBottle(final int id) {
        try {
            String uri = dbPath + "/bottles/" + id;
            HttpRequest request = HttpRequest.newBuilder()
                    .header("Content-Type", "application/json")
                    .uri(URI.create(uri))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == Response.Status.OK.getStatusCode();
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot delete bottle", e);
        }
        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);
    }
}
