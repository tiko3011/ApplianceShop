package Product;

import Functionalities.Add;
import Functionalities.Find;
import Functionalities.Sort;
import Users.Client;
import Users.Employee;

import java.math.BigDecimal;
import java.util.*;

public class Shop implements Add, Sort, Find {

    private Set<Client> clients = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();
    private Set<Order> orders = new HashSet<>();
    private Set<Appliance> appliances = new HashSet<>();
    private Set<Manufacturer> manufacturers = new HashSet<>();

    Comparator<Order> orderComparator = (
            Comparator.comparing(o -> o.getAppliances().values().stream()
                    .reduce(BigDecimal.ZERO, BigDecimal::add))
    );

    // Add interface
    @Override
    public void addClient(Client client) {
        clients.add(client);
    }
    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    @Override
    public void addAppliance(Appliance appliance) {
        appliances.add(appliance);
    }
    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }
    @Override
    public void addManufacturer(Manufacturer manufacturer) {
        manufacturers.add(manufacturer);
    }

    // Find interface (Stream API)
    @Override
    public Manufacturer findManufacturerById(long id) {
        return manufacturers.stream()
                .filter(manufacturer -> manufacturer.getId() == id)
                .findFirst().orElseThrow(() -> new RuntimeException("Manufacturer with id=" + id + " was not found"));
    }

    @Override
    public Manufacturer findManufacturerByName(String name) {
        return manufacturers.stream()
                .filter(manufacturer -> Objects.equals(manufacturer.getName(), name))
                .findFirst().orElseThrow(() -> new RuntimeException("Manufacturer with name=" + name + " was not found"));
    }

    @Override
    public List<Order> findOrderByEmployee(Employee employee) {
        return orders.stream()
                .filter(order -> Objects.equals(order.getEmployee(), employee))
                .toList();
    }

    @Override
    public Order findCheapestOrder() {
        return orders.stream()
                .sorted(orderComparator)
                .toList()
                .getFirst();
    }

    @Override
    public Order findMostExpensiveOrder() {
        Comparator<Order> comparator = (
                Comparator.comparing(o -> o.getAppliances().values().stream()
                        .reduce(BigDecimal.ZERO, BigDecimal::add))
        );

        return orders.stream()
                .sorted(comparator.reversed())
                .toList()
                .getFirst();
    }

    // Sort interface (Stream API)
    @Override
    public List<Appliance> sortAppliancesByCategory() {
        return appliances.stream()
                .sorted(Comparator.comparing(Appliance::getCategory))
                .toList();
    }

    @Override
    public List<Manufacturer> sortManufacturersByName() {
        return manufacturers.stream()
                .sorted(Comparator.comparing(Manufacturer::getName, Comparator.nullsLast(Comparator.naturalOrder())))
                .toList();
    }

    @Override
    public List<Order> sortOrderByClientId() {
        return orders.stream()
                .sorted(Comparator.comparing(order -> order.getClient().getId()))
                .toList();
    }

    @Override
    public List<Order> sortOrderByAmount() {
        return orders.stream()
                .sorted(orderComparator)
                .toList();
    }
}
