package de.uniba.dsg.jaxrs.models.dto;

import de.uniba.dsg.jaxrs.models.Bottle;
import de.uniba.dsg.jaxrs.resources.BottleResource;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.xml.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "bottle")
@XmlType(propOrder = {"id", "name", "volume","isAlcoholic","volumePercent","price", "supplier", "inStock", "href"})
public class BottleDTO {

    private int id;
    @XmlElement(required = true)
    private String name;
    private double volume;
    private boolean isAlcoholic;
    private double volumePercent;
    @XmlElement(required = true)
    private double price;
    private String supplier;
    @XmlElement(required = true)
    private int inStock;

    private URI href;

    public BottleDTO() {

    }

    public BottleDTO(final Bottle bottle, final URI baseUri) {
        this.id = bottle.getId();
        this.name = bottle.getName();
        this.volume  = bottle.getVolume();
        this.isAlcoholic = bottle.isAlcoholic();
        this.volumePercent = bottle.getVolumePercent();
        this.supplier = bottle.getSupplier();
        this.price = bottle.getPrice();
        this.inStock = bottle.getInStock();
        this.href = UriBuilder.fromUri(baseUri).path(BottleResource.class)
                .path(BottleResource.class, "getBottle").build(this.id);
    }

    public static List<BottleDTO> marshall(final List<Bottle> bottleList, final URI baseUri) {
        final ArrayList<BottleDTO> bottleDTOS = new ArrayList<>();
        for (final Bottle bottle : bottleList) {
            bottleDTOS.add(new BottleDTO(bottle, baseUri));
        }
        return bottleDTOS;
    }

    public Bottle unmarshall() {
        return new Bottle(this.id, this.name, this.volume, this.isAlcoholic, this.volumePercent, this.price, this.supplier, this.inStock);
    }


}
