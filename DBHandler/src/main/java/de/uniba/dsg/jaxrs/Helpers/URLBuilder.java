package de.uniba.dsg.jaxrs.Helpers;

import de.uniba.dsg.jaxrs.Configuration;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * URLBuilder class is responsible for building URLs for the REST requests.
 */
public class URLBuilder {
    private static final Logger LOGGER = Logger.getLogger(URLBuilder.class.getName());

    private static final Properties properties = Configuration.loadProperties();

    private final String base;
    private String method;
    private String entity;
    private String specification;

    /**
     * Constructs a new URLBuilder object.
     */
    public URLBuilder() {
        String dbhandlerUri = System.getenv("BEVERAGE_STORE_DBHANDLER_SERVICE_SERVICE_HOST");
        String dbhandlerPort = System.getenv("BEVERAGE_STORE_DBHANDLER_SERVICE_SERVICE_PORT");

        base = "http://" + dbhandlerUri + ":" + dbhandlerPort;
        method = "";
        entity = "";
        specification = "";
    }

    /**
     * Sets the method of the REST request to GET.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder get() {
        method = "/get";
        return this;
    }

    /**
     * Sets the method of the REST request to CREATE.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder create() {
        method = "/create";
        return this;
    }

    /**
     * Sets the method of the REST request to EDIT.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder edit() {
        method = "/edit";
        return this;
    }

    /**
     * Sets the method of the REST request to REMOVE.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder remove() {
        method = "/remove";
        return this;
    }

    /**
     * Sets the entity of the REST request to BOTTLE.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder bottle() {
        entity = "/bottle";
        return this;
    }

    /**
     * Sets the entity of the REST request to CRATE.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder crate() {
        entity = "/crate";
        return this;
    }

    /**
     * Sets the specification of the REST request to ALL.
     *
     * @return The URLBuilder object.
     */
    public URLBuilder all() {
        specification = "/all";
        return this;
    }

    /**
     * Sets the specification of the REST request to the specified ID.
     *
     * @param id The ID to be included in the URL specification.
     * @return The URLBuilder object.
     */
    public URLBuilder id(String id) {
        specification = "/" + id;
        return this;
    }

    /**
     * Builds the URL for the REST request.
     *
     * @return The URL object representing the constructed URL.
     * @throws MalformedURLException If the URL is malformed.
     */
    public URL build() throws MalformedURLException {
        return new URL(base + method + entity + specification);
    }
}
