// Module 6 — Home Practice Q3: Transportation Dispatch System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO13
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        RoutePlanner routePlanner = new RoutePlanner();
        DispatchService service = new DispatchService(routePlanner);

        TransportPartner bikeRider = new BikeRider();
        TransportPartner miniTruck = new MiniTruckDriver();
        TransportPartner cargoVan = new CargoVanDriver();

        service.processDispatch(bikeRider, "MG Road");
        System.out.println();
        service.processDispatch(miniTruck, "Airport");
        System.out.println();
        service.processDispatch(cargoVan, "Electronic City");
    }
}

interface TransportPartner {
    void transport(String destination);
}

class BikeRider implements TransportPartner {
    @Override
    public void transport(String destination) {
        System.out.println("Bike Rider dispatched to: " + destination);
    }
}

class MiniTruckDriver implements TransportPartner {
    @Override
    public void transport(String destination) {
        System.out.println("Mini Truck dispatched to: " + destination);
    }
}

class CargoVanDriver implements TransportPartner {
    @Override
    public void transport(String destination) {
        System.out.println("Cargo Van dispatched to: " + destination);
    }
}

class RoutePlanner {
    public String generateRoute(String destination) {
        return "Route planned for destination: " + destination;
    }
}

class DispatchService {
    private RoutePlanner routePlanner;

    public DispatchService(RoutePlanner routePlanner) {
        this.routePlanner = routePlanner;
    }

    public void processDispatch(TransportPartner partner, String destination) {
        String route = routePlanner.generateRoute(destination);
        System.out.println(route);
        partner.transport(destination);
    }
}
