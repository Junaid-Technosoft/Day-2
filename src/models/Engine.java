package models;

public class Engine {
    String type;        // Petrol, Diesel, Electric
    private int horsepower;     // Power output
    private double displacement; // Engine size (e.g., 1.6L)
    private int cylinders;      // Number of cylinders
    private String fuelType;       // Petrol, Diesel, Electric



    String helloEngine(){
        return "Hello Calling Class";
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public double getDisplacement() {
        return displacement;
    }

    public void setDisplacement(double displacement) {
        this.displacement = displacement;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    public int getCylinders() {
        return cylinders;
    }

    public void setCylinders(int cylinders) {
        this.cylinders = cylinders;
    }
}
