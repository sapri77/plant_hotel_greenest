package model;

// Arv: Palm ärver från basklassen Plant
public class Palm extends Plant {

    // Konstant för beräkningsvärdet (0,5 liter per meter)
    private static final double WATER_PER_METER = 0.5;

    public Palm(String name, double heightInMeters) {
        // Anropar basklassens (Plant) konstruktor för att sätta namn och längd
        super(name, heightInMeters);

    }

    // Polymorfism: Palm räknar ut sitt eget specifika vätskebehov
    @Override
    public double calculateWaterAmount() {
        return WATER_PER_METER * getHeightInMeters();
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.TAP_WATER;
    }
}
