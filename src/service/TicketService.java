package service;

import entity.Ticket;
import java.util.ArrayList;
import java.util.List;

public class TicketService {
    private List<Ticket> tickets = new ArrayList<>();

    public void ajouterTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public Ticket retrouverTicket(int numero) {
        for (Ticket ticket : tickets) {
            if (ticket.getNumero() == numero) {
                return ticket;
            }
        }
        return null;
    }
}
