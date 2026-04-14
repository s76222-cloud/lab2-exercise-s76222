/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.lab.controller;

import com.lab.dao.ProductDAO;
import com.lab.model.Product;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class InsertProductServlet extends HttpServlet {

    // 2. DECLARE DAO
    private ProductDAO productDAO;

    // 3. INIT METHOD UNTUK SETUP DAO
    @Override
    public void init() {
        productDAO = new ProductDAO();
    }

    // 4. KITA CUMA GUNA doPost SEBAB FORM KITA GUNA method="POST"
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Tangkap data dari form add_product.html
        String name = request.getParameter("name");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Masukkan data dalam object Product
        Product newProduct = new Product(name, category, price, quantity);
        
        // Hantar ke Database guna DAO (No JDBC code kat sini!)
        productDAO.insertProduct(newProduct);
        
        // Lepas siap insert, hantar user pergi tengok list product
        response.sendRedirect("ViewProductServlet");
    }
}