/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.salesreport;

/**
 *
 * @author emeris
 */
public class Product implements IProduct {

    private int[][] sales = {{25, 18, 20},
                            {15, 10, 12},
                            {18,15,20}};
    
    @Override
    public int GetTotalProductSold() {
    
        int total = 0;

        for(int row = 0; row < sales.length; row++) {

            for(int col = 0; col < sales[row].length; col++) {

                total = total + sales[row][col];

            }
        }

        return total;
    }

    @Override
    public double GetAverageProductSold() {
    int total = GetTotalProductSold();

        int count = 0;

        for(int row = 0; row < sales.length; row++) {

            for(int col = 0; col < sales[row].length; col++) {

                count++;
            }
        }

        return (double) total / count;    }

    @Override
    public String GetMostPopularProduct() {
    String popular = null;
    int popProduct = sales[0][0];
    
    for(int row = 0; row < sales.length; row++) {

            for(int col = 0; col < sales[row].length; col++) {

                if(sales[row][col] > popProduct) {

                    popProduct = Integer.parseInt(popular);
                }
            }
        }
        //String popProduct = total;
    return popular;
    }
    
}
