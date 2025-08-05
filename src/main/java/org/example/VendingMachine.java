package org.example;

import org.example.errorhandling.InvalidOperationException;

import java.util.Map;

public interface VendingMachine {
    /**
     * Insert a supported coin
     * @param coin supported coin
     * @return the current credit for this session
     * @throws InvalidOperationException if unsupported coin is inserted
     */
    float insertCoin(String coin) throws InvalidOperationException;

    /**
     * Select a product
     * @param productCode the vending machine code representing a product
     * @return selected product
     * @throws InvalidOperationException if product doesn't exist, stock is insufficient or credit is insufficient
     */
    Product selectProduct(String productCode) throws InvalidOperationException;

    /**
     * Perform transaction by adjusting stock and returning the change
     * @return change as a map of how many coins of each type the machine returns.
     * @throws InvalidOperationException if no product selected
     */
    Map<String, Integer> buyProduct();

    /**
     * Cancel transaction and return the change
     * @return change as a map of how many coins of each type the machine returns.
     * @throws InvalidOperationException if no product selected
     */
    Map<String, Integer> cancelTransaction();


    /**
     * Resets the machine with a new stock
     * @param restock new stock map
     */
    void resetMachine(Map<String, Product> restock);

    /**
     * Gets current stock
     */
    Map<String, Product> getStock();
}
