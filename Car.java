class Car extends Vehicle {
    private String fuelType;

    // Constructor initializing inherited fields + new field
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year); // Calls the parent constructor
        this.fuelType = fuelType;
    }

    // Overriding the displayDetails method
    @Override
    public void displayDetails() {
        super.displayDetails(); // Calls the parent's display method
        System.out.println("Fuel Type: " + fuelType);
    }
}