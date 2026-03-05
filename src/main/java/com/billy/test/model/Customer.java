package com.billy.test.model;

import java.io.Serializable;

public class Customer implements Serializable {
        private Long id;
        private String name;
        private String lastname;
        private String gender;
        private String email;

    public Customer() {
    }

    public Customer(Long id, String name, String lastname, String gender, String email) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.gender = gender;
        this.email = email;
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

    public String getLastname() {
        return lastname;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
