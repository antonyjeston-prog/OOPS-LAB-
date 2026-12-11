import java.util.*;

public class BusRouteManagement {
    public static void main(String[] args) {

        LinkedList<String> busStops = new LinkedList<String>();

        // Adding bus stops
        busStops.addFirst("Udupi");
        busStops.addLast("Manipal");
        busStops.addLast("Brahmavar");

        System.out.println("Initial Bus Route: " + busStops);

        // Adding at beginning
        busStops.addFirst("Mangalore");
        System.out.println("Stop added at beginning.");

        // Adding at end
        busStops.addLast("Kundapura");
        System.out.println("Stop added at end.");

        // Adding at specified position
        busStops.add(2, "Karkala");
        System.out.println("Stop added at position 2.");

        // Displaying bus stops
        System.out.println("\nBus Route: " + busStops);

        // Removing by stop name
        if (busStops.remove("Manipal")) {
            System.out.println("Manipal stop removed successfully.");
        } else {
            System.out.println("Bus stop not found.");
        }

        // Removing by position
        if (busStops.size() > 2) {
            String removed = busStops.remove(2);
            System.out.println(removed + " stop removed successfully.");
        }

        // Searching for a bus stop
        String searchStop = "Udupi";

        if (busStops.contains(searchStop)) {
            System.out.println(searchStop + " stop found.");
        } else {
            System.out.println(searchStop + " stop not found.");
        }

        // Displaying final route
        System.out.println("\nFinal Bus Route:");
        for (String stop : busStops) {
            System.out.println(stop);
        }
    }
}