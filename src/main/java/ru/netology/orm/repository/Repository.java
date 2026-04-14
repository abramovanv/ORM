package ru.netology.orm.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import ru.netology.orm.entity.Person;
import java.util.List;


@org.springframework.stereotype.Repository
@Transactional
public class Repository {

    @PersistenceContext
    protected EntityManager eManager;


    public List<Person> getPersonsByCity(String city) {
        return eManager.createQuery("SELECT p.name  ||' '|| p.surname FROM Person p WHERE upper(p.city_of_living) = upper(:city)")
                .setParameter("city", city).getResultList();
    }

    public void insertTest() {
        eManager.persist(new Person("Иван", "Иванов", 35, "123", "Москва"));
        eManager.persist(new Person("Петр", "Петров", 37, "321", "Москва"));
        eManager.persist(new Person("Сидр", "Сидоров", 39, "2222222", "Магадан"));
        eManager.persist(new Person("Василий", "Васильев", 42, "111111", "Москва"));

    }


}
