/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.product_app;

/**
 *
 * @author emeris
 */
// imports 
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Product_App implements ActionListener {

    // ================= INSTANCE VARIABLES =================
    JComboBox<String> productComboBox;
    
    JTextField customerNameField;
    JTextField priceField;
    
    JButton processButton;
    
    JMenuItem exit;
    JMenuItem process;
    JMenuItem clear;
    
    ProductCalculations product = new ProductCalculations();
    
    public static void main(String[] args) {
       
        // ======================== Create the window
        JFrame frame = new JFrame();
        frame.setTitle("Product App");
        frame.setSize(380, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FlowLayout layout = new FlowLayout(FlowLayout.LEFT);
        frame.setLayout(layout);

        // ============== CREATE THE MENU
        JMenuBar menuBar = new JMenuBar();

        JMenu File = new JMenu("File");
        JMenu Edit = new JMenu("Edit");

        JMenuItem exit = new JMenuItem("Exit");
        JMenuItem process = new JMenuItem("Process");
        JMenuItem clear = new JMenuItem("Clear");

        File.add(exit);
        Edit.add(process);
        Edit.add(clear);
        
        menuBar.add(File);
        menuBar.add(Edit);

        frame.setJMenuBar(menuBar);

        // Create listener object
        Product_App listenerObject = new Product_App();
        
        // ========= CREATE COMPONENTS
        JLabel customerNameLabel = new JLabel("Customer Name: ");
        JTextField customerNameField = new JTextField(30);
        
        JLabel productComboBoxLabel = new JLabel("Select Product: ");
        JComboBox<String> productComboBox = new JComboBox<>();
        
        productComboBox.addItem("Cozy Nights Monarch");
        productComboBox.addItem("Restonic Barbados");
        productComboBox.addItem("Sealy Phuket");
        
        JLabel priceLabel = new JLabel("Enter Price: ");
        JTextField priceField = new JTextField(30);
        
        listenerObject.processButton = new JButton("Process");
        
        listenerObject.exit = exit;
        listenerObject.process = process;
        listenerObject.clear = clear;
        
        exit.addActionListener(listenerObject);
        process.addActionListener(listenerObject);
        clear.addActionListener(listenerObject);
        
        // ========== ADD CREATED COMPONENTS TO FRAME
        
        frame.add(customerNameLabel);
        frame.add(customerNameField);
        
        frame.add(productComboBoxLabel);
        frame.add(productComboBox);
        
        frame.add(priceLabel);
        frame.add(priceField);

        frame.add(listenerObject.processButton);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == exit) {
            // Q.2.3: Close the application
            System.exit(0);

        } else if (source == process) {
            // Q.2.4 & Q.2.7: Validate and display the report
            processReport();

        } else if (source == clear) {
            // Q.2.6: Reset all fields to default state
            customerNameField.setText("");
            priceField.setText("");
            
            productComboBox.setSelectedIndex(0);

        }
    }

    public void processReport() {
        // 1. Get input values as Strings from the GUI components
        String selectedProduct = (String) productComboBox.getSelectedItem();
        String customerName = customerNameField.getText().trim();
        String Price = priceField.getText().trim();
        //String commissionPercentage = commissionPercentageField.getText().trim();

        if (customerName.isEmpty() || Price.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Invalid input. Ensure all fields are filled and numbers are greater than 0.");
            return;
        }
        
        ProductCalculations products = new ProductCalculations();

        
        double calculatedCommission = product.GetCommission(Price);
        
        // 4. Display the report in the read-only text area
        String reportText = "Customer Name: " + customerName + "\n"
                          + "Product: " + selectedProduct + "\n"
                          + "VAT: R " + Double.parseDouble(Price) + "\n"
                          + "COMMISSION: " + Double.parseDouble(Price) + "%\n"
                          + "Total: R " + calculatedCommission;

    }

    public void writeReportToFile(String reportText) {
        Path path = Paths.get("data.txt");

        try {
            BufferedWriter writerObj = Files.newBufferedWriter(
                path,
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

            writerObj.write("DATA LOG");
            writerObj.newLine();
            writerObj.write("************************************");
            writerObj.newLine();
            writerObj.write(reportText);
            writerObj.newLine();
            writerObj.write("************************************");
            writerObj.newLine();

            writerObj.flush();
            writerObj.close();

            JOptionPane.showMessageDialog(null, "Report saved to report.txt");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}

