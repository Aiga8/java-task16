package ru.netology.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.domain.Ticket;
import ru.netology.manager.TicketManager;
import static org.junit.jupiter.api.Assertions.*;

public class TicketRepositoryTest {

    private TicketRepository repository;
    private TicketManager manager;
    private Ticket ticket1;
    private Ticket ticket2;
    private Ticket ticket3;
    private Ticket ticket4;
    
    @BeforeEach
    void setUp() {
        repository = new TicketRepository();
        manager = new TicketManager(repository);
        
        ticket1 = new Ticket(1, 1000.0, "SKO", "VKO", 60);
        ticket2 = new Ticket(2, 2000.0, "SKO", "VKO", 90);
        ticket3 = new Ticket(3, 500.0, "SKO", "VKO", 120);
        ticket4 = new Ticket(4, 500.0, "VKO", "SKO", 80);
        
    }
    
    @Test 
    void shouldAddTicketToEmptyRepository() {

        repository.addTicket(ticket1);

        int expected = 1;
        int actual = repository.findAll().length;
        assertEquals(expected, actual);    
    }
    
    @Test
    void shouldAddTicketToNonEmptyRepository() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        
        int expected = 2;
        int actual = repository.findAll().length;

        assertEquals(expected, actual); 
    }
    

    @Test
    void shouldRemoveByIdWhenTicketExists() {
        repository.addTicket(ticket1);
        repository.removeById(1);
        
        int expected = 0;
        int actual = repository.findAll().length;

        assertEquals(expected, actual); 
    }

    @Test
    void shouldRemoveByIdWhenTicketDoesNotExist() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        
        assertThrows(NotFoundException.class, () -> {
            repository.removeById(3);
        });
    }

    @Test
    void shouldRemoveByIdFromEmptyRepository() {
        
        assertThrows(NotFoundException.class, () -> {
            repository.removeById(1);
        });
    }

    @Test
    void shouldRemoveByIdWhenMultipleTicketsExist() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.removeById(2);
        
        Ticket[] actual = repository.findAll();
        Ticket[] expected = {ticket1, ticket3};

        assertEquals(expected.length, actual.length);
        assertEquals(expected[0], actual[0]);
        assertEquals(expected[1], actual[1]);
    }

    

    @Test
    void shouldFindAllTickets() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);
        
        int expected = 4;
        int actual = repository.findAll().length;

        assertEquals(expected, actual); 
    }

    @Test
    void shouldFindAllWhenRepositoryIsEmpty() {
        
        int expected = 0;
        int actual = repository.findAll().length;

        assertEquals(expected, actual); 
    }
    
    
}
