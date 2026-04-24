package de.uniba.dsg.jaxrs.models.dto;


import de.uniba.dsg.jaxrs.models.Crate;
import de.uniba.dsg.jaxrs.resources.CrateResource;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.xml.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "crate")
@XmlType(propOrder = {"id", "bottle", "noOfBottles","price","inStock", "href"})
public class CrateDTO {
    private int id;

    private BottleDTO bottle;
    private int noOfBottles;
    @XmlElement(required = true)
    private double price;

    @XmlElement(required = true)
    private int inStock;

    private URI href;

    public CrateDTO() {
    }

    public CrateDTO(final Crate crate, final URI baseUri) {
        this.id = crate.getId();
        this.bottle = new BottleDTO(crate.getBottle(), baseUri);
        this.noOfBottles = crate.getNoOfBottles();
        this.price = crate.getPrice();
        this.inStock = crate.getInStock();
        this.href = UriBuilder.fromUri(baseUri).path(CrateResource.class)
                .path(CrateResource.class, "getCrate").build(this.id);
    }

    public static List<CrateDTO> marshall(final List<Crate> bottleList, final URI baseUri) {
        final ArrayList<CrateDTO> crateDTOS = new ArrayList<>();
        for (final Crate crate : bottleList) {
            crateDTOS.add(new CrateDTO(crate, baseUri));
        }
        return crateDTOS;
    }

}
