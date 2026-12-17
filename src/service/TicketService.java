package service;

import entity.Ticket;
import java.util.List;

public class TicketService {
    private List<Ticket> tickets;

    public TicketService(List<Ticket> tickets) {
        this.tickets = tickets;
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
