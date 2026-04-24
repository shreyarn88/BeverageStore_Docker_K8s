package de.uniba.dsg.jaxrs.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import de.uniba.dsg.jaxrs.Helpers.PaginatedCrates;
import de.uniba.dsg.jaxrs.model.utils.dto.CrateDTO;
import de.uniba.dsg.jaxrs.model.utils.dto.CratePostDTO;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CrateService {

    public static final CrateService instance = new CrateService();
    private static final Logger logger = Logger.getLogger(CrateService.class.getName());
    private HttpClient client = HttpClient.newHttpClient();
    private ObjectMapper mapper = new ObjectMapper();
    private final String dbPath = System.getenv("DB_HANDLER_URI") ;

    public CrateService() {

    }

    public PaginatedCrates getCrates(final int page, int pageLimit) {
        try {
            String uri = dbPath + "/crates?page=" + page + "&pageLimit=" + pageLimit;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.OK.getStatusCode()) {
                return mapper.readValue(response.body(), new TypeReference<PaginatedCrates>() {});
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot get crates ", e);
        }

        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);

    }

    public CrateDTO getCrateById(final int id) {
        try {
            String uri = dbPath + "/crates/" + id;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.OK.getStatusCode()) {
                return mapper.readValue(response.body(), new TypeReference<>() {});
            } else {
                return null;
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot get crate ", e);
        }

        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);

    }

    public URI addCrate(final CratePostDTO newCrate) {
        try {
            String json = mapper.writeValueAsString(newCrate);
            String uri = dbPath + "/crates";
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
            logger.log(Level.SEVERE, "Cannot add crate ", e);
        }

        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);


    }

    public CrateDTO updateCrate(final int id, final CratePostDTO updatedCrate) {
        try {
            String json = mapper.writeValueAsString(updatedCrate);
            String uri = dbPath + "/crates/" + id;
            HttpRequest request = HttpRequest.newBuilder()
                    .header("Content-Type", "application/json")
                    .uri(URI.create(uri))
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == Response.Status.OK.getStatusCode()) {
                return mapper.readValue(response.body(), new TypeReference<>() {});
            }
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot update crate ", e);
        }

        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);


    }

    public boolean deleteCrate(final int id) {
        try {
            String uri = dbPath + "/crates/" + id;
            HttpRequest request = HttpRequest.newBuilder()
                    .header("Content-Type", "application/json")
                    .uri(URI.create(uri))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == Response.Status.OK.getStatusCode();
        } catch (IOException | InterruptedException e) {
            logger.log(Level.SEVERE, "Cannot delete crate ", e);
        }

        throw new WebApplicationException("Error in DB handler!", Response.Status.INTERNAL_SERVER_ERROR);

    }
}
