package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

public static void main(String[] args) {

ProductDAO dao = new ProductDAO();

dao.insertProduct(new Product("Laptop",75000,10,"Gaming Laptop"));
dao.insertProduct(new Product("Mouse",1200,50,"Wireless Mouse"));
dao.insertProduct(new Product("Keyboard",2500,20,"Mechanical Keyboard"));

dao.sortByPrice();

dao.countProducts();

}
}