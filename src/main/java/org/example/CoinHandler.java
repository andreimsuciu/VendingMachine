package org.example;

import java.util.*;

public class CoinHandler {
    private final SortedMap<String, Integer> supportedCoins;

    public CoinHandler() {
        supportedCoins = new TreeMap<>(Comparator.comparing(Float::parseFloat, Comparator.reverseOrder()));
        supportedCoins.put("0.05", 5);
        supportedCoins.put("0.10", 10);
        supportedCoins.put("0.20", 20);
        supportedCoins.put("0.50", 50);
        supportedCoins.put("1.0", 100);
        supportedCoins.put("2.0", 200);
    }

    public Map<String, Integer> getSupportedCoins() {
        return supportedCoins;
    }

    public Map<String, Integer> calculateChange(int change) {
        Map<String, Integer> coinMap = new HashMap<>();

        for (String coinType : supportedCoins.keySet()) {
            int coinValue = supportedCoins.get(coinType);
            if (change >= coinValue) {
                int coinNumber = change / coinValue;
                coinMap.put(coinType, coinNumber);
                change = change - coinValue * coinNumber;
            }
        }
        return coinMap;
    }
}
