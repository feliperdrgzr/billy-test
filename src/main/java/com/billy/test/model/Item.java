package com.billy.test.model;

import java.io.Serializable;

public class Item implements Serializable {

    Long id;
    String name;
    String size;
    String weight;
    String color;

    public Item() {
    }

    public Item(Long id, String name, String size, String weight, String color) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.weight = weight;
        this.color = color;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
