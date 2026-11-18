/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.salesreport;

/**
 *
 * @author emeris
 */
public class PrintProduct extends Product {
    
    int productSales;
    double averageSales;
    String popularProduct;
    
    public PrintProduct (int productSales, double averageSales, String popularProduct){
        this.productSales = productSales;
        this.averageSales = averageSales;
        this.popularProduct = popularProduct;
        
        System.out.println("PRODUCT SALES REPORT - 2026");
        System.out.println("------------------------------------------------------");
        System.out.println("Total product sales: " + productSales);
        System.out.println("Average product sales: " + averageSales);
        System.out.println("Most Popular product: " + popularProduct);
        System.out.println("------------------------------------------------------");
    }
}
