/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.salesreport;

import java.util.Scanner;

/**
 *
 * @author emeris
 */
public class SalesReport {

    public static void main(String[] args) {
       Scanner myK = new Scanner(System.in);
       
        PrintProduct sale = new PrintProduct(1, 2, "");
        Product products = new Product();
       
        
       System.out.println("Enter number of sales for month 1 for Cozy Nights Monarch mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("Enter number of sales for month 2 for Cozy Nights Monarch mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("Enter number of sales for month 3 for Cozy Nights Monarch mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("\nEnter number of sales for month 1 for Restonic Barbados mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("Enter number of sales for month 2 for Restonic Barbados mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("Enter number of sales for month 3 for Restonic Barbados mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("\nEnter number of sales for month 1 for Sealy Phuket mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("Enter number of sales for month 2 for Sealy Phuket mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       System.out.println("Enter number of sales for month 3 for Sealy Phuket mattress: ");
       sale.productSales = myK.nextInt();
       myK.nextLine();
       
       products.GetTotalProductSold();
       products.GetAverageProductSold();
       products.GetMostPopularProduct();
       
       //sale.PrintProduct();
      
       
    }
}
