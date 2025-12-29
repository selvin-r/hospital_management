package com.hospitalManagment.Model;

public class User {

    private String pname;
    private int age;
    private String gender;




    public User(String pname, int age, String gender){
        this.pname=pname;
        this.age=age;
        this.gender=gender;

    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


}
