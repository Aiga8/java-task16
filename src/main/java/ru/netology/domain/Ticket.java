package ru.netology.domain;

public class Ticket implements Comparable<Ticket> {

    private int id;
    private double price;
    private String arrivalIATA;
    private String departureIATA;
    int flyTime;

    public Ticket(int id, double price, String departureIATA, String arrivalIATA) {
        this.id = id;
        this.price = price;
        this.departureIATA = departureIATA;
        this.arrivalIATA = arrivalIATA;
    }

    public int getId() {
        return id;
    }

    public String getDepartureIATA() {
        return departureIATA;
    }

    public String getArrivalIATA() {
        return arrivalIATA;
    }

    @Override
    public int compareTo(Ticket other) {
        if (this.price < other.price) {
            return -1;  // этот билет дешевле
        } else if (this.price > other.price) {
            return 1;   // этот билет дороже
        } else {
            return 0;   // цены равны
        }
    }

    


    
}
