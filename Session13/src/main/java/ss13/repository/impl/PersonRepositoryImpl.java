package ss13.repository.impl;

import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ss13.model.Person;
import ss13.repository.IPersonRepository;

import java.util.List;

@Repository
@Transactional
@RequiredArgsConstructor
public class PersonRepositoryImpl implements IPersonRepository {

    private final SessionFactory sessionFactory;

    @Override
    public List<Person> findAll() {

//        Mo phien de tuong tac database
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("FROM Person", Person.class).list();

    }

    @Override
    public void save(Person person) {
        Session session = sessionFactory.getCurrentSession();

        session.persist(person);

    }


}
