package com.example.Student_managment_system;

public class Teacher {
    private int id;
    private String name;
    private int age;
    private int noOfStudent;

    public Teacher() {
    }

    public Teacher(int id,String name,int age,int noOfStudent) {
        this.id = id;
        this.name=name;
        this.age=age;
        this.noOfStudent=0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getNoOfStudent() {
        return noOfStudent;
    }

    public void setNoOfStudent(int noOfStudent) {
        this.noOfStudent = noOfStudent;
    }
}
