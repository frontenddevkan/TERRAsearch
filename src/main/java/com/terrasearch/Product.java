package com.terrasearch;

import java.util.Objects;

public class Product {
    private long id;
    private String name;
    private double price;

    public Product(long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }


    public long getId() {

        return id;
    }

    public String getName() {
        return name;

    }

    public double getPrice() {

        return price;
    }


    @Override
    public String toString() {
        return "Product{" +
                "id=" + id + ", " +
                "name='" + name + "', " +
                "price=" + price + "}";

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id
                && Double.compare(product.price, price) == 0
                && name.equals(product.name);
    }

    @Override
    public int hashCode() {
        int result = (int) id;
        result = 31 * result + name.hashCode();
        result = 31 * result + (int) price;
        return result;

    }


}
