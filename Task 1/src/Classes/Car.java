package Classes;

import Interfaces.Identifiable;
import enums.FuelType;
import enums.Transmission;

import java.util.UUID;

public class Car implements Identifiable {
    private UUID id;
    private String brand;
    private String model;
    private int year;
    private FuelType fuelType;
    private Transmission transmission;
    private double basePrice;

    public Car(String brand,String model,int year,FuelType fuelType,Transmission transmission,double basePrice){
        this.id = UUID.randomUUID();
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
        this.transmission = transmission;
        this.basePrice = basePrice;
    }

    public UUID getId(){
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String toString() {
        return brand + " " + model + " " + year + " " + basePrice +"$";
    }
}
