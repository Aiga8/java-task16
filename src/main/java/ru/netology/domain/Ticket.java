package ru.netology.domain;

public class Ticket implements Comparable<Ticket> {

    private int id;
    private double price;
    private String arrivalIATA;
    private String departureIATA;
    private int flyTime;

    public Ticket(int id, double price, String departureIATA, String arrivalIATA, int flyTime) {
        this.id = id;
        this.price = price;
        this.departureIATA = departureIATA;
        this.arrivalIATA = arrivalIATA;
        this.flyTime = flyTime;
    }

    public int getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public String getDepartureIATA() {
        return departureIATA;
    }

    public String getArrivalIATA() {
        return arrivalIATA;
    }

    public int getFlyTime() {
        return flyTime;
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
