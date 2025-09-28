package com.emiyaconsulting.productapplication;

public class Software extends Product {
    private String vendor;

    public Software() {
        super();
        this.vendor = "";
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    @Override
    public String toString() {
        return "Software{" +
                "vendor='" + vendor + '\'' +
                "} " + super.toString();
    }
}
