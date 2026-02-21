package Functionalities;

import Product.Manufacturer;
import Product.Order;
import Users.Employee;

import java.util.List;

public interface Find {
    Manufacturer findManufacturerById(long id);
    Manufacturer findManufacturerByName(String name);
    List<Order> findOrderByEmployee(Employee employee);
    Order findCheapestOrder();
    Order findMostExpensiveOrder();
}
