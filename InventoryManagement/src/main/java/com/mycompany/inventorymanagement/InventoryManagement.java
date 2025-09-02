/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventorymanagement;

/**
 *
 * @author lab_services_student
 */
import java.util.ArrayList;
public class InventoryManagement {

   

    private ArrayList<StockLevel> inventoryList;

    // Constructor
    public InventoryManagement() {
        inventoryList = new ArrayList<>();
    }

    // Add new item
    public void addItem(StockLevel item) {
        inventoryList.add(item);
        System.out.println("Item successfully added to inventory.");
    }

    // Show all items (loop through ArrayList)
    public void generateWeeklyReport() {
        System.out.println("\n===== Weekly Inventory Report =====");
        for (StockLevel item : inventoryList) {
            item.displayReport();  // Calls child class implementation
            System.out.println("---------------------------------");
        }
    }

    // Simple search by index
    public StockLevel getItem(int index) {
        if (index >= 0 && index < inventoryList.size()) {
            return inventoryList.get(index);
        }
        return null;
    }

    // ============================
    // Add this main method
    // ============================
    public static void main(String[] args) {
        InventoryManagement inventory = new InventoryManagement();

        // Create a ProfitMade object
        ProfitMade profitItem = new ProfitMade(
            10, 20, 15, 5,   // drinks, non-perishable, fruits, frozen
            50.0, 75.0, 10   // cost price, selling price, quantity sold
        );

        // Add to inventory
        inventory.addItem(profitItem);

        // Generate weekly report
        inventory.generateWeeklyReport();
    }
}


    

