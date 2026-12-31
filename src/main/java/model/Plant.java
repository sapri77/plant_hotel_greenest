package model;

// Abstrakt basklass (arv) som implementerar interfacet Waterable
public abstract class Plant implements Waterable {
    // Inkapsling: privata fält så de inte kan ändras direkt utifrån
    private String name;
    private double heightInMeters;

    // Konstruktor som körs när en ny växt skapas
    public Plant(String name, double heightInMeters) {
        this.name = name;
        this.heightInMeters = heightInMeters;
    }

    // Getters: låter andra klasser läsa de privata fälten
    public String getName() {
        return name;
    }

    public double getHeightInMeters() {
        return heightInMeters;
    }
}
