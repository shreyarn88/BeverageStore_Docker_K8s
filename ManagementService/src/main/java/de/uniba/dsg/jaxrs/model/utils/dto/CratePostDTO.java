package de.uniba.dsg.jaxrs.model.utils.dto;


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

    public BottlePostDTO getBottle() {
        return bottle;
    }

    public void setBottle(BottlePostDTO bottle) {
        this.bottle = bottle;
    }

    public int getNoOfBottles() {
        return noOfBottles;
    }

    public void setNoOfBottles(int noOfBottles) {
        this.noOfBottles = noOfBottles;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getInStock() {
        return inStock;
    }

    public void setInStock(int inStock) {
        this.inStock = inStock;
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
