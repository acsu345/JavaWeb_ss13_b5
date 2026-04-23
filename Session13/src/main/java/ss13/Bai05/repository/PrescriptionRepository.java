package ss13.Bai05.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ss13.Bai05.model.Prescription;

import java.util.List;

@Repository
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        Session session = sessionFactory.getCurrentSession();

        String hql = "SELECT p FROM Prescription p LEFT JOIN FETCH p.details";

        return session.createQuery(hql, Prescription.class).getResultList();
    }

    public void save(Prescription prescription) {
        Session session = sessionFactory.getCurrentSession();
        session.saveOrUpdate(prescription);
    }

    public List<Prescription> findByPatientCode(String code) {
        Session session = sessionFactory.getCurrentSession();

        String hql = "FROM Prescription p WHERE p.patientCode = :code";

        return session.createQuery(hql, Prescription.class)
                .setParameter("code", code)
                .getResultList();
    }
}