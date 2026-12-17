package entity;

import java.util.ArrayList;
import java.util.List;

public final class Ticket {
    private static int compteur = 0;
    private final int numero = ++compteur;
    private Client client;
    private List<Reparation> reparations = new ArrayList<>();

    public Ticket(Client client) {
        this.client = client;
    }

    public Ticket(Client client, Reparation reparation) {
        this.client = client;
        this.reparations.add(reparation);
    }

    public void ajouterReparation(Reparation r) {
        reparations.add(r);
    }

    public void ajouterReparation(Reparation r1, Reparation r2) {
        reparations.add(r1);
        reparations.add(r2);
    }

    public int getNumero() {
        return numero;
    }
}
