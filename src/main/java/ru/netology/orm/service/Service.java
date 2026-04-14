package ru.netology.orm.service;


import lombok.AllArgsConstructor;
import ru.netology.orm.entity.Person;
import ru.netology.orm.repository.Repository;


import java.util.List;

@org.springframework.stereotype.Service
@AllArgsConstructor
public class Service {

    private final Repository repository;

    public List<Person> getPersonsByCity(String city) {
        return repository.getPersonsByCity(city);
    }

    public void insertTest() {
        repository.insertTest();
    }

}
