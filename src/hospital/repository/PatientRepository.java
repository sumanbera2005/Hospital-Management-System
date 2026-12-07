package hospital.repository;
import hospital.model.Patient;

// Repository for patients
public class PatientRepository extends InMemoryRepository<Patient, Integer> {
    public PatientRepository() {
        super(Patient::getId);
    }
}
