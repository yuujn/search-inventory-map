package com.pluralsight;

public class Product {
    private int id;
    private String name;
    private float price;

    private Product() {
    }

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }

    private void setId(int id) {
        this.id = id;
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setPrice(float price) {
        this.price = price;
    }

    public static Product fromCSVRow(String[] fieldMap, String[] fields) {
        Product product = new Product();
        for (int i = 0; i < fields.length; i++) {
            String field = fields[i];
            switch (fieldMap[i].toLowerCase()) {
                case "id" -> product.setId(Integer.parseInt(field));
                case "product name" -> product.setName(field);
                case "price" -> product.setPrice(Float.parseFloat(field));
            }
        }
        return product;
    }
}
