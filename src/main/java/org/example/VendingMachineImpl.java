package org.example;

import org.example.errorhandling.VendingMachineExceptions;

import java.util.*;

public class VendingMachineImpl implements VendingMachine{
    CoinHandler coinHandler;
    private Map<String, Product> stock;
    private Product selectedProduct;
    private int currentCredit = 0;

    public VendingMachineImpl(Map<String, Product> initialStock, CoinHandler coinHandler){
        this.coinHandler = coinHandler;
        this.stock = initialStock;
    }

    public float insertCoin(String coin) {
        try{
            if (!coinHandler.getSupportedCoins().containsKey(coin)) {
                throw VendingMachineExceptions.unsupportedCoin();
            }
            currentCredit += coinHandler.getSupportedCoins().get(coin);
            return currentCredit / 100.0f;
        }
        catch (Exception e){
            throw VendingMachineExceptions.unsupportedCoin();
        }
    }

    public Product selectProduct(String productCode){
        if (!stock.containsKey(productCode)) {
            throw VendingMachineExceptions.invalidProduct();
        }

        selectedProduct = stock.get(productCode);
        if (selectedProduct.getQuantity() == 0) {
            throw VendingMachineExceptions.outOfStock();
        }

        if (currentCredit < selectedProduct.getPrice()) {
            throw VendingMachineExceptions.insufficientCredit();
        }

        return selectedProduct;
    }

    public Map<String, Integer> buyProduct(){
        if (selectedProduct == null){
            throw VendingMachineExceptions.noProductSelected();
        }
        int change = currentCredit - selectedProduct.getPrice();
        selectedProduct.setQuantity(selectedProduct.getQuantity() - 1);

        currentCredit = 0;
        selectedProduct = null;
        return coinHandler.calculateChange(change);
    }

    public Map<String, Integer> cancelTransaction(){
        if (currentCredit == 0){
            throw VendingMachineExceptions.noTransactionInProgress();
        }
        int change = currentCredit;
        currentCredit = 0;
        selectedProduct = null;

        return coinHandler.calculateChange(change);
    }

    public void resetMachine(Map<String, Product> restock){
        currentCredit = 0;
        selectedProduct = null;
        stock = restock;
    }

    public Map<String, Product> getStock(){
        return stock;
    }
}
