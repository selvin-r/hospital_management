package com.hospitalManagment.Model;

public class Doctor {
    private int id;
    private String name;
    private String dept;


    public Doctor(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }


}
