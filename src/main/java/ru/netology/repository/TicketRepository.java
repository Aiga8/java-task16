package ru.netology.repository;

import ru.netology.domain.Ticket;

public class TicketRepository {

    private Ticket[] tickets = new Ticket[0];


    public void addTicket(Ticket ticket) {
        int t = tickets.length + 1;
        Ticket[] tmp = new Ticket[t];
        for (int i = 0; i < tickets.length; i++) {
            tmp[i] = tickets[i];
        }
        tmp[tmp.length - 1] = ticket;
        tickets = tmp;

    }

    public void removeById (int id) throws NotFoundException {

        Ticket result = findById(id);
            if(result == null) {
                throw new NotFoundException("Element with id: " + id + " not found");
            }

        Ticket[] tmp = new Ticket[tickets.length - 1];
        int j = 0;
        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i].getId() != id) {
                tmp[j] = tickets[i];
                j++;
            }
        }
        tickets = tmp;
    }

    public Ticket[] findAll() {
        return tickets;
    }

    public Ticket findById(int id) {
        for (Ticket ticket : findAll()) {
          if (ticket.getId() == id) {
            return ticket;
          }
        }
        return null;
      }

    
}
