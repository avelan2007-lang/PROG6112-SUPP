package com.mycompany.igardenservice;

public class PrintGardenService {
    
    public void printReport(IGardenService service) {
        System.out.println("GARDEN SERVICE REPORT - 2026");
        System.out.println("****************************");
        System.out.println("TOTAL CUSTOMERS: " + service.GetTotalCustomers());
        System.out.println("AVERAGE CUSTOMERS: " + (int)service.GetAverageCustomers());
        System.out.println("MOST CUSTOMERS BY MONTH: " + service.GetMostCustomersByMonth());
    }

    public static void main(String[] args) {
        GardenService gs = new GardenService();
        PrintGardenService printer = new PrintGardenService();
        printer.printReport(gs);
    }
}