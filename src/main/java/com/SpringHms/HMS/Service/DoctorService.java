package com.SpringHms.HMS.Service;

import com.SpringHms.HMS.Controller.DoctorController;
import com.SpringHms.HMS.Entity.Doctor;
import com.SpringHms.HMS.Repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    public List<Doctor> getalldetails() {
        return doctorRepository.findAll();
    }

    public Doctor insertdoctor(Doctor Doc) {
        return doctorRepository.save(Doc);
    }

    public Doctor update( Long id,Doctor doc1) {
        Doctor doctor=doctorRepository.findById(id).orElse(null);
        doctor.setName(doc1.getName());
        doctor.setSpecialization(doc1.getSpecialization());
        return doctorRepository.save(doctor);
    }

    public Doctor deletedoctor(Long id) {
        Doctor doctor1=doctorRepository.findById(id).orElse(null);
        if(doctor1!=null){
            doctorRepository.delete(doctor1);
        }
        return doctor1;
    }

}
