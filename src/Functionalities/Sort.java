package Functionalities;

import Product.Appliance;
import Product.Manufacturer;
import Product.Order;

import java.util.List;

public interface Sort {
    List<Appliance> sortAppliancesByCategory();
    List<Manufacturer> sortManufacturersByName();
    List<Order> sortOrderByClientId();
    List<Order> sortOrderByAmount();
}
