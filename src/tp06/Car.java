package tp06;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Car {
    private double temporalDropRate=0.001;
    private double mileageDropRate=0.002;
    private final String brand;
    private final LocalDate onRoad;
    private final double purchasePrice;
    private LocalDate onSale;
    private double salePrice;
    private int mileage;



    public Car(String brand, LocalDate onRoad, double pPrice, LocalDate onSale, double sPrice, int km){
        this.brand=brand;
        this.onRoad=onRoad;
        this.purchasePrice=pPrice;
        this.onSale=onSale;
        this.salePrice=sPrice;
        this.mileage=km;
    }

    public Car(String brand, LocalDate onRoad, double pPrice, int km){
        this(brand,onRoad,pPrice,LocalDate.now(),pPrice,km);
    }

    public double getTemporalDropRate() {
        return temporalDropRate;
    }
    public double getMileageDropRate() {
        return mileageDropRate;
    }


    public String getBrand() {
        return brand;
    }

    public LocalDate getOnRoad() {
        return onRoad;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public LocalDate getOnSale() {
        return onSale;
    }

    public void setOnSale(LocalDate onSale) {
        this.onSale = onSale;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    private void setSalePrice(double salePrice){
        if(salePrice <0) this.setSalePrice(0);
        else this.setSalePrice(salePrice);
    }

    public double computeDropRate(){
        return (this.temporalDropRate*LocalDate.now().until(onRoad,ChronoUnit.MONTHS)) + (this.mileageDropRate*this.mileage/1000)
    }

    public void priceEstimation(){
        this.setSalePrice((1-this.computeDropRate())*purchasePrice);
    }

    public double getSalePrice(){
        this.priceEstimation();
        return this.salePrice;
    }
}