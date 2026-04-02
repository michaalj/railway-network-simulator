package Projekt1.Interface;

import java.util.Random;

public interface HeavyFreightCarriageFeatures {

    Random random = new Random();
    boolean handles = random.nextBoolean();
    boolean wedges = random.nextBoolean();
    boolean straps = random.nextBoolean();
    boolean chains = random.nextBoolean();
    void brakeSound();
    void secureCargo();
}
