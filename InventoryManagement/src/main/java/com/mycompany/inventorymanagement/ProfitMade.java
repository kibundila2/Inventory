/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventorymanagement;

/**
 *
 * @author lab_services_student
 */

public class ProfitMade extends StockLevel {
    private double costPricePerItem;
    private double sellingPricePerItem;
    private int quantitySold;

    public ProfitMade(int drinks, int nonPerishables, int fruits, int frozen, 
                      double costPricePerItem, double sellingPricePerItem, int quantitySold) {
        super(drinks, nonPerishables, fruits, frozen);
        this.costPricePerItem = costPricePerItem;
        this.sellingPricePerItem = sellingPricePerItem;
        this.quantitySold = quantitySold;
    }

    // Getters (encapsulation)
    public double getCostPricePerItem() {
        return costPricePerItem;
    }

    public double getSellingPricePerItem() {
        return sellingPricePerItem;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    // Abstract method implementation
    @Override
    public double calculateStockValue() {
        // Value of unsold stock at cost price
        return (numberOfDrinks + numberOfNonPerishableFood + numberOfFreshFruits + numberOfFrozenGoods) * costPricePerItem;
    }

    @Override
    public void displayReport() {
        double revenue = sellingPricePerItem * quantitySold;
        double cost = costPricePerItem * quantitySold;
        double profit = revenue - cost;

        System.out.println("===== Profit Report =====");
        System.out.println("Items Sold: " + quantitySold);
        System.out.println("Revenue: R" + revenue);
        System.out.println("Cost: R" + cost);
        System.out.println("Total Profit: R" + profit);
    }
}

