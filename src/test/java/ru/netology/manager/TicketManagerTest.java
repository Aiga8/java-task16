package ru.netology.manager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.domain.Ticket;
import ru.netology.repository.TicketRepository;

import java.util.Comparator;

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
        
        ticket1 = new Ticket(1, 1000.0, "SKO", "VKO", 60);
        ticket2 = new Ticket(2, 2000.0, "SKO", "VKO", 90);
        ticket3 = new Ticket(3, 500.0, "SKO", "VKO", 120);
        ticket4 = new Ticket(4, 500.0, "VKO", "SKO", 80);
        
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
        Ticket ticket5 = new Ticket(5, 1000.0, "SKO", "VKO", 60);
        
        int result = ticket1.compareTo(ticket5);
        
        assertEquals(0, result);
    }

    // Тесты для findAll с Comparator
    @Test
    void shouldFindAllTicketsSortedByFlyTime() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);

        Comparator<Ticket> byFlyTime = Comparator.comparingInt(Ticket::getFlyTime);
        Ticket[] actual = manager.findAll("SKO", "VKO", byFlyTime);
        Ticket[] expected = {ticket1, ticket2, ticket3};

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllTicketsSortedByPrice() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);
        repository.addTicket(ticket3);
        repository.addTicket(ticket4);

        Comparator<Ticket> byPrice = Comparator.comparingDouble(Ticket::getPrice);
        Ticket[] actual = manager.findAll("SKO", "VKO", byPrice);
        Ticket[] expected = {ticket3, ticket1, ticket2};

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllTicketsReturnEmptyArrayWhenRepositoryIsEmpty() {
        Comparator<Ticket> byFlyTime = Comparator.comparingInt(Ticket::getFlyTime);
        Ticket[] actual = manager.findAll("SKO", "VKO", byFlyTime);
        Ticket[] expected = {};

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllTicketsReturnEmptyArrayWhenNoTicketsFound() {
        repository.addTicket(ticket1);
        repository.addTicket(ticket2);

        Comparator<Ticket> byFlyTime = Comparator.comparingInt(Ticket::getFlyTime);
        Ticket[] actual = manager.findAll("KZN", "VKO", byFlyTime);
        Ticket[] expected = {};

        assertArrayEquals(expected, actual);
    }

    
}
