package isp.lab3.exercise3;

import java.util.Objects;

public class Vehicle {
    private String model;
    private String type;
    private int speed;
    private char fuelType;

    // Punctul 4: Atribut static pentru a număra obiectele create
    private static int numberOfVehicles = 0;

    // Constructor
    public Vehicle(String model, String type, int speed, char fuelType) {
        this.model = model;
        this.type = type;
        this.speed = speed;
        this.fuelType = fuelType;
        // Incrementăm contorul de fiecare dată când se creează un obiect nou
        numberOfVehicles++;
    }

    // Getters și Setters
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }

    public char getFuelType() { return fuelType; }
    public void setFuelType(char fuelType) { this.fuelType = fuelType; }

    // Punctul 4: Metodă statică pentru afișarea numărului de obiecte
    public static void displayNumberOfVehicles() {
        System.out.println("Total vehicule create: " + numberOfVehicles);
    }

    // Punctul 3: Metoda equals pentru a compara două obiecte Vehicle
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return speed == vehicle.speed &&
                fuelType == vehicle.fuelType &&
                model.equals(vehicle.model) &&
                type.equals(vehicle.type);
    }

    // Punctul 5: Metoda toString formatată conform cerinței
    @Override
    public String toString() {
        return model + " (" + type + ") speed " + speed + " fuel type " + fuelType;
    }
}