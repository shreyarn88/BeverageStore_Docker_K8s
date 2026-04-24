package de.uniba.dsg.jaxrs.models.dto;


import de.uniba.dsg.jaxrs.models.Crate;
import jakarta.xml.bind.annotation.*;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "cratePostDto")
@XmlType(propOrder = {"bottle", "noOfBottles","price","inStock"})
public class CratePostDTO {

    private BottlePostDTO bottle;
    @XmlElement(required = true)
    private int noOfBottles;
    @XmlElement(required = true)
    private double price;
    @XmlElement(required = true)
    private int inStock;

    public CratePostDTO() {
    }

    public Crate unmarshall() {
        return new Crate(0, bottle.unmarshall(), this.noOfBottles, this.price, this.inStock);
    }

    @Override
    public String toString() {
        return "CratePostDTO{" +
                "bottle=" + bottle +
                ", noOfBottles=" + noOfBottles +
                ", price=" + price +
                ", inStock=" + inStock +
                '}';
    }
}
