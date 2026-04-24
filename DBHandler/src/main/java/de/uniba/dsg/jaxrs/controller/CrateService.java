package de.uniba.dsg.jaxrs.controller;

import de.uniba.dsg.jaxrs.db.DB;
import de.uniba.dsg.jaxrs.models.Bottle;
import de.uniba.dsg.jaxrs.models.Crate;

import java.util.List;
import java.util.Optional;

public class CrateService {

    public static final CrateService instance = new CrateService();

    private DB db = DB.getInstance();

    private CrateService() {
        // Private constructor to enforce singleton pattern
    }

    /**
     * Retrieve all crates from the in-memory database.
     *
     * @return List of crates.
     */
    public List<Crate> getCrates() {
        return this.db.getCrates();
    }

    /**
     * Get a specific crate by its ID.
     *
     * @param id The ID of the crate to retrieve.
     * @return The crate with the given ID or null if not found.
     */
    public Crate getCrateById(final int id) {
        return this.db.getCrate(id);
    }

    /**
     * Add a new crate to the in-memory database.
     *
     * @param newCrate The crate object to be added.
     * @return The newly added crate.
     */
    public Crate addCrate(final Crate newCrate) {
        if (newCrate == null) {
            return null;
        }

        Bottle bottle = db.getBottleByName(newCrate.getBottle().getName());
        if (bottle != null) {
            newCrate.getBottle().setId(bottle.getId());
            db.updateBottle(newCrate.getBottle());
        } else {
            db.addBottleToDb(newCrate.getBottle());
        }

        this.db.addCrateToDb(newCrate);
        return newCrate;
    }

    /**
     * Update an existing crate with the given ID.
     *
     * @param id           The ID of the crate to be updated.
     * @param updatedCrate The updated crate object.
     * @return The updated crate or null if not found.
     */
    public Crate updateCrate(final int id, final Crate updatedCrate) {
        final Crate crate = this.getCrateById(id);

        if (crate == null || updatedCrate == null || updatedCrate.getBottle() == null) {
            return null;
        }

        // Update the fields of the crate with the new values from updatedCrate
        Optional.ofNullable(updatedCrate.getNoOfBottles()).ifPresent(crate::setNoOfBottles);
        Optional.ofNullable(updatedCrate.getPrice()).ifPresent(crate::setPrice);
        Optional.ofNullable(updatedCrate.getInStock()).ifPresent(crate::setInStock);

        Bottle bottle = db.getBottleByName(updatedCrate.getBottle().getName());
        if (bottle != null) {
            updatedCrate.getBottle().setId(bottle.getId());
            db.updateBottle(updatedCrate.getBottle());
        } else {
            db.addBottleToDb(updatedCrate.getBottle());
        }

        crate.setBottle(updatedCrate.getBottle());
        this.db.updateCrate(crate);
        return crate;
    }

    /**
     * Delete a crate with the given ID from the in-memory database.
     *
     * @param id The ID of the crate to be deleted.
     * @return True if the crate was successfully deleted, false otherwise.
     */
    public boolean deleteCrate(final int id) {
        return this.db.deleteCrate(id);
    }
}
