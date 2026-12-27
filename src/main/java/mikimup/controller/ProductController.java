/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mikimup.controller;

import mikimup.database.Database;
import mikimup.model.Product;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import java.util.Collections;
import mikimup.api.ProductApiClient;

/**
 *
 * @author USER
 */
public class ProductController {

    private final ProductApiClient apiClient;

    public ProductController() {
        this.apiClient = new ProductApiClient();
    }

    public List<Product> getAllProducts() {
        try {
            return apiClient.getAllProducts();
        } catch (Exception e) {
            System.out.println("Error ambil produk dari API: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
