package Functionalities;

import Product.Appliance;
import Product.Manufacturer;
import Product.Order;
import Users.Client;
import Users.Employee;

public interface Add {
    void addClient(Client client);
    void addEmployee(Employee employee);
    void addAppliance(Appliance appliance);
    void addOrder(Order order);
    void addManufacturer(Manufacturer manufacturer);
}
