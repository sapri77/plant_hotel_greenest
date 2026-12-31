package model;

// Arv: CarnivorousPlant ärver från basklassen Plant
public class CarnivorousPlant extends Plant {

    // Konstanter för beräkningen (basnivå + extra tillskott per meter)
    private static final double BASE_WATER_AMOUNT = 0.1;
    private static final double EXTRA_WATER_PER_METER = 0.2;

    public CarnivorousPlant(String name, double heightInMeters) {
        // Anropar basklassens (Plant) konstruktor
        super(name, heightInMeters);
    }

    // Polymorfism: CarnivorousPlant räknar ut sitt eget specifika vätskebehov
    @Override
    public double calculateWaterAmount() {
        return BASE_WATER_AMOUNT + (EXTRA_WATER_PER_METER * getHeightInMeters());
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.PROTEIN_DRINK;
    }
}
