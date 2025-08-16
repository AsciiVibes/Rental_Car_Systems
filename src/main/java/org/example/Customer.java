package org.example;

public class Customer {


    // attributes
    private String customerId;

    private String customerName;
    private String Name;


    // constructor

    public Customer( String customerId,  String customerName) {

        this.customerId = customerId;
        this.customerName = customerName;
    }
         // getter method


    public String getCustomerId() {
        return customerId;
    }



    public String getCustomerName() {
        return customerName;
    }

    public String getName() {
        
        return Name;
    }
}
