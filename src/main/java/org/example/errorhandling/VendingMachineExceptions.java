package org.example.errorhandling;

public final class VendingMachineExceptions {
    private VendingMachineExceptions() {
    }

    public static InvalidOperationException unsupportedCoin() {
        return new InvalidOperationException("The inserted coin is not supported.", "VM-1");
    }

    public static InvalidOperationException invalidProduct() {
        return new InvalidOperationException("The selected product does not exist.", "VM-2");
    }

    public static InvalidOperationException outOfStock() {
        return new InvalidOperationException("The selected product is out of stock.", "VM-3");
    }

    public static InvalidOperationException insufficientCredit() {
        return new InvalidOperationException("Current credit is insufficient for this product.", "VM-4");
    }

    public static InvalidOperationException noProductSelected() {
        return new InvalidOperationException("No product selected.", "VM-5");
    }

    public static InvalidOperationException noTransactionInProgress() {
        return new InvalidOperationException("No transaction in progress.", "VM-6");
    }
}
