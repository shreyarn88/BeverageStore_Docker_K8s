package de.uniba.dsg.jaxrs.Helpers;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.logging.Logger;

/**
 * RequestHelper class provides methods for making HTTP requests.
 */
public class RequestHelper {
    private static final Logger LOGGER = Logger.getLogger(RequestHelper.class.getName());

    /**
     * ResponseTuple class holds the response code and response string.
     */
    public static class ResponseTuple {
        public int responseCode;
        public String responseString;

        ResponseTuple(int responseCode, String responseString) {
            this.responseCode = responseCode;
            this.responseString = responseString;
        }

        @Override
        public String toString() {
            return "ResponseTuple{" +
                    "responseCode=" + responseCode +
                    ", responseString='" + responseString + '\'' +
                    '}';
        }
    }

    /**
     * Constructs a new RequestHelper object.
     */
    public RequestHelper() {
    }

    /**
     * Makes a GET request to the specified URL.
     *
     * @param url The URL to make the GET request to.
     * @return ResponseTuple object containing the response code and response string.
     */
    public static ResponseTuple GETMethod(URL url) {
        StringBuilder response = new StringBuilder();
        try {
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Set timeout as per needs
            connection.setConnectTimeout(20000);
            connection.setReadTimeout(20000);

            // Set Method
            connection.setRequestMethod("GET");

            // Set Headers
            connection.setRequestProperty("Accept", "application/xml");
            connection.setRequestProperty("Content-Type", "application/xml");

            // Read XML
            InputStream inputStream = connection.getInputStream();
            byte[] res = new byte[2048];
            int i = 0;

            while ((i = inputStream.read(res)) != -1) {
                response.append(new String(res, 0, i));
            }
            inputStream.close();

            int responseCode = connection.getResponseCode();

            LOGGER.info("Response code::" + responseCode);

            return new ResponseTuple(responseCode, response.toString());

        } catch (ProtocolException e) {
            LOGGER.info("ProtocolException:" + e);
            return new ResponseTuple(500, "Protocol Exception");
        } catch (IOException e) {
            LOGGER.info("IOException:" + e);
            return new ResponseTuple(500, "IO Exception");
        }
    }
}
