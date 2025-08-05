package org.example;

import org.example.errorhandling.InvalidOperationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class VendingMachineImplTest {
    private VendingMachineImpl vendingMachine;

    @BeforeEach
    void setUp() {
        Map<String, Product> stock = new HashMap<>();
        stock.put("1", new Product("Coke", 150, 10));
        stock.put("2", new Product("Pepsi", 145, 10));
        stock.put("3", new Product("Water", 90, 10));
        CoinHandler coinHandler = new CoinHandler();

        vendingMachine = new VendingMachineImpl(stock, coinHandler);
    }

    @Test
    void givenValidCoin_whenInserted_thenCreditIncreases() {
        String validCoin = "0.2";

        float credit = vendingMachine.insertCoin(validCoin);

        assertEquals(0.2f, credit);
    }

    @Test
    void givenInvalidCoin_whenInserted_thenExceptionIsThrown() {
        String invalidCoin = "INVALID_COIN";

        InvalidOperationException exception =
                assertThrows(InvalidOperationException.class, () -> vendingMachine.insertCoin(invalidCoin));

        assertEquals("VM-1", exception.getErrorId());
    }

    @Test
    void givenEnoughCreditAndValidProduct_whenProductSelected_thenSelectionSucceeds() {
        vendingMachine.insertCoin("2.0");
        vendingMachine.insertCoin("2.0");

        Product selected = vendingMachine.selectProduct("1");

        assertEquals("Coke", selected.getName());
    }

    @Test
    void givenInsufficientCredit_whenProductSelected_thenExceptionIsThrown() {
        vendingMachine.insertCoin("0.2");

        InvalidOperationException exception =
                assertThrows(InvalidOperationException.class, () -> vendingMachine.selectProduct("1"));

        assertEquals("VM-4", exception.getErrorId());
    }

    @Test
    void givenInvalidProductCode_whenProductSelected_thenExceptionIsThrown() {
        vendingMachine.insertCoin("2.0");
        vendingMachine.insertCoin("2.0");

        InvalidOperationException exception =
                assertThrows(InvalidOperationException.class, () -> vendingMachine.selectProduct("INVALID_CODE"));
        assertEquals("VM-2", exception.getErrorId());
    }

    @Test
    void givenOutOfStockProduct_whenProductSelected_thenExceptionIsThrown() {
        Product outOfStockProduct = new Product("Sprite", 50, 0);
        vendingMachine.getStock().put("4", outOfStockProduct);

        vendingMachine.insertCoin("0.5");

        InvalidOperationException exception = assertThrows(InvalidOperationException.class, () -> vendingMachine.selectProduct("4"));
        assertEquals(exception.getErrorId(), "VM-3");
    }

    @Test
    void givenValidSelectionAndSufficientCredit_whenProductBought_thenChangeIsReturnedAndStockIsUpdated() {
        vendingMachine.insertCoin("2.0");
        vendingMachine.insertCoin("2.0");

        vendingMachine.selectProduct("1");
        Map<String, Integer> change = vendingMachine.buyProduct();

        Map<String, Integer> expectedChange = Map.of(
                "2.0", 1,
                "0.50", 1);
        assertEquals(expectedChange.entrySet(), change.entrySet());
        assertEquals(9, vendingMachine.getStock().get("1").getQuantity());
    }

    @Test
    void givenNoSelection_whenBuyProduct_thenExceptionIsThrown() {
        vendingMachine.insertCoin("0.2");

        InvalidOperationException exception = assertThrows(InvalidOperationException.class, () -> vendingMachine.buyProduct());
        assertEquals(exception.getErrorId(), "VM-5");
    }

    @Test
    void givenTransactionInProgressWithoutProductSelected_whenCancelled_thenFullChangeIsReturned() {
        vendingMachine.insertCoin("0.2");
        vendingMachine.insertCoin("0.5");
        vendingMachine.insertCoin("2.0");

        Map<String, Integer> change = vendingMachine.cancelTransaction();

        Map<String, Integer> expectedChange = Map.of(
                "2.0", 1,
                "0.50", 1,
                "0.20", 1);
        assertEquals(expectedChange.entrySet(), change.entrySet());
    }

    @Test
    void givenTransactionInProgressWithProductSelected_whenCancelled_thenFullChangeIsReturned() {
        vendingMachine.insertCoin("0.2");
        vendingMachine.insertCoin("0.5");
        vendingMachine.insertCoin("2.0");
        vendingMachine.selectProduct("1");

        Map<String, Integer> change = vendingMachine.cancelTransaction();

        Map<String, Integer> expectedChange = Map.of(
                "2.0", 1,
                "0.50", 1,
                "0.20", 1);
        assertEquals(expectedChange.entrySet(), change.entrySet());
    }

    @Test
    void givenNoTransactionInProgress_whenCancelled_thenExceptionIsThrown() {
        InvalidOperationException exception =
                assertThrows(InvalidOperationException.class, () -> vendingMachine.cancelTransaction());
        assertEquals(exception.getErrorId(), "VM-6");
    }

    @Test
    void givenNewStock_whenMachineReset_thenStockIsReplacedAndStateCleared() {
        Map<String, Product> newStock = new HashMap<>();
        Product newProduct = new Product("Sprite", 200, 3);
        newStock.put("1", newProduct);

        vendingMachine.resetMachine(newStock);

        assertEquals(1, vendingMachine.getStock().size());
        assertEquals(newProduct, vendingMachine.getStock().get("1"));

    }
}