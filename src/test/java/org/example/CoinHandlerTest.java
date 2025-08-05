package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CoinHandlerTest {

    private CoinHandler coinHandler;

    @BeforeEach
    void setUp() {
        coinHandler = new CoinHandler();
    }

    @Test
    void givenCoinHandler_whenGetSupportedCoins_thenReturnCorrectCoinMapInDescendingOrder() {
        Map<String, Integer> expected = new LinkedHashMap<>();
        expected.put("2.0", 200);
        expected.put("1.0", 100);
        expected.put("0.50", 50);
        expected.put("0.20", 20);
        expected.put("0.10", 10);
        expected.put("0.05", 5);

        Iterator<String> actualIterator = coinHandler.getSupportedCoins().keySet().iterator();
        Iterator<String> expectedIterator = expected.keySet().iterator();

        while (actualIterator.hasNext() && expectedIterator.hasNext()) {
            String actualKey = actualIterator.next();
            String expectedKey = expectedIterator.next();
            assertEquals(expectedKey, actualKey);
            assertEquals(expected.get(expectedKey), coinHandler.getSupportedCoins().get(actualKey));
        }

        assertFalse(actualIterator.hasNext());
        assertFalse(expectedIterator.hasNext());
    }

    @Test
    void givenZeroChange_whenCalculateChange_thenReturnEmptyMap() {
        Map<String, Integer> change = coinHandler.calculateChange(0);

        assertTrue(change.isEmpty());
    }

    @Test
    void givenExactCoinValue_whenCalculateChange_thenReturnCorrespondingCoin() {
        Map<String, Integer> change = coinHandler.calculateChange(100);

        assertEquals(1, change.size());
        assertEquals(1, change.get("1.0"));
    }

    @Test
    void givenChangeNeedingMultipleCoinTypes_whenCalculateChange_thenReturnOptimalCoins() {

        Map<String, Integer> change = coinHandler.calculateChange(385);

        assertEquals(6, change.size());
        assertEquals(1, change.get("2.0"));
        assertEquals(1, change.get("1.0"));
        assertEquals(1, change.get("0.50"));
        assertEquals(1, change.get("0.20"));
        assertEquals(1, change.get("0.10"));
        assertEquals(1, change.get("0.05"));
    }

    @Test
    void givenLargeAmount_whenCalculateChange_thenReturnMultipleCoins() {
        Map<String, Integer> change = coinHandler.calculateChange(795);

        assertEquals(5, change.size());
        assertEquals(3, change.get("2.0"));
        assertEquals(1, change.get("1.0"));
        assertEquals(1, change.get("0.50"));
        assertEquals(2, change.get("0.20"));
        assertEquals(1, change.get("0.05"));
    }
}