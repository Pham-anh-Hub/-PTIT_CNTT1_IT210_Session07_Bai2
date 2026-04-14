package org.example.ptit_cntt1_it210_session07_bai2;

public class Dish {
    private int id;
    private String dishName;
    private String category;
    private double price;

    public Dish() {
    }

    public Dish(int id, String dishName, String category, double price) {
        this.id = id;
        this.dishName = dishName;
        this.category = category;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
