package com.service;
//Manages journey-related operations like planning a journey, generating bills, and rescheduling journeys. It leverages the Route and Order classes to facilitate these operations.
import com.model.Journey;
import com.model.Order;
import com.model.Route;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.DayOfWeek;

public class JourneyService {
    private List<Route> routes;
    private List<Order> orders;

    public JourneyService(List<Route> routes, List<Order> orders) {
        this.routes = routes;
        this.orders = orders;
    }
    public void planJourney() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n🚌 Plan Journey");

        // 1. Display all available routes
        System.out.println("\nAvailable Routes:");
        for (int i = 0; i < routes.size(); i++) {
            System.out.println((i + 1) + ". " + routes.get(i).getSource() 
                               + " -> " + routes.get(i).getDestination() 
                               + " | Date: " + routes.get(i).getJourneyDate()
                               + " | Price: " + routes.get(i).getTicketPricePerPassenger()
                               + " | Seats: " + routes.get(i).getNoOfSeatsAvailable());
        }

        // 2. Let the user pick a route
        System.out.print("\nSelect a route (number): ");
        int routeNumber = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (routeNumber < 1 || routeNumber > routes.size()) {
            System.out.println("❌ Invalid route selection.");
            return;
        }

        Route selectedRoute = routes.get(routeNumber - 1);

        // 3. Enter number of passengers
        System.out.print("Enter number of passengers: ");
        int noOfPassengers = scanner.nextInt();
        scanner.nextLine();

        if (noOfPassengers > selectedRoute.getNoOfSeatsAvailable()) {
            System.out.println("❌ Not enough seats available.");
            return;
        }

        // 4. Create Order
        Order newOrder = createOrder(selectedRoute.getJourneyDate(), noOfPassengers, selectedRoute);
        orders.add(newOrder);

        // ✅ update seat count correctly
        selectedRoute.setNoOfSeatsAvailable(selectedRoute.getNoOfSeatsAvailable() - noOfPassengers);

        System.out.println("\n✅ Journey planned successfully! Happy Journey" );
        System.out.println("Order details: " + newOrder);
    }


        public void reScheduleJourney() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("\nRe-Schedule Journey");

            System.out.print("Enter your Order ID: ");
            int orderId = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline

            // Find the order by ID
            Order orderToReschedule = findOrderById(orderId);
            if (orderToReschedule != null) {
                System.out.print("Enter new journey date (YYYY-MM-DD): ");
                String newDateStr = scanner.nextLine();
                LocalDate newDate = LocalDate.parse(newDateStr, DateTimeFormatter.ISO_LOCAL_DATE);

                // Check if the route is available for the new date
                List<Route> availableRoutes = getRoutes(orderToReschedule.getRoute().getSource(), 
                                                        orderToReschedule.getRoute().getDestination(), 
                                                        newDate, 
                                                        orderToReschedule.getRequestedJourneyPlan().getNumberOfPassengers());

                if (!availableRoutes.isEmpty()) {
                    // Update the journey date
                    orderToReschedule.getRequestedJourneyPlan().setJourneyDate(newDate);
                    System.out.println("Journey rescheduled successfully. Updated order details: " + orderToReschedule);
                } else {
                    System.out.println("No available routes for the new journey date.");
                }
            } else {
                System.out.println("Order not found.");
            }
        }


   
        private List<Route> getRoutes(String source, String destination, LocalDate date, int numberOfPassengers) {
            List<Route> matchingRoutes = new ArrayList<>();
            for (Route route : this.routes) {
                if (route.getSource().equals(source) &&
                    route.getDestination().equals(destination) &&
                    route.getJourneyDate().isEqual(date) &&
                    route.getNoOfSeatsAvailable() >= numberOfPassengers) {
                    matchingRoutes.add(route);
                }
            }
            return matchingRoutes;
        }

        private Order createOrder(LocalDate date, int passengers, Route selectedRoute) {
            Order newOrder = new Order();
            double bookingCost = selectedRoute.getTicketPricePerPassenger() * passengers;

            // Adding surge pricing for weekends
            if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY || date.getDayOfWeek() == DayOfWeek.FRIDAY) {
                bookingCost += 200; // Weekend surge
                bookingCost += bookingCost * 0.1; // Adding 10% GST
            }

            newOrder.setOrderAmount(bookingCost);
            newOrder.setRoute(selectedRoute);
            newOrder.setRequestedJourneyPlan(new Journey(date, passengers)); // Assuming Journey constructor takes date and passengers
            newOrder.setOrderStatus("created");
            newOrder.setOrderId(orders.size() + 1); // Simple way to generate a unique order ID

            return newOrder;
        }
        private Order findOrderById(int orderId) {
            for (Order order : orders) {
                if (order.getOrderId() == orderId) {
                    return order;
                }
            }
            return null; // Return null if no order is found with the given ID
        }
}
