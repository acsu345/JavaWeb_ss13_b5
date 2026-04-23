package ss13.Bai05.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ss13.Bai05.model.Prescription;
import ss13.Bai05.model.PrescriptionDetail;
import ss13.Bai05.repository.PrescriptionRepository;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository repository;

    public List<Prescription> getAll() {
        return repository.findAll();
    }

    public void save(Prescription prescription) {
        // validate
        for (PrescriptionDetail d : prescription.getDetails()) {
            if (d.getQuantity() < 0) {
                throw new RuntimeException("Số lượng không được âm");
            }
        }
        repository.save(prescription);
    }

    public List<Prescription> search(String code) {
        return repository.findByPatientCode(code);
    }
}