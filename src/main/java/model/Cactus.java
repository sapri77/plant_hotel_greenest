package model;

// Arv: Cactus ärver från basklassen Plant
public class Cactus extends Plant {

    // Konstant för kaktusens fasta vätskebehov (2 cl = 0,02 liter per dag)
    private static final double DAILY_WATER_AMOUNT = 0.02;

    public Cactus(String name, double heightInMeters) {
        // Anropar basklassens (Plant) konstruktor
        super(name, heightInMeters);
    }

    // Polymorfism: Cactus returnerar alltid samma mängd oavsett längd
    @Override
    public double calculateWaterAmount() {
        return DAILY_WATER_AMOUNT;
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.MINERAL_WATER;
    }
}
