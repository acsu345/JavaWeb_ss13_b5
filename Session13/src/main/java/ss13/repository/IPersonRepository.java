package ss13.repository;

import ss13.model.Person;

import java.util.List;

public interface IPersonRepository {
    List<Person> findAll();

    void save(Person person);
}
