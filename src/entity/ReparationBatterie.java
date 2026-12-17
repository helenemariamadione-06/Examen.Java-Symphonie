package entity;

public class ReparationBatterie extends Reparation {
    public ReparationBatterie(String description) {
        super(description);
    }

    @Override
    public double calculerPrix() {
        return 10000;
    }
}
