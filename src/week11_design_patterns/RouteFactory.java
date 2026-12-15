package week11_design_patterns;

import java.util.ArrayList;

public class RouteFactory {

    public static RouteStrategy getRouteStrategy(int id) {
        RouteStrategy route = null;
        switch (id) {
            case 1:
                route = new BusRoute();
                break;
            case 2:
                route = new CarRoute();
                break;
            case 3:
                route = new WalkRoute();
                break;
            default:
                route = null;
        }
        return route;
    }

    public static ArrayList<String> getRouteOptions() {
        ArrayList<String> routeOptions = new ArrayList<>();
        routeOptions.add("1. By Bus");
        routeOptions.add("2. By Car");
        routeOptions.add("3. Walking");
        return routeOptions;
    }
}
