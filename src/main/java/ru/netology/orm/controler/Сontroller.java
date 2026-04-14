package ru.netology.orm.controler;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.orm.entity.Person;
import ru.netology.orm.service.Service;


import java.util.List;

@RequiredArgsConstructor
@RestController
public class Сontroller {

    private final Service service;

    @RequestMapping("/persons/by-city")
    public List<Person> getPersonsByCity(@RequestParam(value = "city") String city) {
        return service.getPersonsByCity(city);
    }

    @RequestMapping("/persons/insert")
    public void insertTest() {
        service.insertTest();
    }
}
