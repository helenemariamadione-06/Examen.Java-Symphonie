package entity;

public abstract class Reparation {
    protected String description;

    public Reparation(String description) {
        this.description = description;
    }

    public abstract double calculerPrix();
}
