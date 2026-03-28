/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1walmart;

/**
 *
 * @author sebsc
 */

public abstract class Person {
    private String name;
    private String id;
    private int age;
    private String nationality;
    public Person(String name, String id, int age, String nationality) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.nationality = nationality;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getNationality() {
        return nationality;
    }
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Person() {
    }
    @Override
    public String toString() {
        return "Person{" + "nombre=" + name + ", cedula=" + id + ", edad=" + age + ", nacionalidad=" + nationality + '}';
    }
}
