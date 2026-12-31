package model;

// Interface: ett kontrakt som kräver att varje växt kan räkna ut sitt dagliga vätskebehov
public interface Waterable {
    double calculateWaterAmount();
    LiquidType getLiquidType();
}
