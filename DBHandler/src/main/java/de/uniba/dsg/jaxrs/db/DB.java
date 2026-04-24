package de.uniba.dsg.jaxrs.db;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.uniba.dsg.jaxrs.models.Bottle;
import de.uniba.dsg.jaxrs.models.Crate;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class DB {

    private static final Logger logger = Logger.getLogger("DB");

    private final ObjectMapper objectMapper;
    private final AtomicInteger nextBottleId = new AtomicInteger(16);
    private final AtomicInteger nextCrateId = new AtomicInteger(9);
    private static DB db_instance = null;

    private DB() {
        objectMapper = new ObjectMapper();
        List<Bottle> bottles = initializeBottles();
        List<Crate> crates = initializeCrates(bottles);
        writeBottlesToFile(bottles);
        writeCratesToFile(crates);
    }

    public static DB getInstance() {
        if (db_instance == null) {
            db_instance = new DB();
        }
        return db_instance;
    }

    // Start bottle queries

    /**
     * Initializes the list of bottles.
     *
     * @return the list of initialized bottles
     */
    private List<Bottle> initializeBottles() {
        return new ArrayList<>(Arrays.asList(
                // Initialize bottles here
        ));
    }

    /**
     * Writes the list of bottles to individual files.
     *
     * @param bottles the list of bottles to be written
     */
    private void writeBottlesToFile(List<Bottle> bottles) {
        logger.info("Writing bottle data to files...");
        for (Bottle bottle : bottles) {
            try {
                CustomFileHandler.getInstance().writeToFile("bottle" + bottle.getId(), objectMapper.writeValueAsString(bottle));
            } catch (IOException e) {
                logger.log(Level.SEVERE, "Cannot initialize bottles ", e);
            }
        }
        logger.info("Bottle data written to file successfully ");
    }

    /**
     * Retrieves all bottles from the database.
     *
     * @return the list of bottles
     */
    public List<Bottle> getBottles() {
        try {
            List<String> list = CustomFileHandler.getInstance().readAllFromFile("bottle");
            return list.stream().map(s -> {
                try {
                    return objectMapper.readValue(s, Bottle.class);
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                }
            }).collect(Collectors.toList());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Cannot get bottles ", e);
        }
        return Collections.emptyList();
    }

    /**
     * Retrieves a bottle from the database based on the ID.
     *
     * @param id the ID of the bottle
     * @return the bottle object if found, otherwise null
     */
    public Bottle getBottle(final int id) {
        try {
            String data = CustomFileHandler.getInstance().readFromFile("bottle" + id);
            return objectMapper.readValue(data, Bottle.class);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Cannot get bottle ", e);
            return null;
        }
    }

    /**
     * Retrieves a bottle from the database based on the name.
     *
     * @param name the name of the bottle
     * @return the bottle object if found, otherwise null
     */
    public Bottle getBottleByName(final String name) {
        List<Bottle> bottles = getBottles();
        return bottles.stream().filter(c -> c.getName().equals(name)).findFirst().orElse(null);
    }

    /**
     * Adds a bottle to the database.
     *
     * @param bottle the bottle to be added
     */
    public void addBottleToDb(final Bottle bottle) {
        bottle.setId(nextBottleId.incrementAndGet());
        writeBottlesToFile(Collections.singletonList(bottle));
    }

    /**
     * Updates a bottle in the database.
     *
     * @param bottle the updated bottle
     */
    public void updateBottle(final Bottle bottle) {
        writeBottlesToFile(Collections.singletonList(bottle));
    }

    /**
     * Deletes a bottle from the database.
     *
     * @param id the ID of the bottle to be deleted
     * @return true if the deletion is successful, false otherwise
     */
    public boolean deleteBottle(final int id) {
        try {
            return CustomFileHandler.getInstance().deleteFile("bottle" + id);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Cannot delete bottle ", e);
            return false;
        }
    }

    // End bottle queries

    // Start crate queries

    /**
     * Initializes the list of crates.
     *
     * @param bottles the list of bottles for the crates
     * @return the list of initialized crates
     */
    private List<Crate> initializeCrates(List<Bottle> bottles) {
        return new ArrayList<>(Arrays.asList(
                // Initialize crates here
        ));
    }

    /**
     * Writes the list of crates to individual files.
     *
     * @param crates the list of crates to be written
     */
    private void writeCratesToFile(List<Crate> crates) {
        logger.info("Writing crate data to files...");
        for (Crate crate : crates) {
            try {
                CustomFileHandler.getInstance().writeToFile("crate" + crate.getId(), objectMapper.writeValueAsString(crate));
            } catch (IOException e) {
                logger.log(Level.SEVERE, "Cannot initialize crates ", e);
            }
        }
        logger.info("Crate data written to file successfully ");
    }

    /**
     * Retrieves all crates from the database.
     *
     * @return the list of crates
     */
    public List<Crate> getCrates() {
        try {
            List<String> list = CustomFileHandler.getInstance().readAllFromFile("crate");
            return list.stream().map(s -> {
                try {
                    return objectMapper.readValue(s, Crate.class);
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                }
            }).collect(Collectors.toList());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Cannot get crates ", e);
        }
        return Collections.emptyList();
    }

    /**
     * Retrieves a crate from the database based on the ID.
     *
     * @param id the ID of the crate
     * @return the crate object if found, otherwise null
     */
    public Crate getCrate(final int id) {
        try {
            String data = CustomFileHandler.getInstance().readFromFile("crate" + id);
            return objectMapper.readValue(data, Crate.class);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Cannot get crate ", e);
            return null;
        }
    }

    /**
     * Adds a crate to the database.
     *
     * @param crate the crate to be added
     */
    public void addCrateToDb(final Crate crate) {
        crate.setId(nextCrateId.incrementAndGet());
        writeCratesToFile(Collections.singletonList(crate));
    }

    /**
     * Updates a crate in the database.
     *
     * @param crate the updated crate
     */
    public void updateCrate(final Crate crate) {
        writeCratesToFile(Collections.singletonList(crate));
    }

    /**
     * Deletes a crate from the database.
     *
     * @param id the ID of the crate to be deleted
     * @return true if the deletion is successful, false otherwise
     */
    public boolean deleteCrate(final int id) {
        try {
            return CustomFileHandler.getInstance().deleteFile("crate" + id);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Cannot delete crate ", e);
            return false;
        }
    }

    // End crate queries
}
