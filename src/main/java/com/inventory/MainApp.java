package com.inventory;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert
        dao.addProduct(new Product("Laptop","Gaming Laptop",75000,10));
        dao.addProduct(new Product("Phone","Android Phone",20000,20));

        // Read
        Product p = dao.getProduct(1);
        if(p != null) {
            System.out.println("Product Name: " + p.getName());
        }

        // Update
        dao.updateProduct(1,70000,8);

        // Delete
        dao.deleteProduct(2);

        System.out.println("CRUD Operations Completed");

    }

}