/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventorymanagement;

/**
 *
 * @author lab_services_student
 */

public class InventorySold extends StockLevel {
    private int quantitySold;
    private double sellingPricePerItem;

    // Constructor
    public InventorySold(int drinks, int nonPerishables, int fruits, int frozen,
                         int quantitySold, double sellingPricePerItem) {
        super(drinks, nonPerishables, fruits, frozen);
        this.quantitySold = quantitySold;
        this.sellingPricePerItem = sellingPricePerItem;
    }

    // Getter
    public int getQuantitySold() {
        return quantitySold;
    }

    public double getSellingPricePerItem() {
        return sellingPricePerItem;
    }

    // Implementation of abstract methods
    @Override
    public double calculateStockValue() {
        return (numberOfDrinks + numberOfNonPerishableFood +
                numberOfFreshFruits + numberOfFrozenGoods) * sellingPricePerItem;
    }

    @Override
    public void displayReport() {
        System.out.println("===== Inventory Sold Report =====");
        System.out.println("Drinks Sold: " + quantitySold);
        System.out.println("Revenue: R" + (quantitySold * sellingPricePerItem));
    }
}
