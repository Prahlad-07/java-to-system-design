/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.FoodDelivery;

/*
 * Topic: Design a food delivery platform like Swiggy or Zomato.
 * Problem: Allow a customer to place an order, compute price from menu items, and assign the nearest available delivery agent.
 * Core Entities: DeliveryPlatform, Restaurant, MenuItem, DeliveryAgent, and FoodOrder.
 * Important 1: Keep restaurant menu logic separate from delivery assignment so the design stays clean.
 * Important 2: In interviews, discuss order states, payment flow, live tracking, and handling multiple restaurants or agents.
 * Interview Focus: This problem combines catalog modeling, pricing, and resource allocation in one workflow.
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class FoodDeliveryDemo {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Pizza Hub", 8);
        restaurant.addMenuItem(new MenuItem("Margherita", 220));
        restaurant.addMenuItem(new MenuItem("Garlic Bread", 120));

        DeliveryPlatform deliveryPlatform = new DeliveryPlatform();
        deliveryPlatform.addAgent(new DeliveryAgent("A1", "Rohit", 10));
        deliveryPlatform.addAgent(new DeliveryAgent("A2", "Vikas", 4));

        FoodOrder order = deliveryPlatform.placeOrder(restaurant, "Prahlad", List.of("Margherita", "Garlic Bread"), 6)
                .orElseThrow(() -> new IllegalStateException("Agent should be assigned for the sample order."));

        System.out.println("Order placed: " + order);
    }
}

class DeliveryPlatform {
    private final List<DeliveryAgent> agents = new ArrayList<>();
    private int nextOrderNumber = 1;

    public void addAgent(DeliveryAgent agent) {
        agents.add(agent);
    }

    public Optional<FoodOrder> placeOrder(Restaurant restaurant, String customerName, List<String> itemNames, int customerLocation) {
        int totalAmount = 0;
        List<MenuItem> selectedItems = new ArrayList<>();

        for (String itemName : itemNames) {
            MenuItem menuItem = restaurant.findItem(itemName);
            if (menuItem == null) {
                return Optional.empty();
            }
            selectedItems.add(menuItem);
            totalAmount += menuItem.price();
        }

        DeliveryAgent assignedAgent = findNearestAvailableAgent(restaurant.location());
        if (assignedAgent == null) {
            return Optional.empty();
        }

        assignedAgent.assign(customerLocation);
        FoodOrder order = new FoodOrder("ORDER-" + nextOrderNumber++, customerName, restaurant.name(), totalAmount,
                OrderStatus.OUT_FOR_DELIVERY, assignedAgent.name());
        return Optional.of(order);
    }

    private DeliveryAgent findNearestAvailableAgent(int restaurantLocation) {
        DeliveryAgent bestAgent = null;
        int bestDistance = Integer.MAX_VALUE;

        for (DeliveryAgent agent : agents) {
            if (!agent.available()) {
                continue;
            }
            int distance = Math.abs(agent.location() - restaurantLocation);
            if (distance < bestDistance) {
                bestDistance = distance;
                bestAgent = agent;
            }
        }
        return bestAgent;
    }
}

record Restaurant(String name, int location, Map<String, MenuItem> menu) {
    Restaurant(String name, int location) {
        this(name, location, new LinkedHashMap<>());
    }

    void addMenuItem(MenuItem menuItem) {
        menu.put(menuItem.name(), menuItem);
    }

    MenuItem findItem(String itemName) {
        return menu.get(itemName);
    }
}

record MenuItem(String name, int price) {
}

record FoodOrder(String orderId, String customerName, String restaurantName, int totalAmount,
                 OrderStatus status, String deliveryAgentName) {
}

class DeliveryAgent {
    private final String id;
    private final String name;
    private int location;
    private boolean available = true;

    DeliveryAgent(String id, String name, int location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String name() {
        return name;
    }

    public int location() {
        return location;
    }

    public boolean available() {
        return available;
    }

    public void assign(int customerLocation) {
        location = customerLocation;
        available = false;
    }
}

enum OrderStatus {
    CREATED,
    PREPARING,
    OUT_FOR_DELIVERY,
    DELIVERED
}
