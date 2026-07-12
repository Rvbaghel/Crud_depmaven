package com.vishal_learning.crud_practice.entity;

import  jakarta.persistence.Entity;
import  jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    private Long id;
    private String name;

    public Student(){

    }
    public Student(Long id,String name){
        this.id=id;
        this.name=name;
    }

    public Long getLd() {
        return id;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLd(Long id) {
        this.id = id;
    }

}
