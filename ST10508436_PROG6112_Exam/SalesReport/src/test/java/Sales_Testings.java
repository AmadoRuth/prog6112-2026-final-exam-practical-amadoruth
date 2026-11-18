/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.salesreport.Product;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author emeris
 */
public class Sales_Testings {
    
    @Test
    public void GetTotalProductSales_WithValidData_ReturnsCorrectVale() {
        
        Product sale = new Product();
        
        int[][] sales = {{25, 18, 20},
                            {15, 10, 12},
                            {18,15,20}};
        
        int expected = 153;
        
        int actual = sale.GetTotalProductSold();
        
        assertEquals(expected, actual);
    }
    
    @Test
    public void GetAverageSales_WithValidData_ReturnsCorrectVale() {

        Product sale = new Product();
        
        int[][] sales = {{25, 18, 20},
                            {15, 10, 12},
                            {18,15,20}};
        
        double expected = 153;
        
        double actual = sale.GetAverageProductSold();
        
        assertEquals(expected, actual);
    }
}
