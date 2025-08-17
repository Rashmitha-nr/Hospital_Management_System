package com.SpringHms.HMS.Service;

import com.SpringHms.HMS.Entity.Patient;
import com.SpringHms.HMS.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getalldetails() {
        return patientRepository.findAll();
    }

    public Patient insertpatient(Patient p) {
        return patientRepository.save(p);

    }

    public Patient update(Long id, Patient p1) {
        Patient patient=patientRepository.findById(id).orElse(null);
        patient.setName(p1.getName());
        patient.setAge(p1.getAge());
        return patientRepository.save(patient);
    }

    public Patient delete(Long id) {
        Patient patient1=patientRepository.findById(id).orElse(null);
        if(patient1!=null){
            patientRepository.delete(patient1);
        }
        return patient1;

    }
}
