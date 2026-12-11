package com.mycompany.igardenservice;

public class GardenService implements IGardenService {
    
    // 2D Array holding the data from the table in the exam paper
    private String[][] data = {
        {"JANUARY", "90"},
        {"FEBRUARY", "15"},
        {"MARCH", "50"},
        {"APRIL", "25"},
        {"MAY", "55"},
        {"JUNE", "91"}
    };

    @Override
    public int GetTotalCustomers() {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += Integer.parseInt(data[i][1]);
        }
        return total;
    }

    @Override
    public double GetAverageCustomers() {
        return GetTotalCustomers() / data.length; 
    }

    @Override
    public String GetMostCustomersByMonth() {
        int max = -1;
        String maxMonth = "";
        
        for (int i = 0; i < data.length; i++) {
            int currentCustomers = Integer.parseInt(data[i][1]);
            if (currentCustomers > max) {
                max = currentCustomers;
                maxMonth = data[i][0];
            }
        }
        return maxMonth;
    }
}
