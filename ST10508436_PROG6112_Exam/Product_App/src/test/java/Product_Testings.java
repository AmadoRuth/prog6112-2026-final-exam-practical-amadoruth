/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.product_app.ProductCalculations;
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
public class Product_Testings {
    
    @Test
    public void GetVAT_WithValidData_ReturnsCorrectVale() {
        
        ProductCalculations product = new ProductCalculations();
        
        double expected = 525;
        
        double actual = product.GetVat();
        
        assertEquals(expected, actual,  0.01);
    }
    
    @Test
    public void GetTotal_WithValidData_ReturnsCorrectVale() {
        
        ProductCalculations product = new ProductCalculations();
        
        double expected = 525;
        
        double actual = product.GetTotal();
        
        assertEquals(expected, actual,  0.01);
        
    }
        
}
