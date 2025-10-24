package model;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products;
    private int nextId;
    
    public Inventory() {
        products = new ArrayList<>();
        nextId = 1;
    }
    
    // Add product
    public void addProduct(String name, String category, int quantity, double price) {
        Product product = new Product(nextId++, name, category, quantity, price);
        products.add(product);
    }
    
    // Remove product by ID
    public boolean removeProduct(int id) {
        return products.removeIf(product -> product.getId() == id);
    }
    
    // Update product
    public boolean updateProduct(int id, String name, String category, int quantity, double price) {
        for (Product product : products) {
            if (product.getId() == id) {
                product.setName(name);
                product.setCategory(category);
                product.setQuantity(quantity);
                product.setPrice(price);
                return true;
            }
        }
        return false;
    }
    
    // Get all products
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
    
    // Search products by name
    public List<Product> searchProducts(String keyword) {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(product);
            }
        }
        return result;
    }
    
    // Get total inventory value
    public double getTotalInventoryValue() {
        double total = 0;
        for (Product product : products) {
            total += product.getTotalValue();
        }
        return total;
    }
    
    // Get total number of products
    public int getTotalProducts() {
        return products.size();
    }
}