package ru.netology.manager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.domain.Ticket;
import ru.netology.repository.TicketRepository;

public class TicketManagerTest {
    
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
        
        ticket1 = new Ticket(1, 1000.0, "SKO", "VKO");
        ticket2 = new Ticket(2, 2000.0, "SKO", "VKO");
        ticket3 = new Ticket(3, 500.0, "SKO", "VKO");
        ticket4 = new Ticket(4, 500.0, "VKO", "SKO");
        
    }
    
    @Test 
    void shouldFindTicketsByFromAndTo() {

        repository.addTicket(ticket1);
        repository.addTicket(ticket2);

        Ticket[] expected = {ticket1, ticket2};
        Ticket[] actual = manager.searchBy("SKO", "VKO");

        assertArrayEquals(expected, actual);    
    }

    @Test 
    void shouldReturnEmptyArrayWhenRepositoryIsEmpty() {

        Ticket[] expected = {};
        Ticket[] actual = manager.searchBy("SKO", "VKO");

        assertArrayEquals(expected, actual);    
    }

    @Test 
    void shouldReturnEmptyArrayWhenNoTicketsFound() {

        repository.addTicket(ticket1);
        repository.addTicket(ticket2);

        Ticket[] expected = {};
        Ticket[] actual = manager.searchBy("KZN", "VKO");

        assertArrayEquals(expected, actual);    
    }

    @Test 
    void shouldReturnSortedTicketsByPrice() {

        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);

        Ticket[] expected = {ticket3, ticket1, ticket2};
        Ticket[] actual = manager.searchBy("SKO", "VKO");

        assertArrayEquals(expected, actual);    
    }

    @Test 
    void shouldNotFindTicketsWhenFromDoesNotMatch() {

        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);

        Ticket[] expected = {};
        Ticket[] actual = manager.searchBy("KZN", "VKO");

        assertArrayEquals(expected, actual);    
    }


    @Test 
    void shouldNotFindTicketsWhenToDoesNotMatch() {

        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);

        Ticket[] expected = {};
        Ticket[] actual = manager.searchBy("SKO", "KZN");

        assertArrayEquals(expected, actual);    
    }

    @Test 
    void shouldNotFindTicketsWhenBothFromAndToDoNotMatch() {

        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);

        Ticket[] expected = {};
        Ticket[] actual = manager.searchBy("LED", "KZN");

        assertArrayEquals(expected, actual);    
    }

    @Test
    void shouldCompareTicketsWithEqualPrice() {
        Ticket ticket5 = new Ticket(5, 1000.0, "SKO", "VKO");
        
        int result = ticket1.compareTo(ticket5);
        
        assertEquals(0, result);
    }

    
}
