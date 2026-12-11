package com.mycompany.icalculation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculationTest {
    
    @Test
    public void GetDiscount_WithValidDate_ReturnsCorrectValue() {
        Calculation c = new Calculation(1000.0);
        // 5% of 1000 is 50
        assertEquals(50.0, c.GetDiscount(), 0.01);
    }

    @Test
    public void GetTotal_WithValidDate_ReturnsCorrectValue() {
        Calculation c = new Calculation(1000.0);
        // (1000 - 50) + 150 = 1100
        assertEquals(1100.0, c.GetTotal(), 0.01);
    }
} 