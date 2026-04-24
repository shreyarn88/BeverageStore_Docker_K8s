package de.uniba.dsg.jaxrs.controller;

import de.uniba.dsg.jaxrs.db.DB;
import de.uniba.dsg.jaxrs.models.Bottle;

import java.util.List;
import java.util.Optional;

public class BottleService {

    // Singleton instance
    public static final BottleService instance = new BottleService();

    private DB db = DB.getInstance();

    private BottleService() {
        // Private constructor to enforce singleton pattern
    }

    /**
     * Retrieve all bottles from the in-memory database.
     *
     * @return List of bottles.
     */
    public List<Bottle> getBottles() {
        return this.db.getBottles();
    }

    /**
     * Get a specific bottle by its ID.
     *
     * @param id The ID of the bottle to retrieve.
     * @return The bottle with the given ID or null if not found.
     */
    public Bottle getBottleById(final int id) {
        return this.db.getBottle(id);
    }

    /**
     * Add a new bottle to the in-memory database.
     *
     * @param newBottle The bottle object to be added.
     * @return The newly added bottle.
     */
    public Bottle addBottle(final Bottle newBottle) {
        if (newBottle == null) {
            return null;
        }

        this.db.addBottleToDb(newBottle);
        return newBottle;
    }

    /**
     * Update an existing bottle with the given ID.
     *
     * @param id           The ID of the bottle to be updated.
     * @param updatedBottle The updated bottle object.
     * @return The updated bottle or null if not found.
     */
    public Bottle updateBottle(final int id, final Bottle updatedBottle) {
        final Bottle bottle = this.getBottleById(id);

        if (bottle == null || updatedBottle == null) {
            return null;
        }

        // Update the fields of the bottle with the new values from updatedBottle
        Optional.ofNullable(updatedBottle.getName()).ifPresent(bottle::setName);
        Optional.ofNullable(updatedBottle.getVolume()).ifPresent(bottle::setVolume);
        Optional.ofNullable(updatedBottle.isAlcoholic()).ifPresent(bottle::setAlcoholic);
        Optional.ofNullable(updatedBottle.getVolumePercent()).ifPresent(bottle::setVolumePercent);
        Optional.ofNullable(updatedBottle.getPrice()).ifPresent(bottle::setPrice);
        Optional.ofNullable(updatedBottle.getSupplier()).ifPresent(bottle::setSupplier);
        Optional.ofNullable(updatedBottle.getInStock()).ifPresent(bottle::setInStock);

        this.db.updateBottle(bottle);
        return bottle;
    }

    /**
     * Delete a bottle with the given ID from the in-memory database.
     *
     * @param id The ID of the bottle to be deleted.
     * @return True if the bottle was successfully deleted, false otherwise.
     */
    public boolean deleteBottle(final int id) {
        return this.db.deleteBottle(id);
    }
}
