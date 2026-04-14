package ru.netology.orm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class Person {

    public Person(String name, String surname, int age, String phone_number, String city_of_living) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.phone_number = phone_number;
        this.city_of_living = city_of_living;
    }

    public Person() {

    }

    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false)
    private int age;

    @Column
    private String phone_number;

    @Column(nullable = false)
    private String city_of_living;

}
