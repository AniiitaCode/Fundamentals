package Fundamentals.Fundamentals_6.VehicleCatalogue;

public class Vehicle {

    private String type;
    private String model;
    private String color;
    private int horsePower;


    public Vehicle(String type, String model, String color, int horsePower) {

        this.type = type;
        this.model = model;
        this.color = color;
        this.horsePower = horsePower;
    }

    public String getType() {
        return this.type;
    }

    public void setType() {
        this.type = type;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel() {
        this.model = model;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor() {
        this.color = color;
    }

    public int getHorsePower() {
        return this.horsePower;
    }

    public void setHorsePower() {
        this.horsePower = horsePower;
    }
}
