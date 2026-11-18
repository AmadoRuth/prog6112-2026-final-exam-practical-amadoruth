/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.product_app;

/**
 *
 * @author emeris
 */
public class ProductCalculations implements IProductCalculations {

    @Override
    public double GetVat() {
        double sales = 0;
        double vat = 0.15;
        
        double total = sales * vat;
        
        return total;
    }

    @Override
    public double GetCommission() {
    double price = 0;
    double commission = 0.05;
    
    return price * (commission / 100.0);
    }

    @Override
    public double GetTotal() {
    double total = GetVat() + GetCommission();

   return total;
    }

    double GetCommission(String Price) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
