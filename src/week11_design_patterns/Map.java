package week11_design_patterns;

import java.util.ArrayList;
import java.util.Scanner;

public class Map {
    private String source;
    private String destination;
    private RouteStrategy routeStrategy;

    public Map() {
        routeStrategy = null;
    }

    public String readSource() {
        Scanner input = new Scanner(System.in);
        System.out.print("Source: ");
        source = input.nextLine();
        return source;
    }

    public String readDestination() {
        Scanner input = new Scanner(System.in);
        System.out.print("Destination: ");
        destination = input.nextLine();
        return destination;
    }

    public int selectTransportation() {
        ArrayList<String> routeOptions = RouteFactory.getRouteOptions();
        for(String option : routeOptions) {
            System.out.println(option);
        }
        System.out.println("Select: ");
        Scanner input = new Scanner(System.in);
        int selection = input.nextInt();
        return selection;
    }

    public void findRoute() {
        source = readSource();
        destination = readDestination();
        int selection = selectTransportation();
        routeStrategy = RouteFactory.getRouteStrategy(selection);
        if (routeStrategy != null) {
            String route = routeStrategy.getRoute(source, destination);
            System.out.println(route);
        }
        else {
            System.out.println("Invalid transportation");
        }
    }

    static void main() {
        Map m = new Map();
        m.findRoute();
    }
}
