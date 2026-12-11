package com.mycompany.igardenservice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GardenServiceTest {

    @Test
    public void GetTotalCustomers_ReturnsCorrectValue() {
        GardenService gs = new GardenService();
        // 90+15+50+25+55+91 = 326
        assertEquals(326, gs.GetTotalCustomers());
    }

    @Test
    public void GetMostCustomersByMonth_ReturnsCorrectValue() {
        GardenService gs = new GardenService();
        assertEquals("JUNE", gs.GetMostCustomersByMonth());
    }
}