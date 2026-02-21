import Product.*;
import Types.Category;
import Types.PowerType;
import Users.Client;
import Users.Employee;

import java.math.BigDecimal;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Shop shop = new Shop();

        Manufacturer samsung = new Manufacturer(1, "Samsung");
        Manufacturer lg = new Manufacturer(2, "LG");
        Manufacturer sony = new Manufacturer(3, "Sony");

        shop.addManufacturer(samsung);
        shop.addManufacturer(lg);
        shop.addManufacturer(sony);

        Appliance fridge = new Appliance(1L, "Fridge", Category.BIG, "FR-100", samsung, PowerType.AC220, "cooling", "Big fridge", 800);
        Appliance washer = new Appliance(2L, "Washer", Category.BIG, "WS-200", lg, PowerType.AC220, "washing", "Front washer", 600);
        Appliance tv = new Appliance(3L, "TV", Category.SMALL, "TV-300", sony, PowerType.AC110, "display", "Smart TV", 200);
        Appliance radio = new Appliance(4L, "Radio", Category.SMALL, "RD-400", samsung, PowerType.ACCUMULATOR, "sound", "Portable", 50);

        shop.addAppliance(fridge);
        shop.addAppliance(washer);
        shop.addAppliance(tv);
        shop.addAppliance(radio);

        Client alice = new Client(1, "Alice", "alice@mail.com", "pass1", "CARD-001");
        Client bob = new Client(2, "Bob", "bob@mail.com", "pass2", "CARD-002");
        Employee john = new Employee(1, "John", "john@shop.com", "pass3", "Electronics");

        shop.addClient(alice);
        shop.addClient(bob);
        shop.addEmployee(john);

        Order order1 = new Order(1, alice, john, Map.of(tv, new BigDecimal("100.00"), radio, new BigDecimal("50.00")));
        Order order2 = new Order(2, bob, null, Map.of(fridge, new BigDecimal("900.00"), washer, new BigDecimal("650.00")));

        shop.addOrder(order1);
        shop.addOrder(order2);

        System.out.println(shop.findManufacturerByName("Samsung"));
        System.out.println(shop.findOrderByEmployee(john));
        System.out.println(shop.findCheapestOrder());
        System.out.println(shop.findMostExpensiveOrder());
        System.out.println(shop.sortManufacturersByName());
        System.out.println(shop.sortOrderByAmount());
    }
}