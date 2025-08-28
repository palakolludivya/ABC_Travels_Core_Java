package com.model;

import java.time.LocalDate;

public class Route {
    private int id;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private double ticketPricePerPassenger;
    private int noOfSeatsAvailable;

    public Route(int id, String source, String destination, LocalDate journeyDate, double ticketPricePerPassenger, int noOfSeatsAvailable) {
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.journeyDate = journeyDate;
        this.ticketPricePerPassenger = ticketPricePerPassenger;
        this.noOfSeatsAvailable = noOfSeatsAvailable;
    }

    // ✅ Getters
    public int getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public double getTicketPricePerPassenger() {
        return ticketPricePerPassenger;
    }

    public int getNoOfSeatsAvailable() {
        return noOfSeatsAvailable;
    }

    // ✅ Setter for seat updates
    public void setNoOfSeatsAvailable(int seats) {
        this.noOfSeatsAvailable = seats;
    }

    @Override
    public String toString() {
        return "Route [id=" + id + ", source=" + source + ", destination=" + destination + 
               ", journeyDate=" + journeyDate + ", price=" + ticketPricePerPassenger + 
               ", availableSeats=" + noOfSeatsAvailable + "]";
    }
}
