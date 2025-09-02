/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventorymanagement;

/**
 *
 * @author lab_services_student
 */
public abstract class StockLevel {

    protected int numberOfDrinks;
    protected int numberOfNonPerishableFood;
    protected int numberOfFreshFruits;
    protected int numberOfFrozenGoods;

    // Constructor
    public StockLevel(int numberOfDrinks, int numberOfNonPerishableFood, int numberOfFreshFruits, int numberOfFrozenGoods) {
        this.numberOfDrinks = numberOfDrinks;
        this.numberOfNonPerishableFood = numberOfNonPerishableFood;
        this.numberOfFreshFruits = numberOfFreshFruits;
        this.numberOfFrozenGoods = numberOfFrozenGoods;
    }

    // Getters (Encapsulation)
    public int getNumberOfDrinks() {
        return numberOfDrinks;
    }

    public int getNumberOfNonPerishableFood() {
        return numberOfNonPerishableFood;
    }

    public int getNumberOfFreshFruits() {
        return numberOfFreshFruits;
    }

    public int getNumberOfFrozenGoods() {
        return numberOfFrozenGoods;
    }

    // Abstract methods 
    public abstract double calculateStockValue();  
    public abstract void displayReport();          
}
