package entity;

public class ReparationEcran extends Reparation {
    public ReparationEcran(String description) {
        super(description);
    }

    @Override
    public double calculerPrix() {
        return 15000;
    }
}
